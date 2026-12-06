import express from "express";
import { randomUUID } from "node:crypto";
import { McpServer } from "@modelcontextprotocol/sdk/server/mcp.js";
import { StreamableHTTPServerTransport } from "@modelcontextprotocol/sdk/server/streamableHttp.js";
import { z } from "zod";

const PORT = Number(process.env.PORT ?? 3000);
const API_BASE = (process.env.UNREAL_REMOTE_CONTROL_URL ?? "").replace(/\/$/, "");
const API_TOKEN = process.env.UNREAL_REMOTE_CONTROL_TOKEN ?? "";
const CONNECTOR_TOKEN = process.env.CONNECTOR_BEARER_TOKEN ?? "";

function requireConfigured() {
  if (!API_BASE) throw new Error("Unreal Remote Control endpoint is not configured.");
}

async function unrealRequest(path: string, init: RequestInit = {}) {
  requireConfigured();
  const headers = new Headers(init.headers);
  headers.set("Accept", "application/json");
  if (init.body) headers.set("Content-Type", "application/json");
  if (API_TOKEN) headers.set("Authorization", `Bearer ${API_TOKEN}`);
  const response = await fetch(`${API_BASE}${path}`, { ...init, headers, signal: AbortSignal.timeout(8000) });
  const body = await response.text();
  if (!response.ok) throw new Error(`Unreal Remote Control returned HTTP ${response.status}: ${body.slice(0, 500)}`);
  try { return body ? JSON.parse(body) : {}; } catch { return { raw: body.slice(0, 1000) }; }
}

function createServer() {
  const server = new McpServer({ name: "metarecall-unreal-connector", version: "0.1.0" });

  server.tool(
    "unreal_connection_status",
    "Check whether the configured Unreal Engine Remote Control API is reachable. Read-only.",
    {},
    async () => {
      try {
        const info = await unrealRequest("/remote/info");
        return { content: [{ type: "text", text: JSON.stringify({ connected: true, engine: info }, null, 2) }] };
      } catch (error) {
        return { content: [{ type: "text", text: JSON.stringify({ connected: false, reason: error instanceof Error ? error.message : String(error) }) }] };
      }
    }
  );

  server.tool(
    "unreal_list_presets",
    "List Unreal Engine Remote Control Presets. Read-only.",
    {},
    async () => {
      const result = await unrealRequest("/remote/presets");
      return { content: [{ type: "text", text: JSON.stringify(result, null, 2) }] };
    }
  );

  server.tool(
    "unreal_get_preset",
    "Read an exposed Unreal Remote Control Preset by name. Read-only.",
    { preset: z.string().min(1).max(128) },
    async ({ preset }) => {
      const result = await unrealRequest(`/remote/preset/${encodeURIComponent(preset)}`);
      return { content: [{ type: "text", text: JSON.stringify(result, null, 2) }] };
    }
  );

  server.tool(
    "unreal_set_preset_property",
    "Set a property exposed by a named Unreal Remote Control Preset. This changes the open Unreal project. Only use when explicitly requested by the user.",
    {
      preset: z.string().min(1).max(128),
      property: z.string().min(1).max(128),
      value: z.unknown()
    },
    async ({ preset, property, value }) => {
      const result = await unrealRequest(
        `/remote/preset/${encodeURIComponent(preset)}/property/${encodeURIComponent(property)}`,
        { method: "PUT", body: JSON.stringify({ propertyValue: value }) }
      );
      return { content: [{ type: "text", text: JSON.stringify(result, null, 2) }] };
    }
  );

  return server;
}

const app = express();
app.use(express.json({ limit: "1mb" }));
app.get("/health", (_req, res) => res.json({ ok: true, service: "metarecall-unreal-mcp", version: "0.1.0" }));
app.post("/mcp", async (req, res) => {
  if (CONNECTOR_TOKEN && req.header("authorization") !== `Bearer ${CONNECTOR_TOKEN}`) {
    res.status(401).json({ error: "Unauthorized" });
    return;
  }
  const transport = new StreamableHTTPServerTransport({ sessionIdGenerator: () => randomUUID(), enableJsonResponse: true });
  const server = createServer();
  res.on("close", () => { void transport.close(); void server.close(); });
  try {
    await server.connect(transport);
    await transport.handleRequest(req, res, req.body);
  } catch (error) {
    if (!res.headersSent) res.status(500).json({ error: error instanceof Error ? error.message : String(error) });
  }
});

app.listen(PORT, "0.0.0.0", () => {
  console.log(`METARECALL Unreal MCP listening on :${PORT}`);
});
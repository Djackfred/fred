# METARECALL Unreal MCP Connector

Status: scaffold / not connected to a running Unreal instance.

This service exposes a remote MCP endpoint at `POST /mcp` and a health endpoint at `GET /health`. It talks to Unreal Editor through Epic's Remote Control HTTP API.

## MCP tools

- `unreal_connection_status` — read-only engine connectivity check.
- `unreal_list_presets` — list exposed Remote Control Presets.
- `unreal_get_preset` — read one preset.
- `unreal_set_preset_property` — write one explicitly exposed property.

No arbitrary Python, Blueprint compilation, shell, or console execution is exposed. The property-write tool changes the open Unreal project and must only be invoked on explicit user instruction.

## Required Unreal-side setup

1. Open a project in a supported Unreal Engine version.
2. Enable the **Remote Control API** plugin and restart the editor if requested.
3. Configure the Remote Control HTTP server on a private interface and a non-public port.
4. Create a Remote Control Preset and explicitly expose only the properties/functions that should be remotely controlled.
5. Provide the API endpoint to this service through `UNREAL_REMOTE_CONTROL_URL`.

## Security requirements

- Never expose the Unreal Remote Control API directly to the public internet.
- Put this MCP service behind HTTPS and a strong `CONNECTOR_BEARER_TOKEN`.
- Use a private network/VPN or authenticated tunnel between this service and Unreal.
- Do not store credentials in Git.
- Start with read-only checks; expose only narrowly scoped preset actions.
- The current service does not provide user authentication, per-project authorization, audit storage, or rate limiting beyond its bearer-token gate. Add these before production use.

## Local development

```bash
npm install
cp .env.example .env
npm run dev
```

The service can start without Unreal configured, but its connection-status tool will report that the endpoint is missing.

## Hosting note

A public Render web service can host this MCP API, but it cannot reach a developer's `127.0.0.1`. A secure private tunnel or a separately hosted Unreal instance is required. Render static hosting cannot run Unreal Engine or provide GPU Pixel Streaming.

## Current limitation

This repository scaffold is not an active ChatGPT connection and does not create an Unreal runtime. ChatGPT must be configured with a supported remote MCP connector/client, and an Unreal Editor instance must be online before engine commands can succeed.
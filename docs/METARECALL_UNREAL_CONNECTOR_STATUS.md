# METARECALL CONNECTOR FOR UNREAL — status

Date: 2026-12-06

## Delivered in repository

- A remote MCP server scaffold at `services/unreal-mcp/`.
- Read-only tools for engine status, preset discovery and preset inspection.
- One narrowly scoped write tool for properties explicitly exposed by an Unreal Remote Control Preset.
- Bearer-token gate for the MCP endpoint.
- Docker packaging and environment template.
- Security and hosting notes.

## Not yet connected

- No Unreal Editor process is running in this environment.
- No Remote Control API endpoint or token has been provided.
- No ChatGPT custom connector has been configured.
- No GPU runtime or Pixel Streaming infrastructure has been provisioned.
- The MCP service has not yet been deployed or tested against a real Unreal instance.

## Next technical gates

1. Validate SDK compilation and HTTP transport.
2. Deploy the MCP API to a suitable HTTPS host only after private connectivity and secrets are designed.
3. Establish secure connectivity to an Unreal Remote Control API endpoint.
4. Register the remote MCP endpoint with a compatible ChatGPT connector/client.
5. Verify read-only engine status before enabling any write operation.

No paid infrastructure or production game deployment was created as part of this scaffold.
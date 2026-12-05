# METARECALL GAME STUDIO — Unreal + Browser architecture

Status: technical preparation / migration plan  
Current production: Three.js browser prototype on Render static site  
Target: Unreal Engine 5 as the 3D runtime, browser as the delivery interface.

## Important platform decision

Unreal Engine is not compiled to ordinary browser-native WebGL/WebGPU output as a standard supported target. The selected "Unreal + browser" organization therefore means **Pixel Streaming**: Unreal runs on a GPU-capable host, renders frames, and streams audio/video to a browser. Browser input (keyboard, mouse, touch and gamepad) is sent back to the Unreal application.

The existing Render static site remains the public landing page and browser entry point. It must not be treated as the Unreal game server or GPU renderer.

## Target topology

1. Browser shell (existing Render static site)
   - Landing / matchmaking UI / session status / help / privacy notice.
   - Pixel Streaming frontend (official frontend matching the selected Unreal Engine version).
   - WebSocket signalling connection to a Pixel Streaming signalling service.
   - Never store server secrets in browser code.
2. Unreal game instance
   - Unreal Engine 5 project, Windows/Linux packaged build.
   - Third-person character, camera, animation blueprint, weapons, pickups, island level, storm ring, HUD.
   - Pixel Streaming plugin enabled and configured for the chosen UE version.
3. Session and game backend (separate service)
   - Authentication, room allocation, player session tokens, matchmaking, persistence.
   - Authoritative multiplayer simulation should be server-side; do not trust browser inputs.
4. GPU streaming infrastructure
   - GPU host(s) with supported encoder (NVENC or supported equivalent), TURN/STUN as needed, HTTPS/WSS.
   - Autoscaling and per-session capacity limits.
   - Render static hosting alone cannot run Unreal rendering or provide GPU Pixel Streaming.

## Repository layout target

- `battle-arena/`: existing browser landing page / browser client.
- `unreal/BattleArena/`: Unreal project (to be created with Unreal Editor / UAT on a machine with Unreal installed).
- `services/session-api/`: matchmaking and session allocation API (later phase).
- `infra/pixel-streaming/`: signalling, TURN and GPU deployment configuration (later phase).
- `docs/UNREAL_BROWSER_MIGRATION.md`: this migration contract.

## Migration phases

### Phase 0 — preserve the working browser prototype
- Keep the current Three.js version available as fallback.
- Do not overwrite or remove the current Render static site until Unreal streaming is tested end-to-end.
- Record the current production URL and branch.

### Phase 1 — create the Unreal project locally
- Install a supported Unreal Engine 5 release and Visual Studio components on a Windows development PC.
- Create `unreal/BattleArena/BattleArena.uproject` from the Third Person template.
- Use Enhanced Input and the Third Person character baseline.
- Create original METARECALL assets; do not copy Fortnite characters, maps, UI, sounds or other protected content.
- Add a dedicated island test map and a third-person playable character.
- Enable Pixel Streaming plugin only after validating the exact engine version and plugin compatibility.

### Phase 2 — rebuild gameplay systems in Unreal
- Character locomotion, camera, jump and animation state machine.
- Weapons, projectiles, hit validation, reload and inventory.
- Health, shield, pickups and storm/zone logic.
- Modular buildings / cover construction.
- AI opponents for offline testing.
- Optimize LODs, Nanite where appropriate, textures, lighting and scalability settings.

### Phase 3 — browser streaming proof of concept
- Build a packaged Unreal application with Pixel Streaming enabled.
- Deploy one GPU-backed Unreal process and the matching Pixel Streaming signalling/web frontend.
- Integrate the official Pixel Streaming frontend into `battle-arena/`.
- Validate Chrome/Android and desktop browser connectivity, touch controls, audio, latency and reconnection.
- Add TURN for restrictive networks; enforce HTTPS/WSS.

### Phase 4 — multiplayer and production
- Add session API and room allocation.
- Move authoritative gameplay and replication to a dedicated server architecture; Pixel Streaming is a presentation/input transport, not a multiplayer authority layer.
- Add anti-cheat validation, telemetry, crash reporting and moderation.
- Load test concurrent sessions and establish GPU cost per player before public launch.

## Hosting and cost constraints

- The current Render static site can host HTML/JS/CSS only.
- It cannot host a running Unreal Engine renderer or provide GPU encoding.
- A separate GPU-capable host is required for Pixel Streaming. A normal free static hosting plan is not sufficient.
- Keep the browser shell lightweight and independent so it can be deployed on Render while the Unreal streaming service is provisioned separately.
- No GPU provider, paid plan, domain, credentials or cloud resource is assumed or provisioned by this document.

## Acceptance gates

1. Unreal project opens and packages successfully on the development machine.
2. A local Pixel Streaming session is playable from a desktop browser.
3. Android browser connects and touch input is usable.
4. Session survives refresh/reconnect and reports clear errors when GPU capacity is full.
5. Multiplayer authority and server-side hit validation are tested before public competitive play.
6. Only after these gates pass should the browser entry point switch from Three.js to Unreal streaming.

## Current implementation status

- Existing Three.js browser prototype remains the live fallback.
- Render service: `metarecall-battle-arena-3d` (static site).
- Public URL: https://metarecall-battle-arena-3d.onrender.com
- Unreal project binaries, GPU hosting, Pixel Streaming signalling and multiplayer backend are **not yet provisioned**.

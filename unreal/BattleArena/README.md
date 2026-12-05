# METARECALL BATTLE ARENA — Unreal project bootstrap

This folder is reserved for the Unreal Engine project. The binary `.uproject`, Content assets and packaged builds must be generated with Unreal Editor / Unreal Automation Tool on a machine with a compatible Unreal Engine installation.

## Bootstrap

1. Install a supported Unreal Engine 5 release and the required C++ toolchain.
2. In Unreal Editor, create a **Games → Third Person → Blueprint** project named `BattleArena` in this folder (or create a C++ project if native gameplay modules are required).
3. Enable Enhanced Input. Add the Pixel Streaming plugin only after confirming compatibility with the chosen engine release.
4. Create `Maps/Arena_Island` and migrate original METARECALL assets and gameplay systems.
5. Package a development build and verify local play before enabling Pixel Streaming.

See `../../docs/UNREAL_BROWSER_MIGRATION.md` for the target browser streaming topology, deployment constraints and acceptance gates.

No Unreal project binary or compiled game is included yet; this README is the integration bootstrap only.

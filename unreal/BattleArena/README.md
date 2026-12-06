# METARECALL BATTLE ARENA — Unreal starter project

## Current source scaffold
- Unreal project descriptor and C++ game/editor targets.
- Third-person character with camera boom and Enhanced Input bindings.
- Arena GameMode.
- No compiled binaries or generated Unreal assets are included.

## Open in Unreal
Use Unreal Engine 5.6, generate project files, then build the BattleArenaEditor target in Visual Studio.
Create a Blueprint child of ABArenaCharacter and assign Enhanced Input assets:
- Move: Axis2D
- Look: Axis2D
- Jump: Digital

Create /Game/Maps/Arena_Main, place a PlayerStart, and set the project GameMode to ABArenaGameMode.

## Important
The Enhanced Input assets, map, animations, weapons, bots, UI and Pixel Streaming configuration still need to be created in Unreal Editor. This scaffold has not been compiled or runtime-tested here. It is not yet a playable Unreal build.

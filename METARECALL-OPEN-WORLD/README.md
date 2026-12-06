# METARECALL OPEN WORLD — Unreal Engine 5

Original multi-genre open-world game. This repository folder is the UE5 production scaffold; the existing Three.js Battle Arena remains a separate browser prototype.

## Targets
- First playable target: Windows PC.
- Next: Android performance profile and controls.
- Later: iOS (requires Apple build/signing environment) and consoles (approved developer programs, SDKs and platform-specific builds).

## Engine
Start from the current stable Unreal Engine 5 release installed through Epic Games Launcher. Pin the exact engine version in the project and CI/build notes before production content is added.

## Architecture
- C++ gameplay foundation; Blueprints for content iteration.
- World Partition + Data Layers for large-world streaming.
- Enhanced Input / Common UI for keyboard, controller and touch.
- Character movement modes: walk, run, sprint, crouch, jump; later swim, climb, glide and vehicle possession.
- Chaos Vehicles for drivable vehicles.
- Navigation System + AI Perception + StateTree/Behavior Trees for NPCs.
- Gameplay Ability System when combat/skills become complex.
- SaveGame profiles with versioned save data.
- Modular interiors using Level Instances / Data Layers.
- Platform scalability tiers: PC high/medium/low; mobile low/medium; console profiles after dev-kit access.

## First vertical slice
A small original district with:
1. Third-person player controller and game mode.
2. Walk/run/sprint/jump/crouch.
3. Interactable door and one enterable interior.
4. One drivable vehicle prototype.
5. One NPC using navigation.
6. Save/load of player transform and basic progression.
7. Keyboard/controller input; touch UI after PC control validation.

## Build
1. Install Unreal Engine 5 and C++ toolchain (Visual Studio 2022 with Game development with C++).
2. Open `METARECALLOpenWorld.uproject`.
3. Generate project files if prompted.
4. Build the Development Editor target, then open in Unreal Editor.

This scaffold has not yet been compiled in Unreal Editor. It is not a playable packaged game yet.

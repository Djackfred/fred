using UnrealBuildTool;
using System.Collections.Generic;
public class BattleArenaEditorTarget : TargetRules
{
    public BattleArenaEditorTarget(TargetInfo Target) : base(Target)
    {
        Type = TargetType.Editor;
        DefaultBuildSettings = BuildSettingsVersion.V5;
        IncludeOrderVersion = EngineIncludeOrderVersion.Unreal5_6;
        ExtraModuleNames.Add("BattleArena");
    }
}
using UnrealBuildTool;

public class METARECALLOpenWorld : ModuleRules
{
    public METARECALLOpenWorld(ReadOnlyTargetRules Target) : base(Target)
    {
        PCHUsage = PCHUsageMode.UseExplicitOrSharedPCHs;
        PublicDependencyModuleNames.AddRange(new string[]
        {
            "Core", "CoreUObject", "Engine", "InputCore",
            "EnhancedInput", "AIModule", "GameplayTasks",
            "NavigationSystem", "StateTreeModule", "GameplayStateTreeModule",
            "ChaosVehicles", "UMG"
        });
    }
}

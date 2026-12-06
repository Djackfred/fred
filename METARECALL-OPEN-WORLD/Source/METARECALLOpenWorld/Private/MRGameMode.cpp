#include "MRGameMode.h"
#include "MRPlayerCharacter.h"

AMRGameMode::AMRGameMode()
{
    DefaultPawnClass = AMRPlayerCharacter::StaticClass();
}

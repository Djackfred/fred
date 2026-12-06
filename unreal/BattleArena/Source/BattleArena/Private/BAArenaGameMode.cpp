#include "BAArenaGameMode.h"
#include "BAArenaCharacter.h"
ABAArenaGameMode::ABAArenaGameMode()
{
    DefaultPawnClass = ABAArenaCharacter::StaticClass();
}
#pragma once

#include "CoreMinimal.h"
#include "GameFramework/Character.h"
#include "MRPlayerCharacter.generated.h"

UCLASS()
class METARECALLOPENWORLD_API AMRPlayerCharacter : public ACharacter
{
    GENERATED_BODY()

public:
    AMRPlayerCharacter();

protected:
    virtual void SetupPlayerInputComponent(UInputComponent* PlayerInputComponent) override;

    void MoveForward(float Value);
    void MoveRight(float Value);
    void StartSprint();
    void StopSprint();
    void StartCrouch();
    void StopCrouch();

private:
    UPROPERTY(EditDefaultsOnly, Category="Movement")
    float WalkSpeed = 360.f;

    UPROPERTY(EditDefaultsOnly, Category="Movement")
    float SprintSpeed = 650.f;
};

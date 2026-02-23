package frc.robot.commands.SequencialCMD;

import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;

import frc.robot.subsystems.Shooter.ShooterSub;
import frc.robot.subsystems.Shooter.UpFuelSub;

public class ShooterSequencialCMD extends SequentialCommandGroup{

    public ShooterSequencialCMD(
        ShooterSub shooterSub,
        UpFuelSub upFuelSub,
        double powerShooter,
        double powerUpFuel) {

    addCommands(

        // 1️⃣ Liga shooter
        Commands.runOnce(() -> shooterSub.ThrowFuel(powerShooter), shooterSub),

        // 2️⃣ Espera shooter ganhar velocidade
        new WaitCommand(1.5),

        // 3️⃣ Liga alimentador por 2 segundos
        Commands.run(() -> upFuelSub.PassFuel(powerUpFuel), upFuelSub)
                .withTimeout(2.0),

        // 4️⃣ Para tudo
        Commands.runOnce(() -> {
            shooterSub.StopThrowFuel();
            upFuelSub.StopPassFuel();
        }, shooterSub, upFuelSub)
    );
}

}

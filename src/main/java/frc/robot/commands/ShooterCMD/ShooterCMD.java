package frc.robot.commands.ShooterCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.ShooterSub;

public class ShooterCMD extends Command {

    ShooterSub shooterSub;
    double power;
   

    public ShooterCMD(ShooterSub shooterSub, double power) {
        this.power = power;
        this.shooterSub = shooterSub;
        addRequirements(shooterSub);
    }

    @Override
    public void execute() {
        shooterSub.GetCorrente();
        shooterSub.GetTemperature();
        shooterSub.ThrowFuel(power);
    }

    @Override
    public void end(boolean interrupted) {
        shooterSub.StopThrowFuel();
    }
}

package frc.robot.commands.ShooterCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.ShooterUpSub;

public class ShooterUpCMD extends Command{
    
    private ShooterUpSub shooterUpSub;
    private double powerShooter;
    private double powerUpFuel;

    public ShooterUpCMD(ShooterUpSub shooterUpSub, double powerShooter, double powerUpFuel) {
        this.shooterUpSub = shooterUpSub;
        this.powerShooter = powerShooter;
        this.powerUpFuel = powerUpFuel;

        addRequirements(shooterUpSub);
    }

    @Override
    public void execute() {
        shooterUpSub.GetCorrente();
        shooterUpSub.GetTemperature();

        shooterUpSub.Shoot(powerShooter);
        shooterUpSub.UpFUelShoot(powerUpFuel);
    }

    @Override
    public void end(boolean interrupted) {
        shooterUpSub.StopShooter();
    }
}

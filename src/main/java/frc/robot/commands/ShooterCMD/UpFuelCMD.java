package frc.robot.commands.ShooterCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.UpFuelSub;

public class UpFuelCMD extends Command {

    private UpFuelSub upFuelSub;
    private double power;
    
    

    public UpFuelCMD(UpFuelSub upFuelSub, double power) {
        this.upFuelSub = upFuelSub;
        this.power = power;
        

        addRequirements(upFuelSub);
    }

     @Override
    public void initialize() {
       
    }

  
    @Override
    public void execute() {
        upFuelSub.GetCorrente();
        upFuelSub.GetTemperature();
        upFuelSub.PassFuel(power);
    }

    @Override
    public void end(boolean interrupted) {
        upFuelSub.StopPassFuel();
    }
}

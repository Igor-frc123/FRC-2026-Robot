package frc.robot.commands.IntakeCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake.IntakeColetarSub;

public class IntakeColetarCMD extends Command{
    
    //Atributos
    IntakeColetarSub intakeColetarSub;
    double power;

   public IntakeColetarCMD(IntakeColetarSub intakeColetarSub, double power) {
    this.intakeColetarSub = intakeColetarSub;
    this.power = power;

    addRequirements(intakeColetarSub);
   }

   @Override
   public void execute() {
       intakeColetarSub.Coletar(power);
      
   }

   @Override
   public void end(boolean interrupted) {
       intakeColetarSub.StopColetar();
   }


}

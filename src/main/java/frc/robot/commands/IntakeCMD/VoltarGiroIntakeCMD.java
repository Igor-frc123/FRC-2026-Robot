package frc.robot.commands.IntakeCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake.GiroIntakeSub;

public class VoltarGiroIntakeCMD extends Command {

    GiroIntakeSub giroIntakeSub;
    double position;
    double tolerancia = 0.1;

    public VoltarGiroIntakeCMD(GiroIntakeSub giroIntakeSub, double position) {
        this.giroIntakeSub = giroIntakeSub;

        addRequirements(giroIntakeSub);
    }

    @Override
    public void initialize() {
        giroIntakeSub.VoltarIntake(position);
       
    }


    @Override
    public void end(boolean interrupted) {
        giroIntakeSub.StopGiroIntake();
    }
}

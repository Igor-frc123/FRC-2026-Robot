package frc.robot.commands.IntakeCMD;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake.GiroIntakeSub;

public class GiroIntakeCMD extends Command {

    GiroIntakeSub giroIntakeSub;
    double position;
    double tolerancia = 0.1;

    public GiroIntakeCMD(GiroIntakeSub giroIntakeSub, double position) {
        this.giroIntakeSub = giroIntakeSub;
        this.position = position;

        addRequirements(giroIntakeSub);
    }

    @Override
    public void initialize() {
        giroIntakeSub.GoToPosition(position);

    }

    @Override
    public void execute() {
        giroIntakeSub.GetCorrente();
        giroIntakeSub.GetPosition();
    }

    @Override
    public boolean isFinished() {
        
        return Math.abs(giroIntakeSub.GetPosition() - position) < tolerancia;
    }

    @Override
    public void end(boolean interrupted) {
        giroIntakeSub.StopGiroIntake();
    }
}

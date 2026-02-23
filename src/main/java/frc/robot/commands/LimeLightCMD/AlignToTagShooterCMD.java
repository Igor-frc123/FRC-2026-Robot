package frc.robot.commands.LimeLightCMD;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.Limelight.LimeLight3Helper;
import frc.robot.subsystems.swervedrive.SwerveSubsystem;

public class AlignToTagShooterCMD extends Command {

    private final SwerveSubsystem drive;
    private final LimeLight3Helper limelight;

    double setPoint = 0;

    private final PIDController rotationPID = new PIDController(0.03, 0, 0);

    public AlignToTagShooterCMD(SwerveSubsystem drive, LimeLight3Helper limelight) {
        this.drive = drive;
        this.limelight = limelight;

         rotationPID.setTolerance(.5); // 0.5 grau de tolerância

        addRequirements(drive);
    }

    @Override
    public void execute() {

        if (limelight.hasTarget() && limelight.getAprilTagID() == 9 && limelight.getAprilTagID() == 25) {

            double tx = limelight.getTX();

            double rotationOutput = rotationPID.calculate(tx, setPoint);

            drive.setChassisSpeeds(
                new ChassisSpeeds(0, 0, -rotationOutput)
            );
        } else {
            // Se perder o alvo, para o robô
            drive.setChassisSpeeds(new ChassisSpeeds(0, 0, 0));
        }
    }

    @Override
    public boolean isFinished() {
        return Math.abs(limelight.getTX()) < .5;
    }

    @Override
    public void end(boolean interrupted) {
         drive.setChassisSpeeds(new ChassisSpeeds(0, 0, 0));
    }
}
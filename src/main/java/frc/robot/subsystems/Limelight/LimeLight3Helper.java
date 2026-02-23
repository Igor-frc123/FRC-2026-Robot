package frc.robot.subsystems.Limelight;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.LimelightHelpers;

public class LimeLight3Helper extends SubsystemBase {
     private static final String LIMELIGHT_NAME = "limelight";

    public boolean hasTarget() {
        return LimelightHelpers.getTV(LIMELIGHT_NAME);
    }

    public double getTX() {
        return LimelightHelpers.getTX(LIMELIGHT_NAME);
    }

    public double getTA() {
        return LimelightHelpers.getTA(LIMELIGHT_NAME);
    }

    public int getAprilTagID() {
        return (int) LimelightHelpers.getFiducialID(LIMELIGHT_NAME);
    }
}

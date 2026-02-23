// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.IntakeCMD.GiroIntakeCMD;
import frc.robot.commands.IntakeCMD.IntakeColetarCMD;
import frc.robot.commands.IntakeCMD.VoltarGiroIntakeCMD;
import frc.robot.commands.ShooterCMD.ShooterCMD;
import frc.robot.commands.ShooterCMD.ShooterUpCMD;
import frc.robot.commands.ShooterCMD.UpFuelCMD;
import frc.robot.subsystems.Intake.GiroIntakeSub;
import frc.robot.subsystems.Intake.IntakeColetarSub;
import frc.robot.subsystems.Shooter.ShooterSub;
import frc.robot.subsystems.Shooter.ShooterUpSub;
import frc.robot.subsystems.Shooter.UpFuelSub;
import frc.robot.subsystems.swervedrive.SwerveSubsystem;
import java.io.File;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;

import swervelib.SwerveInputStream;

public class RobotContainer {


  GiroIntakeSub giroIntakeSub = new GiroIntakeSub();
  IntakeColetarSub intakeColetarSub = new IntakeColetarSub();
  ShooterUpSub shooterUpSub = new ShooterUpSub();

  // Replace with CommandPS4Controller or CommandJoystick if needed
  final CommandXboxController driverXbox = new CommandXboxController(0);
  // The robot's subsystems and commands are defined here...
  private final SwerveSubsystem drivebase = new SwerveSubsystem(new File(Filesystem.getDeployDirectory(),
      "swerve/neo"));


private final SendableChooser<Command> autoChooser;
  /**
   * Converts driver input into a field-relative ChassisSpeeds that is controlled
   * by angular velocity.
   */
//   SwerveInputStream driveAngularVelocity = SwerveInputStream.of(drivebase.getSwerveDrive(),
//       () -> driverXbox.getLeftY() * -1,
//       () -> driverXbox.getLeftX() * -1)
//       .withControllerRotationAxis(driverXbox::getRightX)
//       .deadband(OperatorConstants.DEADBAND)
//       .scaleTranslation(0.8)
//       .allianceRelativeControl(true);
 

      SwerveInputStream driveAngularVelocity = SwerveInputStream.of(drivebase.getSwerveDrive(),
                        () -> driverXbox.getLeftY() * -0.8,
                        () -> driverXbox.getLeftX() * -0.8)
                        .withControllerRotationAxis(() -> driverXbox.getRightX() * 0.8)
                        .deadband(OperatorConstants.DEADBAND)
                        .scaleTranslation(0.8)
                        .allianceRelativeControl(true);

 
  SwerveInputStream driveDirectAngle = driveAngularVelocity.copy().withControllerHeadingAxis(driverXbox::getRightX,
      driverXbox::getRightY)
      .headingWhile(true);


  SwerveInputStream driveRobotOriented = driveAngularVelocity.copy().robotRelative(true)
      .allianceRelativeControl(false);

  SwerveInputStream driveAngularVelocityKeyboard = SwerveInputStream.of(drivebase.getSwerveDrive(),
      () -> -driverXbox.getLeftY(),
      () -> -driverXbox.getLeftX())
      .withControllerRotationAxis(() -> driverXbox.getRawAxis(
          2))
      .deadband(OperatorConstants.DEADBAND)
      .scaleTranslation(0.8)
      .allianceRelativeControl(true);

      SwerveInputStream driveDirectAngleKeyboard = driveAngularVelocityKeyboard.copy()
      .withControllerHeadingAxis(() -> Math.sin(
          driverXbox.getRawAxis(
              2) *
              Math.PI)
          *
          (Math.PI *
              2),
          () -> Math.cos(
              driverXbox.getRawAxis(
                  2) *
                  Math.PI)
              *
              (Math.PI *
                  2))
      .headingWhile(true)
      .translationHeadingOffset(true)
      .translationHeadingOffset(Rotation2d.fromDegrees(
          0));

  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
    DriverStation.silenceJoystickConnectionWarning(true); 

    //Autônomo
    autoChooser = AutoBuilder.buildAutoChooser();
    SmartDashboard.putData("Auto Chooser", autoChooser);

    NamedCommands.registerCommand(
    "GirarIntake",
    new GiroIntakeCMD(giroIntakeSub, OperatorConstants.posicaoGiro)
);

NamedCommands.registerCommand(
    "IntakeColetar",
    new IntakeColetarCMD(intakeColetarSub, OperatorConstants.powerIntakeColetar)
);

NamedCommands.registerCommand(
    "Shooter",
    new ShooterUpCMD(shooterUpSub,OperatorConstants.powerShooterAuto,OperatorConstants.powerUpFuelAuto)
);

  }

  private void configureBindings() {
    Command driveFieldOrientedDirectAngle = drivebase.driveFieldOriented(driveDirectAngle);
    Command driveFieldOrientedAnglularVelocity = drivebase.driveFieldOriented(driveAngularVelocity);
    Command driveRobotOrientedAngularVelocity = drivebase.driveFieldOriented(driveRobotOriented);
    Command driveSetpointGen = drivebase.driveWithSetpointGeneratorFieldRelative(
        driveDirectAngle);
    Command driveFieldOrientedDirectAngleKeyboard = drivebase.driveFieldOriented(driveDirectAngleKeyboard);
    Command driveFieldOrientedAnglularVelocityKeyboard = drivebase
        .driveFieldOriented(driveAngularVelocityKeyboard);
    Command driveSetpointGenKeyboard = drivebase.driveWithSetpointGeneratorFieldRelative(
        driveDirectAngleKeyboard);

    drivebase.setDefaultCommand(driveFieldOrientedAnglularVelocity);


    //  drivebase.setDefaultCommand(
    //     drivebase.driveFieldOriented(driveAngularVelocity)); 

    
    // Intake Buttons
    driverXbox.rightBumper().onTrue(new GiroIntakeCMD(giroIntakeSub, OperatorConstants.posicaoGiro)); //LevantarIntake
    driverXbox.leftBumper().onTrue(new VoltarGiroIntakeCMD(giroIntakeSub, OperatorConstants.posicaoZero)); //Volta Intake POSIÇÃO 0
    driverXbox.rightTrigger().toggleOnTrue(new IntakeColetarCMD(intakeColetarSub, OperatorConstants.powerIntakeColetar)); //Girar para coletar

    driverXbox.a().toggleOnTrue(new ShooterUpCMD(shooterUpSub, OperatorConstants.powerShooter, OperatorConstants.powerUpFuel));

    //Settar a frente
    driverXbox.start().onTrue(
        Commands.runOnce(() -> drivebase.resetOdometry(new Pose2d(3, 3, new Rotation2d()))));

  }
  public Command getAutonomousCommand() {

    return autoChooser.getSelected();
  }

  public void setMotorBrake(boolean brake) {
    drivebase.setMotorBrake(brake);
  }
}

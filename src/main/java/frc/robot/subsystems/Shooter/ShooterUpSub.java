package frc.robot.subsystems.Shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class ShooterUpSub extends SubsystemBase {

    double openLoopRampRateShooter = 0.5;
    double openLoopRampRateFuel = 0.5;
    double closedLoopRampRateFuel = 0.5;
    double stop = 0;

    private SparkMax m_Shooter = new SparkMax(8, MotorType.kBrushless);
    private SparkFlex m_UpFuel = new SparkFlex(9,MotorType.kBrushless);

    public ShooterUpSub() {

        //Config Shooter
        SparkMaxConfig configShooter = new SparkMaxConfig();

        configShooter
        .idleMode(IdleMode.kCoast)
        .inverted(OperatorConstants.invertedShooter)
        .openLoopRampRate(openLoopRampRateShooter);

        //Config UpFuel
        SparkMaxConfig configUpFuel = new SparkMaxConfig();
    
        configUpFuel
        .idleMode(IdleMode.kCoast)
        .inverted(OperatorConstants.invertedUpFuel)
        .openLoopRampRate(openLoopRampRateFuel)
        .closedLoopRampRate(closedLoopRampRateFuel);

        m_UpFuel.configure(configUpFuel, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_Shooter.configure(configShooter, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    //Shooter
    public void Shoot(double powerShooter) {
        m_Shooter.set(powerShooter);
    }

    //UpFuelShoot
    public void UpFUelShoot(double powerUpFuel) {
        m_UpFuel.set(powerUpFuel);
    }

    //Método para parar o Shoo
    public void StopShooter() {
        m_Shooter.set(stop);
        m_UpFuel.set(stop);
    }

    public void GetCorrente() {
        double currentShooter = m_Shooter.getOutputCurrent();
        double currentUpFuel = m_UpFuel.getOutputCurrent();
        

        SmartDashboard.putNumber("Corrente Motor Shooter",currentShooter);
        SmartDashboard.putNumber("Corrente Motor UpFuel (Vortex)",currentUpFuel);
    }

    public void GetTemperature() {
        double temperatureShooter = m_Shooter.getMotorTemperature();
        double temperatureUpFuel = m_UpFuel.getMotorTemperature();

        SmartDashboard.putNumber("Temperatura Motor Shooter", temperatureShooter);
        SmartDashboard.putNumber("Corrente Motor UpFuel (Vortex)",temperatureUpFuel);
    }

    @Override
    public void periodic() {
        GetCorrente();
        GetTemperature();
    }
}

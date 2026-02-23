package frc.robot.subsystems.Shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class UpFuelSub extends SubsystemBase{

     double openLoopRampRateFuel = 1.2;
     double closedLoopRampRateFuel = 1.2;

    private SparkFlex m_UpFuel = new SparkFlex(9,MotorType.kBrushless);

    public UpFuelSub() {

    SparkMaxConfig configUpFuel = new SparkMaxConfig();
    
    configUpFuel
        .idleMode(IdleMode.kCoast)
        .inverted(OperatorConstants.invertedUpFuel)
        .openLoopRampRate(openLoopRampRateFuel)
        .closedLoopRampRate(closedLoopRampRateFuel);

        m_UpFuel.configure(configUpFuel, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void PassFuel(double power) {
        m_UpFuel.set(power);
    }

    public void StopPassFuel() {
        m_UpFuel.set(0);
    }

     public void GetCorrente() {
        double currentUpFuel = m_UpFuel.getOutputCurrent();
        SmartDashboard.putNumber("Corrente Motor UpFuel", currentUpFuel);
    }

    public void GetTemperature() {
        double temperatureUpFuel = m_UpFuel.getMotorTemperature();
        SmartDashboard.putNumber("Temperatura Motor UpFuel", temperatureUpFuel);
    }
}

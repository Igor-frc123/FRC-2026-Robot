package frc.robot.subsystems.Shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class ShooterSub extends SubsystemBase {

    //Variáveis
    double openLoopRampRateShooter = 1;
    double stopFuel = 0;
    
    //Atributos
    private SparkMax m_Shooter = new SparkMax(8, MotorType.kBrushless);


    //Construtores
    public ShooterSub() {
        //Config
        SparkMaxConfig configShooter = new SparkMaxConfig();

        configShooter
        .idleMode(IdleMode.kCoast)
        .inverted(OperatorConstants.invertedShooter)
        .openLoopRampRate(openLoopRampRateShooter);


        m_Shooter.configure(configShooter, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    //Método para arremessar o combustível
    public void ThrowFuel(double power) {
        m_Shooter.set(power);
    }

    //Método para parar o combustível
     public void StopThrowFuel() {
        m_Shooter.set(stopFuel);
    }

    //Método para pegar a Corrente
    public void GetCorrente() {
        double currenteShooter = m_Shooter.getOutputCurrent();
        SmartDashboard.putNumber("Corrente Motor Shooter", currenteShooter);
    }

    //Método para pegar a temperatura
    public void GetTemperature() {
        double temperatureShooter = m_Shooter.getMotorTemperature();
        SmartDashboard.putNumber("Temperatura Motor Shooter", temperatureShooter); 
    }
}

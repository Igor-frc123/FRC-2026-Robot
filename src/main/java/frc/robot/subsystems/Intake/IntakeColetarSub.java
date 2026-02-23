package frc.robot.subsystems.Intake;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class IntakeColetarSub extends SubsystemBase {

    double stopColetar = 0;
    double openLoopRampRate = 1;

    private SparkMax m_Coletar = new SparkMax(7, MotorType.kBrushless);

    //Construtor
    public IntakeColetarSub() {
        SparkMaxConfig config = new SparkMaxConfig();

        config
        .idleMode(IdleMode.kBrake)
        .inverted(OperatorConstants.invertedIntakeColetar)
        .openLoopRampRate(openLoopRampRate);

        m_Coletar.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }


    //Método para Coletar
    public void Coletar(double power) {
        m_Coletar.set(power);
    }

    //Método para Inverter
    public void InvertedColetar(double power) {
        m_Coletar.set(-power);
    }

    //Parar Coletar
    public void StopColetar() {
        m_Coletar.set(stopColetar);
    }

    //Pegar a corrente
    public void GetCorrente() {
        double current =  m_Coletar.getOutputCurrent();
        SmartDashboard.putNumber("Corrente Motor Coletar", current);
       
    }

    //Getter temperatura
    public void GetTemperature() {
        double temperature = m_Coletar.getMotorTemperature();
        SmartDashboard.putNumber("Temperatura Motor Coletar", temperature);
    }

    //Periodic
    @Override
    public void periodic() {
        GetCorrente();
        GetTemperature();
    }
}

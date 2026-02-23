package frc.robot.subsystems.Intake;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class GiroIntakeSub extends SubsystemBase{

    private SparkMax motor_Giro = new SparkMax(6, MotorType.kBrushless);
    private SparkClosedLoopController pidMotorGiro = motor_Giro.getClosedLoopController();
    private RelativeEncoder encoderMotor = motor_Giro.getEncoder();

    double closedLoopRampRate = 1;
    double openLoopRampRate = 0.1;

    //PID
    double p = 0.05;
    double i = 0;
    double d = 0;

   //Max e Min de OutPut 
    double maxOutput = 0.2;
    double minOutPut = -0.2;

    public GiroIntakeSub() {
        //Config
        SparkMaxConfig config = new SparkMaxConfig();
       
        //Aplicação da Config
        config
        .idleMode(IdleMode.kCoast)
        .inverted(OperatorConstants.invertedGiroIntake)
        .closedLoopRampRate(closedLoopRampRate)
        .openLoopRampRate(openLoopRampRate);

        config
        .closedLoop
        .p(p)
        .i(i)
        .d(d)
        .outputRange(minOutPut, maxOutput);
        
        motor_Giro.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        encoderMotor.setPosition(0);

    }


    //Ir para a posição
    public void GoToPosition(double position) {
        pidMotorGiro.setSetpoint(position, ControlType.kPosition);
    }

    //Voltar o Intake
    public void VoltarIntake(double position) {
        pidMotorGiro.setSetpoint(position, ControlType.kPosition);
    }

    //Parar o Giro
    public void StopGiroIntake() {
        double positionStop = encoderMotor.getPosition();
        pidMotorGiro.setSetpoint(positionStop,ControlType.kPosition);
    }
    
    //Método para pegar a corrente
    public void GetCorrente() {
        double corrente = motor_Giro.getOutputCurrent();
        SmartDashboard.putNumber("Corrente Motor Giro", corrente);
    }


    //Método ir para pegar a posição
    public double GetPosition() {
        double position = encoderMotor.getPosition();
        SmartDashboard.putNumber("Posição Motor Giro", position);

        return position;
    }

    //Periodic
    @Override
    public void periodic() {
        GetCorrente();
        GetPosition();
        
    }
}

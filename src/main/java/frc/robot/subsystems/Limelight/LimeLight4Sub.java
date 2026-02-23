package frc.robot.subsystems.Limelight;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LimeLight4Sub extends SubsystemBase{
    
    //NetworkTable
    private NetworkTable table4 = NetworkTableInstance.getDefault().getTable("limelight");


        //==================== LIMELIGHT 4 ====================

    //tv: Tem alvo válido? (0 = não, 1 = sim)
    public boolean HasTarget(){
        return table4.getEntry("tv").getDouble(0) == 1;
    }

    //tx: Erro horizontal (em graus)
    public double getTx() {
        return table4.getEntry("tx").getDouble(0);
    }
    
    //ty: Erro vertical
    public double getTy() {
        return table4.getEntry("ty").getDouble(0);
    }

    //ta: Área do alvo (proxy de distância)
    public double getTa() {
        return table4.getEntry("ta").getDouble(0);
    }


    
}

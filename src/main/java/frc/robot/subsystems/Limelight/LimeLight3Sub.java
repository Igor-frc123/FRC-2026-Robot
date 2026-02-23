package frc.robot.subsystems.Limelight;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.LimelightHelpers;

public class LimeLight3Sub extends SubsystemBase{

    private NetworkTable LimeLight3 = NetworkTableInstance.getDefault().getTable("limelight-back");
    

    //==================== LIMELIGHT 3 ====================

    //tv: Tem alvo válido? (0 = não, 1 = sim)
    public boolean HasTarget(){
        return LimeLight3.getEntry("tv").getDouble(0) == 1;
    }

    //tx: Erro horizontal (em graus)
    public double getTx() {
        return LimeLight3.getEntry("tx").getDouble(0);
    }
    
    //ty: Erro vertical
    public double getTy() {
        return LimeLight3.getEntry("ty").getDouble(0);
    }

    //ta: Área do alvo (proxy de distância)
    public double getTa() {
        return LimeLight3.getEntry("ta").getDouble(0);
    }
}

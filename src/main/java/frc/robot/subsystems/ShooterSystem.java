package frc.robot.subsystems;

// import com.revrobotics.spark.SparkBase.PersistMode;
// import com.revrobotics.spark.SparkBase.ResetMode;
// import com.revrobotics.spark.SparkClosedLoopController;
// import com.revrobotics.spark.SparkRelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;


// import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class ShooterSystem extends SubsystemBase{
 private final SparkMax Shootercontrolld = new SparkMax(5,MotorType.kBrushless);
 private final SparkMax Shootercontrolfol = new SparkMax(6,MotorType.kBrushless);
 private final SparkMax AgitatorMotor = new SparkMax(4,MotorType.kBrushless);

 public ShooterSystem(){
    SparkMaxConfig followConfig = new SparkMaxConfig();
    followConfig.follow(Shootercontrolld, true);

    Shootercontrolfol.configure(followConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    
 }
 
 public void runShooterWithAgtator(double Agitatorspeed, double ShooterControlspeed){
    AgitatorMotor.set(Agitatorspeed);
    Shootercontrolld.set(ShooterControlspeed);
 }
 public void StopAll() {
    AgitatorMotor.set(0.0);
    Shootercontrolld.set(0.0);
 }
 @Override
 public void periodic(){

 }
    
}

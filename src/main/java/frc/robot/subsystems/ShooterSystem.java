package frc.robot.subsystems;


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;



import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class ShooterSystem extends SubsystemBase{
 private final SparkMax Shootercontrolld = new SparkMax(5,MotorType.kBrushless);  //shooter控制
 private final SparkMax Shootercontrolfol = new SparkMax(6,MotorType.kBrushless);  //shooter控制的Follow
 private final SparkMax AgitatorMotor = new SparkMax(4,MotorType.kBrushless);  //球的擾動馬達

 public ShooterSystem(){
    SparkMaxConfig followConfig = new SparkMaxConfig();  //宣告shooter配置檔
    followConfig.follow(Shootercontrolfol, true);  //shooter follow馬達反轉

    Shootercontrolld.configure(followConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    
 }
 
 public void runShooterWithAgtator(double Agitatorspeed, double ShooterControlspeed){
    AgitatorMotor.set(Agitatorspeed);  //擾動速度
    Shootercontrolld.set(ShooterControlspeed);  //Shooter速度  
 }
 public void StopAll() {
    AgitatorMotor.set(0.0);
    Shootercontrolld.set(0.0);
 }
 @Override
 public void periodic(){

 }
    
}

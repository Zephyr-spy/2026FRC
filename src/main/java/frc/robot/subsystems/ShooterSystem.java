package frc.robot.subsystems;


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;



import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;


public class ShooterSystem extends SubsystemBase{
      private final SparkMax controlld = new SparkMax(5,MotorType.kBrushless);  //shooter控制
      private final SparkMax controlfol = new SparkMax(6,MotorType.kBrushless);  //shooter控制的Follow
      private final SparkMax AgitatorMotor = new SparkMax(Constants.ShooterContants.kAgitator,MotorType.kBrushless);  //球的擾動馬達
      private final SparkMax shooterLeaderMotor = new SparkMax(Constants.ShooterContants.kshooterLeader,MotorType.kBrushless);
      private final SparkMax shooterFollowMotor = new SparkMax(Constants.ShooterContants.kshooterFollow,MotorType.kBrushless);  //球的擾動馬達
   public ShooterSystem(){
      SparkMaxConfig followConfig = new SparkMaxConfig();  //宣告shooter配置檔
      SparkMaxConfig shooterConfig = new SparkMaxConfig();
   
      followConfig.follow(controlfol, true);  //shooter follow馬達反轉
      shooterConfig.follow(shooterFollowMotor, true);
   
      controlld.configure(followConfig, 
         ResetMode.kResetSafeParameters, 
            PersistMode.kPersistParameters);
      shooterLeaderMotor.configure(shooterConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
   }
 
   /**
    * 
    * @param Agitatorspeed 1.0 ~ -1.0
    * @param Controlspeed 1.0 ~ -1.0
    */
   public void runControlWithAgtator(double Agitatorspeed, double Controlspeed){
      AgitatorMotor.set(Agitatorspeed);  //擾動速度
      controlld.set(Controlspeed);  //Shooter速度  
   }
   /**
    * 
    * @param Shooterspeed 1.0 ~ -1.0
    */
   public void runShooter(double Shooterspeed){
      shooterLeaderMotor.set(Shooterspeed);
   }
   public void stopAll() {
      AgitatorMotor.set(0.0);
      controlld.set(0.0);
   }
 @Override
 public void periodic(){

 }
    
}

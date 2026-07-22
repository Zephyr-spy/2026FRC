package frc.robot.subsystems;


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;


public class ShooterSystem extends SubsystemBase{
   private final SparkMax controlld = new SparkMax(Constants.ShooterContants.kControlL,MotorType.kBrushless);  //shooter控制
   private final SparkMax controlfol = new SparkMax(Constants.ShooterContants.kControlF,MotorType.kBrushless);  //shooter控制的Follow
   private final SparkMax AgitatorMotor = new SparkMax(Constants.ShooterContants.kAgitator,MotorType.kBrushless);  //球的擾動馬達
   private final SparkMax shooterLeaderMotor = new SparkMax(Constants.ShooterContants.kshooterLeader,MotorType.kBrushless);
   private final SparkMax shooterFollowMotor = new SparkMax(Constants.ShooterContants.kshooterFollow,MotorType.kBrushless);  //球的擾動馬達
   
   private ShooterStatus status;
   public enum ShooterStatus{
      HIGH(Constants.ShooterContants.kHightSpeed),
      MEDIUM(Constants.ShooterContants.kMediumSpeed),
      SLOW(Constants.ShooterContants.kSlowSpeed),
      OUT(Constants.ShooterContants.kControlLOutSpeed),
      STOP(0);

      private final double shooterSpeed;
      private final double agitatorSpeed;
      private final double controlSpeed;

      ShooterStatus(double Shooterspeed, double Agitatorspeed, double Controlspeed){
         this.shooterSpeed = Shooterspeed;
         this.agitatorSpeed = Agitatorspeed;
         this.controlSpeed = Controlspeed;
      }

      ShooterStatus(double Shooterspeed) {
         this.shooterSpeed = Shooterspeed;
         this.agitatorSpeed = Constants.ShooterContants.kAgitatSpeed;
         this.controlSpeed = Constants.ShooterContants.kControlLSpeed;
      }


      public double getAgitatorSpeed() {
          return agitatorSpeed;
      }

      public double getControlSpeed() {
          return controlSpeed;
      }

      public double getShooterSpeed() {
          return shooterSpeed;
      }
   }
   public ShooterSystem(){
      SparkMaxConfig followConfig = new SparkMaxConfig();  //宣告shooter配置檔
      SparkMaxConfig shooterConfig = new SparkMaxConfig();
      
      this.status = ShooterStatus.STOP;
      
      followConfig.follow(controlfol, true);  //shooter follow馬達反轉
      shooterConfig.follow(shooterFollowMotor, true);
   
      controlld.configure(
         followConfig, 
         ResetMode.kResetSafeParameters, 
         PersistMode.kPersistParameters
      );
      shooterLeaderMotor.configure(
         shooterConfig, 
         ResetMode.kResetSafeParameters, 
         PersistMode.kPersistParameters
      );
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
   public void setShooter(ShooterStatus status){
      this.status = status;
   }

   public ShooterStatus getShooter(){
      return this.status;
   }
   
   public void stopAll() {
      AgitatorMotor.set(0.0);
      controlld.set(0.0);
      shooterLeaderMotor.set(0.0);
   }
   @Override
   public void periodic(){
      shooterLeaderMotor.set(this.status.getShooterSpeed());
      controlfol.set(this.status.getShooterSpeed());
      AgitatorMotor.set(this.status.getShooterSpeed());
   }  

   
   public Command setStatus(ShooterStatus status) {
      return runEnd(
         () -> this.setShooter(status),
         () -> this.setShooter(ShooterStatus.STOP)
      );
   }


}

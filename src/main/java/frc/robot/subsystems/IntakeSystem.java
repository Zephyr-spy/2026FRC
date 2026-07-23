package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
public class IntakeSystem extends SubsystemBase{
    private final SparkMax intakeMotor = new SparkMax(Constants.IntakeConstants.kIntakeMotorId, SparkMax.MotorType.kBrushless);
    private final SparkMax ArmFwMotor = new SparkMax(Constants.IntakeConstants.kArmFw, SparkMax.MotorType.kBrushless);
    private final SparkMax ArmLdMotor = new SparkMax(Constants.IntakeConstants.kArmLd, SparkMax.MotorType.kBrushless);
    
    SparkMaxConfig ArmLdMotorConfig = new SparkMaxConfig();
    SparkMaxConfig ArmFwMotorConfig = new SparkMaxConfig();
    public IntakeSystem(){
        
        SparkMaxConfig ArmConfig = new SparkMaxConfig();
        ArmLdMotorConfig.follow(ArmFwMotor);

        ArmConfig.inverted(true)
                .idleMode(IdleMode.kBrake);
        ArmLdMotor.configure(
        ArmConfig, 
        ResetMode.kResetSafeParameters, 
        PersistMode.kPersistParameters
        );
    }
    //intake啟動馬達速度
    public void runIntake(double speed){
        intakeMotor.set(speed);  //intake馬達速度

    }
    //關閉intake
    public void stopIntake(){
        intakeMotor.set(0);
    }
    //Aim up
    public void runArm(double speed){
        ArmLdMotor.set(speed);  //intake馬達速度

    }
    public void stopArm(){
        ArmLdMotor.set(0);
    }
    @Override
    public void periodic(){

    }

}

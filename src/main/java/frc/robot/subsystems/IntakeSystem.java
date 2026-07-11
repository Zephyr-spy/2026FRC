package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
public class IntakeSystem extends SubsystemBase{
    private final SparkMax intakeMotor;

    public IntakeSystem(){
        intakeMotor = new SparkMax(1, SparkMax.MotorType.kBrushless);  //intake馬達

    }
    //intake啟動馬達速度
    public void runIntake(double speed){
        intakeMotor.set(speed);  //intake馬達速度
    }
    //關閉intake
    public void stopIntake(){
        intakeMotor.set(0);
    }
    @Override
    public void periodic(){

    }
}

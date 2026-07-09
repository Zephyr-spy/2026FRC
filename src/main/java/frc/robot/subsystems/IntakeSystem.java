package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
public class IntakeSystem extends SubsystemBase{
    private final SparkMax intakeMotor;

    public IntakeSystem(){
        intakeMotor = new SparkMax(1, SparkMax.MotorType.kBrushless);

    }
    public void runIntake(double speed){
        intakeMotor.set(speed);
    }
    public void stopIntake(){
        intakeMotor.set(0);
    }
    @Override
    public void periodic(){

    }
}

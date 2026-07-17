package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

public class Tank {
    private final SparkMax LeaderMotor;
    private final SparkMax FollowMotor;
    
    private final RelativeEncoder encoder;
    
    private final SparkClosedLoopController controller;

    public final SparkMaxConfig followMotorConfig = new SparkMaxConfig();
    public final SparkMaxConfig leaderMotorConfig = new SparkMaxConfig();
    public Tank(int leader, int follow, boolean invered){
        this.LeaderMotor = new SparkMax(leader, MotorType.kBrushless);
        this.FollowMotor = new SparkMax(follow, MotorType.kBrushless);
        
        LeaderMotor.configure(leaderMotorConfig.inverted(invered), 
            ResetMode.kResetSafeParameters, 
            PersistMode.kNoPersistParameters
        );

        FollowMotor.configure(followMotorConfig.inverted(invered), 
            ResetMode.kResetSafeParameters, 
            PersistMode.kNoPersistParameters
        );

        this.encoder = LeaderMotor.getEncoder();
        this.controller = LeaderMotor.getClosedLoopController();
    }

    public double getPosition() {
        return encoder.getPosition();
    }

    public double getVelocity() {
        return encoder.getVelocity();
    }

    public void resetEncoder() {
        encoder.setPosition(0);
    }

    public void setVelocity(double velocity) {
        controller.setSetpoint(velocity, ControlType.kVelocity);
    }
}

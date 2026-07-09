package frc.robot.subsystems;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;
   
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
public class DriverSubsystem extends SubsystemBase {

    private final SparkMax m_leftMotor = new SparkMax(DriveConstants.kLeftMotorPort, MotorType.kBrushless);
    private final SparkMax m_rightMotor = new SparkMax(DriveConstants.kRightFollowerMotorPort, MotorType.kBrushless);
    private final SparkMax m_leftFollow = new SparkMax(DriveConstants.kLeftFollowerMotorPort, MotorType.kBrushless);
    private final SparkMax m_rightFollow = new SparkMax(DriveConstants.kRightMotorPort, MotorType.kBrushless);
    SparkMaxConfig leftMotorConfig = new SparkMaxConfig();
    SparkMaxConfig rightMotorConfig = new SparkMaxConfig();
    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();
    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();

    private final DifferentialDrive m_drive = new DifferentialDrive(m_leftMotor, m_rightMotor);


    public DriverSubsystem() {
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        SparkMaxConfig rightConfig = new SparkMaxConfig();
        leftFollowerConfig.follow(m_leftMotor);
        rightFollowerConfig.follow(m_rightMotor);
        

          
        leftConfig.inverted(true);
        
        m_leftMotor.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_leftFollow.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_rightMotor.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_rightFollow.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }

    public void tankDrive(double leftSpeed, double rightSpeed, double rightFollowSpeed, double leftFollowSpeed) {
        m_drive.tankDrive(leftSpeed, rightSpeed);
    }
    public void arcadeDrive(double forward, double rotation){
        m_drive.arcadeDrive(forward, rotation);
    }
}

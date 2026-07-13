package frc.robot.subsystems;

//WPI底盤庫和子系統基礎類別
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
//匯入can id常數設定檔
import frc.robot.Constants.DriveConstants;
   
//rev SparkMax相關類別
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;

public class DriverSubsystem extends SubsystemBase {

    private final SparkMax m_leftMotor = new SparkMax(DriveConstants.kLeftMotorPort, MotorType.kBrushless);  //左前底盤馬達
    private final SparkMax m_rightMotor = new SparkMax(DriveConstants.kRightFollowerMotorPort, MotorType.kBrushless);  //右前底盤馬達
    private final SparkMax m_leftFollow = new SparkMax(DriveConstants.kLeftFollowerMotorPort, MotorType.kBrushless);  //左底盤Foollow
    private final SparkMax m_rightFollow = new SparkMax(DriveConstants.kRightMotorPort, MotorType.kBrushless);  //右底盤Follow
   //宣告馬達配置檔(config)
    SparkMaxConfig leftConfig = new SparkMaxConfig();
    SparkMaxConfig rightConfig = new SparkMaxConfig();
    SparkMaxConfig leftFollowerConfig = new SparkMaxConfig();
    SparkMaxConfig rightFollowerConfig = new SparkMaxConfig();

    private final DifferentialDrive m_drive = new DifferentialDrive(m_leftMotor, m_rightMotor);  //自動計算左右馬達該給多少速度


    public DriverSubsystem() {
        
        leftFollowerConfig.follow(m_leftMotor); //左馬達跟隨
        rightFollowerConfig.follow(m_rightMotor);  //右馬達跟隨
        

        leftConfig.inverted(true);  //左馬達反轉 
        
       //重置馬達預設值,將設定燒進馬達控制器
        m_leftMotor.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);  
        m_leftFollow.configure(leftFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_rightMotor.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_rightFollow.configure(rightFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }

    
    /**
     * 坦克控制模式
     * @param leftSpeed 左速度
     * @param rightSpeed
     * @param rightFollowSpeed
     * @param leftFollowSpeed
     */
    public void tankDrive(double leftSpeed, double rightSpeed, double rightFollowSpeed, double leftFollowSpeed) {
        m_drive.tankDrive(leftSpeed, rightSpeed);
    }
    public void arcadeDrive(double forward, double rotation){
        m_drive.arcadeDrive(forward, rotation);
    }
}

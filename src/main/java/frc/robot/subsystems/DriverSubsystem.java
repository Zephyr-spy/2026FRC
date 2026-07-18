package frc.robot.subsystems;

import com.pathplanner.lib.config.RobotConfig;
import com.studica.frc.AHRS;
import com.studica.frc.AHRS.NavXComType;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.estimator.DifferentialDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.DifferentialDriveWheelPositions;
import edu.wpi.first.math.kinematics.DifferentialDriveWheelSpeeds;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.subsystems.DriverSubsystem;
public class DriverSubsystem extends SubsystemBase {
    private final Tank leftSide;
    private final Tank righSide;

    private final DifferentialDrivePoseEstimator estimator;
    
    private final Field2d field;

    private final AHRS gyro;

    private Pose2d simPose2d;
    private ChassisSpeeds lastChassisSpeeds;
    public DriverSubsystem() {
        this.field = new Field2d();
        SmartDashboard.putData("field", field);

        this.gyro = new AHRS(NavXComType.kMXP_SPI);
        gyro.reset();

        this.simPose2d = new Pose2d();
        this.lastChassisSpeeds = new ChassisSpeeds();

        this.leftSide = new Tank(
            Constants.DriveConstants.kLeftMotorPort,
            Constants.DriveConstants.kLeftFollowerMotorPort,
            true
        );

        this.righSide = new Tank(
            Constants.DriveConstants.kRightMotorPort,
            Constants.DriveConstants.kRightFollowerMotorPort,
            true
        );

        this.estimator = new DifferentialDrivePoseEstimator(
            Constants.DriveConstants.kDifferentialDriveKinematics,
            getRotation2d(), 
            leftSide.getPosition(),
            new Pose2d(),
            VecBuilder.fill(0.1, 0.1, 0.1),
            VecBuilder.fill(0.7, 0.7, 9999999)
        );

        RobotConfig config = null;
        try{      
            config = RobotConfig.fromGUISettings();
        }catch(Exception e) {
            e.printStackTrace();
        }
    }

    public Rotation2d getRotation2d() {
        if(RobotBase.isReal()) {
            return gyro.getRotation2d();
        }else{
            return simPose2d.getRotation();

        }
    }

    public ChassisSpeeds getChassisSpeeds() {
        if(RobotBase.isReal()) {
            return Constants.DriveConstants.kDifferentialDriveKinematics.toChassisSpeeds(
                new DifferentialDriveWheelSpeeds(
                    leftSide.getVelocity(),
                    righSide.getVelocity()
                    ),
                );   
        }else{
            return this.lastChassisSpeeds;
        }
    }

    public DifferentialDriveWheelPositions gWheelPositions() {
        return new DifferentialDriveWheelPositions(
            leftSide.getPosition(), 
            righSide.getPosition()
        );
    }

    public Pose2d getTarget() {
        Pose2d target;
        var alliance = DriverStation.getAlliance().orElse(DriverStation.Alliance.Red);
        if(alliance == DriverStation.Alliance.Blue) {
            if(getPose().getX()<4.7) {
                target = Constants.AimConstants.BLUE_POSE2D;  
            }else {
                target = new Pose2d(
                    Constants.AimConstants  
                )
            }
        }
    }
}

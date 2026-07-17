package frc.robot.subsystems;

import com.studica.frc.AHRS;
import com.studica.frc.AHRS.NavXComType;

import edu.wpi.first.math.estimator.DifferentialDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriverSubsystem extends SubsystemBase {
    private final Tank leftSide;
    private final Tank righSide;

    private final DifferentialDrivePoseEstimator estimator;
    
    private final Field2d field;

    private final AHRS gyro;

    private Pose2d simpose2d;
    private ChassisSpeeds lastChassisSpeeds;
    public DriverSubsystem() {
        this.field = new Field2d();
        SmartDashboard.putData("field", field);

        this.gyro = new AHRS(NavXComType.kMXP_SPI);
    }
}

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.AimPID.AimCommand;
import frc.robot.subsystems.IntakeSystem;
import frc.robot.subsystems.ShooterSystem;
import frc.robot.subsystems.ShooterSystem.ShooterStatus;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj.XboxController;
// import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.math.kinematics.ChassisSpeeds;
// import edu.wpi.first.math.kinematics.DifferentialDriveWheelPositions;
// import edu.wpi.first.math.kinematics.DifferentialDriveWheelSpeeds;
// import edu.wpi.first.wpilibj.DriverStation;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // private final DriverSubsystem m_driverSystem = new DriverSubsystem();
  private final IntakeSystem m_intake = new IntakeSystem();
  // private final ShooterSystem m_shooter = new ShooterSystem();
  private final DriverSubsystem tank = new DriverSubsystem();
  private final SlewRateLimiter linearLimiter = new SlewRateLimiter(3.0);
  private final SlewRateLimiter angularLimiter = new SlewRateLimiter(2.0);
  
  private final ShooterSystem shooter = new ShooterSystem();
  
  private final CommandXboxController m_driverController = new CommandXboxController(0);  
  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    tank.setDefaultCommand(
      new RunCommand(
        () -> tank.drive(
          -Constants.DriveConstants.kNoramlLinearVelocityScale * linearLimiter.calculate(
            MathUtil.applyDeadband(
              m_driverController.getLeftY(),
              Constants.OIConstants.kDeadZone
            )
        ),
          -Constants.DriveConstants.kNoramlAngularVelocityScale * angularLimiter.calculate(
            MathUtil.applyDeadband(
              m_driverController.getRightX(),
              Constants.OIConstants.kDeadZone
            )
          )
      ),
      tank
    )
  );
  shooter.setDefaultCommand(shooter.setStatus(ShooterStatus.STOP));
  configureBindings();
    }

  private void configureBindings(){
    //按A吸球
    m_driverController.a().whileTrue(
      m_intake.runEnd(()->m_intake.runIntake(Constants.IntakeConstants.kIntakeMotorSpeed)
        ,()-> m_intake.stopIntake())
    );
    //按B吐球
    m_driverController.b().whileTrue(
      m_intake.runEnd(
        ()-> m_intake.runIntake(Constants.IntakeConstants.kOutakeMotorSpeed),
        ()-> m_intake.stopIntake()
      )
    );

    m_driverController.leftTrigger().whileTrue(
      shooter.setStatus(ShooterSystem.ShooterStatus.MEDIUM)
    );

    m_driverController.rightTrigger().whileTrue(
    shooter.setStatus(ShooterSystem.ShooterStatus.HIGH)
    );
      
    m_driverController.rightBumper().whileTrue(
    shooter.setStatus(ShooterSystem.ShooterStatus.SLOW)
    );

    m_driverController.pov(0).whileTrue(
      m_intake.runEnd(
        ()-> m_intake.runArm(Constants.IntakeConstants.kArmUpSpeed),
        ()-> m_intake.stopArm()
      ) //Arm up
    );
    m_driverController.pov(180).whileTrue(
      m_intake.runEnd(
        ()-> m_intake.runArm(Constants.IntakeConstants.kArmDownSpeed),
        ()-> m_intake.stopArm()
      ) //Arm down
    );
    m_driverController.x().whileTrue(
      new AimCommand(tank, m_driverController)
    );
    
  }

  public Command getAutonomousCommand(){
    return null;
  }
}

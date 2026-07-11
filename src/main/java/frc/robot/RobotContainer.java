// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.DriverSubsystem;
import frc.robot.subsystems.IntakeSystem;
import frc.robot.subsystems.ShooterSystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  private final DriverSubsystem m_driverSubystem = new DriverSubsystem();
  private final IntakeSystem m_intake = new IntakeSystem();
  private final ShooterSystem m_shooter = new ShooterSystem();
      
  private final CommandXboxController m_driverController = new CommandXboxController(0);
  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
   m_driverSubystem.setDefaultCommand(
    new RunCommand(
      () -> {
        m_driverSubystem.arcadeDrive(
          -m_driverController.getLeftY(),
          m_driverController.getRightX()
        );
      },
      m_driverSubystem
    )  
   );
      
    
    configureBindings();
  }

  private void configureBindings(){
    //按A吸球
    m_driverController.a().whileTrue(
      m_intake.runEnd(()->m_intake.runIntake(0.7),()-> m_intake.stopIntake())
    );
    //按B吐球
    m_driverController.b().whileTrue(
      m_intake.runEnd(()->m_intake.runIntake(-0.7),()-> m_intake.stopIntake())
    );
    //按X射球
    m_driverController.x().whileTrue(
      m_shooter.runEnd(()->m_shooter.runShooterWithAgtator(0.7,0.7),()-> m_shooter.StopAll())
    );
    
    //按Y射球馬達反轉(防卡球)
    //m_driverController.y().whileTrue(
      //m_shooter.runEnd(()->m_shooter.runShooterWithAgtator(-0.5,-0.3),()-> m_shooter.StopAll())
    //);
  }
 public Command getAutonomousCommand(){
  return null;
 }
}

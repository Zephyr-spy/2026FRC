// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class DriveConstants {
    public static final int kLeftMotorPort = 2;
    public static final int kLeftFollowerMotorPort = 1;
    public static final int kRightMotorPort = 4;
    public static final int kRightFollowerMotorPort = 3;
    public static final int kDriverControllerPort = 0;  
    
  
  
    public static final int kIntakeMotorId = 5;
    public static final int kSensorDiochannel = 0;

    public static final double kIntakespeed = 0.5;
    public static final double kouttakespeed = -0.5;

    
  }
  public static class ShooterContants {
    public static final int kAgitator = 6;
    public static final int kShootercontrolL = 7;
    public static final int kShootercontrolF = 8;
    
    public static final double kAgitatorspeed = 1;
    public static final double kShootercontrolLspeed = 0.7;
    public static final double kShootercontrolFspeed = 0.7;


  }
}

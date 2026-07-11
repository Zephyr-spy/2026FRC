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
    public static final int kLeftMotorPort = 2;  //左主馬達腳位
    public static final int kLeftFollowerMotorPort = 1;  //左跟隨馬達腳位
    public static final int kRightMotorPort = 4;  //右主馬達腳位
    public static final int kRightFollowerMotorPort = 3;  //右跟隨馬達腳位
    public static final int kDriverControllerPort = 0;   //搖桿在電腦usb連接埠
    
  }
  public static class IntakeConstants {
    public static final int kIntakeMotorId = 5;  //intake canid
    public static final int kSensorDiochannel = 0;  //roborio Dio腳位
    }


    
  
  public static class ShooterContants {
    public static final int kAgitator = 6;  //擾動馬達腳位
    public static final int kShootercontrolL = 7;  //主shooter馬達腳位
    public static final int kShootercontrolF = 8;  //跟隨shooter馬達腳位
    


  }
}

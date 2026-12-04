// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

public final class Constants {

  public static final class ShooterConstants {
  public static final int LEFT_LAUNCHER_CAN_ID = 5;
  public static final int RIGHT_LAUNCHER_CAN_ID = 6;
  public static final int FEEDER_CAN_ID = 8;
}


  public static class DriveConstants {

    // Motor controller ID'leri
    public static final int LEFT_LEADER_ID = 1;
    public static final int LEFT_FOLLOWER_ID = 3;
    public static final int RIGHT_LEADER_ID = 2;
    public static final int RIGHT_FOLLOWER_ID = 4;

    //Driverrain motorları için akım limiti (A = 60)

    public static final int DRIVE_MOTOR_CURRENT_LIMIT = 60;

  }


  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }
}

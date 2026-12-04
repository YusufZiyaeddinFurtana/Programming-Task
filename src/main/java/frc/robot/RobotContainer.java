package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.subsystems.DrivetrainSubsystem;

public class RobotContainer {
  private final DrivetrainSubsystem drivetrain = new DrivetrainSubsystem();
  private final CommandXboxController driver =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {
    drivetrain.setDefaultCommand(
      drivetrain.runEnd(this::driveWithJoysticks, drivetrain::stop));
  }

  private void driveWithJoysticks() {
     // İleri itilen sol stick negatif değer verdiği için işaretini çevirenzi
    if (DriverStation.isTeleopEnabled()) {
      drivetrain.driveArcade(-driver.getLeftY(), -driver.getRightX());
    } else {
      drivetrain.stop();
    }
  }

  public Command getAutonomousCommand() {
    return null;
  }
}
package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {
  // İki atıcı makara ve topu makaralara taşıyan feeder.
  private final SparkMax leftLauncher =
      new SparkMax(ShooterConstants.LEFT_LAUNCHER_CAN_ID, MotorType.kBrushless);
  private final SparkMax rightLauncher =
      new SparkMax(ShooterConstants.RIGHT_LAUNCHER_CAN_ID, MotorType.kBrushless);
  private final SparkMax feeder =
      new SparkMax(ShooterConstants.FEEDER_CAN_ID, MotorType.kBrushed);

  public ShooterSubsystem() {
    // sol atıcı motor ters yöne çevrilenzi.
    SparkMaxConfig leftConfig = new SparkMaxConfig();
    leftConfig.inverted(true);
    leftLauncher.configure(
        leftConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
  }

  public void setLauncherPower(double power) {
    leftLauncher.set(power);
    rightLauncher.set(power);
  }

  public void setFeederPower(double power) {
    feeder.set(power);
  }

  // Üç motorun çıkışı durdurulanzi.
  public void stop() {
    leftLauncher.stopMotor();
    rightLauncher.stopMotor();
    feeder.stopMotor();
  }
}
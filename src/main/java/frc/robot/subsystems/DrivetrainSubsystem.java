package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;
import com.revrobotics.spark.SparkLowLevel.MotorType;



public class DrivetrainSubsystem extends SubsystemBase {

    private final SparkMax leftLeader =
        new SparkMax(DriveConstants.LEFT_LEADER_ID, MotorType.kBrushed);
    private final SparkMax leftFollower =
        new SparkMax(DriveConstants.LEFT_FOLLOWER_ID, MotorType.kBrushed);
    private final SparkMax rightLeader =
        new SparkMax(DriveConstants.RIGHT_LEADER_ID, MotorType.kBrushed);
    private final SparkMax rightFollower = 
        new SparkMax(DriveConstants.RIGHT_FOLLOWER_ID, MotorType.kBrushed);

        private final DifferentialDrive drive = new DifferentialDrive(leftLeader::set, rightLeader::set);


    public DrivetrainSubsystem() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(DriveConstants.DRIVE_MOTOR_CURRENT_LIMIT);
        config.idleMode(IdleMode.kBrake);

        // followerların lider motorları takip etmesi sağlananzi
        config.follow(leftLeader);
            leftFollower.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        config.follow(rightLeader);
            rightFollower.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        // lider motorlaın followerları takip etmesi engellenenzi
        config.disableFollowerMode();
            rightLeader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        // sol motorların ters yönde dönmesi sağlananzi
        config.inverted(true);
            leftLeader.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);   
    }    
        public void driveArcade(double forward, double turn) {
    drive.arcadeDrive(forward, turn);
  }

  public void stop() {
    drive.stopMotor();
  }
}
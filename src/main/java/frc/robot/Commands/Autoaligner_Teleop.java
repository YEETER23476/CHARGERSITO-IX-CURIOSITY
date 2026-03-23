// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Commands;
import frc.robot.LimelightHelpers;
import frc.robot.Subsystems.Drive;
import edu.wpi.first.wpilibj2.command.Command;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Autoaligner_Teleop extends Command {
  /** Creates a new Autoaligner_Teleop. */    
  
    private final Drive drive;
    private static final double kP = 0.03;
    private static final double kTolerance = 1.0; 

  public Autoaligner_Teleop(Drive drive) {
    this.drive = drive;
    addRequirements(drive);
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
        boolean hasTarget = LimelightHelpers.getTV("limelight");

        if (hasTarget) {
            double tx = LimelightHelpers.getTX("limelight");
            double rotationSpeed = tx * kP;
            drive.arcadeDrive(0, rotationSpeed); 
        } else {
            drive.arcadeDrive(0, 0); 
        }
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
            drive.arcadeDrive(0, 0);


  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
        double tx = LimelightHelpers.getTX("limelight");
        boolean hasTarget = LimelightHelpers.getTV("limelight");
        return hasTarget && Math.abs(tx) < kTolerance;
  }
}

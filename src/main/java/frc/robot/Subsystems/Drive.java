// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import frc.robot.Constants.DriveConstants;
import edu.wpi.first.wpilibj2.command.*;
import java.util.function.DoubleSupplier;
import com.revrobotics.spark.config.*;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.*;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import frc.robot.LimelightHelpers;


public class Drive extends SubsystemBase {

    SparkMax leftLead = new SparkMax(DriveConstants.LEFT_LEAD_CONTROLLER_IDC, MotorType.kBrushless);
    SparkMax leftFollower = new SparkMax(DriveConstants.LEFT_FOLLOWER_CONTROLLER_IDE, MotorType.kBrushless);
    SparkMax rightLead = new SparkMax(DriveConstants.RIGHT_LEAD_CONTROLLER_IDC, MotorType.kBrushless);
    SparkMax rightFollower = new SparkMax(DriveConstants.RIGHT_FOLLOWER_CONTROLLER_IDI, MotorType.kBrushless);
  

    DifferentialDrive driveBase = new DifferentialDrive(leftLead, rightLead);

    public Command Drivecmd (DoubleSupplier Displacement, DoubleSupplier turn){
    return Commands.run(new Runnable() {
      
      @Override 
      public void run(){driveBase.arcadeDrive(Displacement.getAsDouble(),turn.getAsDouble());}
    }, this);
  } 


  SparkMaxConfig globalConfig = new SparkMaxConfig(); 
  SparkMaxConfig leftLeadConfig = new SparkMaxConfig(); 
  SparkMaxConfig rightLeadConfig = new SparkMaxConfig(); 
  SparkMaxConfig FollowleftConfig = new SparkMaxConfig(); 
  SparkMaxConfig FollowRightConfig = new SparkMaxConfig();
  /** Creates a new Drive. */

  public Drive() {

        globalConfig.idleMode(IdleMode.kCoast);
    
    leftLeadConfig
    .inverted(true)
    .apply(globalConfig);
    
    FollowleftConfig
    .apply(globalConfig)
    .follow(leftLead);

    rightLeadConfig
    .apply(globalConfig)
    .inverted(false);

    FollowRightConfig
    .apply(globalConfig)
    .follow(rightLead);
    
    leftLead.configure(leftLeadConfig, com.revrobotics.spark.SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    leftFollower.configure(FollowleftConfig, com.revrobotics.spark.SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);  
    rightLead.configure(rightLeadConfig, com.revrobotics.spark.SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    rightFollower.configure(FollowRightConfig, com.revrobotics.spark.SparkBase.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
    public void autoDrive(double Lspeed, double Rspeed){
    leftLead.set(Lspeed);
    rightLead.set(Rspeed);
  }
  public void arcadeDrive (double speed, double rotationSpeed){
    driveBase.arcadeDrive(speed, rotationSpeed);
  }
}

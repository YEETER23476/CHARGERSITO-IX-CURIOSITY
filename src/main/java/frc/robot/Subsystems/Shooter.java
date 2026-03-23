// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.*;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants.BoosterandIndexerConstants;
import frc.robot.Constants.ShooterConstants;

public class Shooter extends SubsystemBase {

    SparkFlex shooter1 = new SparkFlex(ShooterConstants.LEAD_SHOOTER_CONTROLLER_ID, MotorType.kBrushless);
    SparkFlex shooter2 = new SparkFlex(ShooterConstants.FOLLOWER_SHOOTER_CONTROLLER_ID, MotorType.kBrushless);
    SparkMax Booster = new SparkMax(BoosterandIndexerConstants.BOOSTER_CONTROLLER_ID, MotorType.kBrushless);
    SparkMax Indexer = new SparkMax(BoosterandIndexerConstants.INDEXER_CONTROLLER_ID, MotorType.kBrushless);

  /** Creates a new Shooter. */
  SparkFlexConfig globalConfig = new SparkFlexConfig(); 
  SparkFlexConfig LeadConfig = new SparkFlexConfig(); 
  SparkFlexConfig FollowerConfig = new SparkFlexConfig(); 
  SparkMaxConfig BoosterConfig = new SparkMaxConfig();
  SparkMaxConfig IndexerConfig = new SparkMaxConfig();
 

  public Shooter() {

  globalConfig.idleMode(IdleMode.kCoast);

  LeadConfig
  .apply(globalConfig)
  .inverted(true);

  FollowerConfig
  .follow(shooter1, true)
  .apply(globalConfig); 

  BoosterConfig
  .apply(globalConfig);
  IndexerConfig
  .apply(globalConfig)
  .follow(Booster);

  shooter1.configure(LeadConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  shooter2.configure(FollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  Booster.configure(BoosterConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  Indexer.configure(IndexerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
    public void yeetFuel(double speed){
      shooter1.set(speed);
      Booster.set(.8*speed);
  }
  public void dontYeetFuel(){
    shooter1.set(0);
    Booster.set(0);
}
}
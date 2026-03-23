// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkMax;

import java.util.function.DoubleSupplier;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.IntakeConstants;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  SparkMax intakeExtender = new SparkMax(IntakeConstants.EXTENDER_CONTROLLER_ID, MotorType.kBrushless);
  SparkMax intake = new SparkMax(IntakeConstants.INTAKE_CONTROLLER_ID, MotorType.kBrushless);

  public Command rackMove (DoubleSupplier rotation){
    return Commands.run(new Runnable() {
      @Override
      public void run(){
        intakeExtender.set(0.5*(rotation.getAsDouble()));
      }
    }, this);
  } 

  public Intake() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
    
  public void EatFuel(double speed){
      intake.set(speed);
  }
  public void dontEatFuel(){
    intake.set(0);
}

}

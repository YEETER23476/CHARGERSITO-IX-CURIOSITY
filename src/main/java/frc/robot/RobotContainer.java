// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ControllerConstants;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Subsystems.Drive;
import frc.robot.Subsystems.Intake;
import frc.robot.Subsystems.Shooter;
import frc.robot.Commands.Autoaligner_Teleop;
import frc.robot.Commands.Autofoward;
import frc.robot.Commands.IntakeFuel;
import frc.robot.Commands.ShootTEST;
import edu.wpi.first.wpilibj.*;

public class RobotContainer {

  private final Drive drivetrain = new Drive();
  private final Shooter mAXShooter = new Shooter();
  private final Intake inatk = new Intake();

  private final CommandXboxController controller1 = new CommandXboxController(ControllerConstants.DRIVE_CONTROL_ID);
  private final CommandXboxController controller2 = new CommandXboxController(ControllerConstants.OPERATOR_CONTROL_ID);


  public RobotContainer() {

    drivetrain.setDefaultCommand(drivetrain.Drivecmd(
      
      new DoubleSupplier() { @Override public double getAsDouble(){return (controller1.getLeftY());}}
    , 
      new DoubleSupplier() { @Override public double getAsDouble(){ return (controller1.getRightX());}}
  )
  );

    inatk.setDefaultCommand(inatk.rackMove(
      new DoubleSupplier() { @Override public double getAsDouble(){return (controller2.getRightX());}}));
    configureBindings();
  }

  private void configureBindings() {
    controller1.a().whileTrue(new Autoaligner_Teleop(drivetrain));
    controller1.x().whileTrue(new ShootTEST(mAXShooter, -.45));
    controller1.b().whileTrue(new ShootTEST(mAXShooter,  .75));
    controller1.y().whileTrue(new ShootTEST(mAXShooter, .50));
    controller1.leftTrigger().whileTrue(new ShootTEST(mAXShooter, 1));

    controller2.a().whileTrue(new IntakeFuel(inatk, 0.8));
    
  }

  public Command getAutonomousCommand() {
       return new SequentialCommandGroup(
    new Autofoward(drivetrain,  -.2) );
  }
}

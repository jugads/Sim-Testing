// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ElevatorSimTest extends SubsystemBase {
  /** Creates a new ElevatorSimTest. */
  ElevatorSim sim = new ElevatorSim(DCMotor.getNEO(2), 3.375, 7, 0.0382, 0., 0.6764, true, 0);
  
  public ElevatorSimTest() {
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Applied Velocity", sim.getVelocityMetersPerSecond());
    SmartDashboard.putNumber("Position", sim.getPositionMeters());
    sim.update(0.02);
    // This method will be called once per scheduler run
  }
  @Override 
  public void simulationPeriodic() {
    SmartDashboard.putNumber("Applied Velocity", sim.getVelocityMetersPerSecond());
    SmartDashboard.putNumber("Position", sim.getPositionMeters());
    sim.update(0.02);
    
  }
  public void runElevator(double speed) {
    sim.setInputVoltage(speed * 12);
  }

  public double getElevatorPosition() {
    return sim.getPositionMeters();
  }

  public Pose3d getComponentPose() {
    return new Pose3d(
      new Translation3d(0., 0., getElevatorPosition()),
      new Rotation3d(0,0,0)
    );
  }
}

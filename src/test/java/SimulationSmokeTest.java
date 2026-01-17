package com.innowise.robotfactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulationSmokeTest {

  @Test
  void simulation_shouldRun100DaysAndLogResult() throws InterruptedException {
    RobotFactorySimulation simulation = new RobotFactorySimulation(100, 5);
    RobotFactoryRunner runner = new RobotFactoryRunner(simulation);

    SimulationResult result = runner.runAndLog(42L);

    assertNotNull(result);
    assertTrue(result.getWorldRobots() >= 0);
    assertTrue(result.getWednesdayRobots() >= 0);
  }
}

package com.innowise.robotfactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RobotFactoryRunner {
  private static final Logger LOG = LoggerFactory.getLogger(RobotFactoryRunner.class);

  private final RobotFactorySimulation simulation;

  public RobotFactoryRunner(RobotFactorySimulation simulation) {
    this.simulation = simulation;
  }

  public SimulationResult runAndLog(long seed) throws InterruptedException {
    LOG.info("Starting simulation: days={}, carryLimit={}, seed={}",
        simulation.getDays(), simulation.getCarryLimit(), seed);

    SimulationResult result = simulation.run(seed);
    SimulationReporter.logResult(result);
    return result;
  }
}

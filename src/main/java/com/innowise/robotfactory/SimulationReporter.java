package com.innowise.robotfactory;

import java.util.EnumMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SimulationReporter {
  private static final Logger LOG = LoggerFactory.getLogger(SimulationReporter.class);

  private SimulationReporter() {
  }

  public static void logResult(SimulationResult result) {
    EnumMap<PartType, Integer> remaining = result.getRemainingFactoryParts();

    LOG.info("Remaining factory parts: HEAD={}, TORSO={}, HAND={}, FEET={}",
        remaining.getOrDefault(PartType.HEAD, 0),
        remaining.getOrDefault(PartType.TORSO, 0),
        remaining.getOrDefault(PartType.HAND, 0),
        remaining.getOrDefault(PartType.FEET, 0));

    LOG.info("World robots built: {}", result.getWorldRobots());
    LOG.info("Wednesday robots built: {}", result.getWednesdayRobots());
    LOG.info("Winner: {}", result.getWinner());
  }
}

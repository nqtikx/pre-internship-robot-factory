package com.innowise.robotfactory;

import java.util.EnumMap;

public final class SimulationResult {
    private final EnumMap<PartType, Integer> remainingFactoryParts;
    private final int worldRobots;
    private final int wednesdayRobots;

    public SimulationResult(EnumMap<PartType, Integer> remainingFactoryParts, int worldRobots, int wednesdayRobots) {
        this.remainingFactoryParts = remainingFactoryParts;
        this.worldRobots = worldRobots;
        this.wednesdayRobots = wednesdayRobots;
    }

    public EnumMap<PartType, Integer> getRemainingFactoryParts() {
        return new EnumMap<>(remainingFactoryParts);
    }

    public int getWorldRobots() {
        return worldRobots;
    }

    public int getWednesdayRobots() {
        return wednesdayRobots;
    }

    public String getWinner() {
        if (worldRobots > wednesdayRobots) {
            return "World";
        }
        if (wednesdayRobots > worldRobots) {
            return "Wednesday";
        }
        return "Draw";
    }
}

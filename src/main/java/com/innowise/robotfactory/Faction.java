package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.Phaser;

public final class Faction implements Runnable {
    private final String name;
    private final int days;
    private final int carryLimit;
    private final FactoryInventory inventory;
    private final Phaser phaser;
    private final PartSelectionStrategy strategy;

    private final EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
    private int robotsBuilt;

    public Faction(String name, int days, int carryLimit, FactoryInventory inventory,
        Phaser phaser, PartSelectionStrategy strategy) {
        this.name = name;
        this.days = days;
        this.carryLimit = carryLimit;
        this.inventory = inventory;
        this.phaser = phaser;
        this.strategy = strategy;

        for (PartType t : PartType.values()) {
            stash.put(t, 0);
        }
    }

    @Override
    public void run() {
        for (int day = 1; day <= days; day++) {
            phaser.arriveAndAwaitAdvance();

            for (int i = 0; i < carryLimit; i++) {
                Optional<PartType> taken = inventory.takeOne(strategy, stash);
                if (taken.isEmpty()) break;

                PartType t = taken.get();
                stash.put(t, stash.get(t) + 1);
            }

            int buildable = RobotRecipe.maxRobotsBuildable(stash);
            if (buildable > 0) {
                RobotRecipe.consumeForRobots(stash, buildable);
                robotsBuilt += buildable;
            }

            phaser.arriveAndAwaitAdvance();
        }
    }

    public String getName() {
        return name;
    }

    public int getRobotsBuilt() {
        return robotsBuilt;
    }
}

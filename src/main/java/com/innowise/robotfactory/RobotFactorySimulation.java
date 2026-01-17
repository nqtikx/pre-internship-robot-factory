package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Phaser;
import java.util.concurrent.TimeUnit;

public final class RobotFactorySimulation {

    private final int days;
    private final int carryLimit;

    public RobotFactorySimulation(int days, int carryLimit) {
        this.days = days;
        this.carryLimit = carryLimit;
    }

    public SimulationResult run(long seed) throws InterruptedException {
        FactoryInventory inventory = new FactoryInventory();
        Phaser phaser = new Phaser(3);

        PartSelectionStrategy strategy = new NeedBasedStrategy();

        Faction world = new Faction("World", days, carryLimit, inventory, phaser, strategy);
        Faction wednesday = new Faction("Wednesday", days, carryLimit, inventory, phaser, strategy);
        Factory factory = new Factory(days, inventory, phaser, seed);

        ExecutorService pool = Executors.newFixedThreadPool(3);
        try {
            pool.submit(factory);
            pool.submit(world);
            pool.submit(wednesday);
        } finally {
            pool.shutdown();
            pool.awaitTermination(2, TimeUnit.MINUTES);
        }

        EnumMap<PartType, Integer> remaining = inventory.snapshot();
        return new SimulationResult(remaining, world.getRobotsBuilt(), wednesday.getRobotsBuilt());
    }

    public int getDays() {
        return days;
    }

    public int getCarryLimit() {
        return carryLimit;
    }

}

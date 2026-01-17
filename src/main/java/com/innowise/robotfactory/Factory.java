package com.innowise.robotfactory;

import java.util.Random;
import java.util.concurrent.Phaser;

public final class Factory implements Runnable {
    private final int days;
    private final FactoryInventory inventory;
    private final Phaser phaser;
    private final Random rnd;

    public Factory(int days, FactoryInventory inventory, Phaser phaser, long seed) {
        this.days = days;
        this.inventory = inventory;
        this.phaser = phaser;
        this.rnd = new Random(seed);
    }

    @Override
    public void run() {
        for (int day = 1; day <= days; day++) {
            int partsToday = 1 + rnd.nextInt(10);
            for (int i = 0; i < partsToday; i++) {
                PartType type = PartType.values()[rnd.nextInt(PartType.values().length)];
                inventory.add(type);
            }
            phaser.arriveAndAwaitAdvance();
            phaser.arriveAndAwaitAdvance();
        }
    }
}

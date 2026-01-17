package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

public final class FactoryInventory {
    private final ReentrantLock lock = new ReentrantLock();
    private final EnumMap<PartType, Integer> counts = new EnumMap<>(PartType.class);

    public FactoryInventory() {
        for (PartType t : PartType.values()) {
            counts.put(t, 0);
        }
    }

    public void add(PartType type) {
        lock.lock();
        try {
            counts.put(type, counts.get(type) + 1);
        } finally {
            lock.unlock();
        }
    }

    public Optional<PartType> takeOne(PartSelectionStrategy strategy, EnumMap<PartType, Integer> stash) {
        lock.lock();
        try {
            Optional<PartType> chosen = strategy.chooseNext(counts, stash);
            if (chosen.isEmpty()) return Optional.empty();

            PartType type = chosen.get();
            int have = counts.getOrDefault(type, 0);
            if (have <= 0) {
                return Optional.empty();
            }
            counts.put(type, have - 1);
            return Optional.of(type);
        } finally {
            lock.unlock();
        }
    }

    public EnumMap<PartType, Integer> snapshot() {
        lock.lock();
        try {
            return new EnumMap<>(counts);
        } finally {
            lock.unlock();
        }
    }
}

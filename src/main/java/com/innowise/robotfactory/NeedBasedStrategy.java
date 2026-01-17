package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.Optional;

public final class NeedBasedStrategy implements PartSelectionStrategy {

    @Override
    public Optional<PartType> chooseNext(EnumMap<PartType, Integer> factoryCounts,
                                         EnumMap<PartType, Integer> stash) {
        PartType best = null;
        double bestScore = Double.MIN_VALUE;

        for (PartType type : PartType.values()) {
            int available = factoryCounts.getOrDefault(type, 0);
            if (available <= 0) {
                continue;
            }
            int need = RobotRecipe.REQUIRED.getOrDefault(type, 0);
            int have = stash.getOrDefault(type, 0);

            double score = score(need, have);
            if (score > bestScore) {
                bestScore = score;
                best = type;
            }
        }

        return Optional.ofNullable(best);
    }

    private double score(int need, int have) {
        if (need <= 0) {
            return -1000.0;
        }
        int missing = Math.max(0, need - have);
        return missing * 10.0 - have * 0.1;
    }
}

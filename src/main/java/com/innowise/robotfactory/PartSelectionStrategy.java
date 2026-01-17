package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.Optional;

public interface PartSelectionStrategy {
    Optional<PartType> chooseNext(EnumMap<PartType, Integer> factoryCounts,
                                  EnumMap<PartType, Integer> stash);
}

package com.innowise.robotfactory;

import java.util.EnumMap;
import java.util.Map;

public final class RobotRecipe {
    public static final EnumMap<PartType, Integer> REQUIRED = new EnumMap<>(PartType.class);

    static {
        REQUIRED.put(PartType.HEAD, 1);
        REQUIRED.put(PartType.TORSO, 1);
        REQUIRED.put(PartType.HAND, 2);
        REQUIRED.put(PartType.FEET, 2);
    }

    private RobotRecipe() {}

    public static int maxRobotsBuildable(Map<PartType, Integer> stash) {
        int max = Integer.MAX_VALUE;
        for (Map.Entry<PartType, Integer> req : REQUIRED.entrySet()) {
            int have = stash.getOrDefault(req.getKey(), 0);
            max = Math.min(max, have / req.getValue());
        }
        return max == Integer.MAX_VALUE ? 0 : max;
    }

    public static void consumeForRobots(EnumMap<PartType, Integer> stash, int robots) {
        if (robots <= 0) {
            return;
        }
        for (Map.Entry<PartType, Integer> req : REQUIRED.entrySet()) {
            PartType type = req.getKey();
            int need = req.getValue() * robots;
            stash.put(type, stash.getOrDefault(type, 0) - need);
        }
    }
}

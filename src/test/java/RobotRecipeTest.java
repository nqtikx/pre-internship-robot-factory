import com.innowise.robotfactory.PartType;
import com.innowise.robotfactory.RobotRecipe;

import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import static org.junit.jupiter.api.Assertions.assertEquals;


class RobotRecipeTest {

    @Test
    void maxRobotsBuildable_shouldReturnZeroWhenMissingAnyRequiredPart() {
        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        stash.put(PartType.HEAD, 1);
        stash.put(PartType.TORSO, 1);
        stash.put(PartType.HAND, 2);

        assertEquals(0, RobotRecipe.maxRobotsBuildable(stash));
    }

    @Test
    void maxRobotsBuildable_shouldReturnMinRatioAcrossParts() {
        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        stash.put(PartType.HEAD, 3);
        stash.put(PartType.TORSO, 2);
        stash.put(PartType.HAND, 10);
        stash.put(PartType.FEET, 5);

        assertEquals(2, RobotRecipe.maxRobotsBuildable(stash));
    }

    @Test
    void consumeForRobots_shouldDecreasePartsCorrectly() {
        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        stash.put(PartType.HEAD, 2);
        stash.put(PartType.TORSO, 2);
        stash.put(PartType.HAND, 4);
        stash.put(PartType.FEET, 4);

        RobotRecipe.consumeForRobots(stash, 2);

        assertEquals(0, stash.get(PartType.HEAD));
        assertEquals(0, stash.get(PartType.TORSO));
        assertEquals(0, stash.get(PartType.HAND));
        assertEquals(0, stash.get(PartType.FEET));
    }
}

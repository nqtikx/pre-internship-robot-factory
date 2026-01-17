import com.innowise.robotfactory.Faction;
import com.innowise.robotfactory.FactoryInventory;
import com.innowise.robotfactory.PartSelectionStrategy;
import com.innowise.robotfactory.PartType;
import com.innowise.robotfactory.RobotRecipe;

import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.Phaser;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AdditionalVerificationTest {

    @Test
    void inventoryTakeOne_shouldReturnEmptyWhenInventoryIsEmpty() {
        FactoryInventory inventory = new FactoryInventory();

        PartSelectionStrategy any = new PartSelectionStrategy() {
            @Override
            public Optional<PartType> chooseNext(EnumMap<PartType, Integer> factoryCounts,
                                                 EnumMap<PartType, Integer> stash) {
                for (PartType t : PartType.values()) {
                    if (factoryCounts.getOrDefault(t, 0) > 0) {
                        return Optional.of(t);
                    }
                }
                return Optional.empty();
            }
        };

        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        for (PartType t : PartType.values()) stash.put(t, 0);

        assertTrue(inventory.takeOne(any, stash).isEmpty());
    }

    @Test
    void faction_shouldNotFailAndShouldBuildZeroRobotsWhenFactoryHasNoParts() {
        FactoryInventory inventory = new FactoryInventory();
        Phaser phaser = new Phaser(1);

        PartSelectionStrategy any = new PartSelectionStrategy() {
            @Override
            public Optional<PartType> chooseNext(EnumMap<PartType, Integer> factoryCounts,
                                                 EnumMap<PartType, Integer> stash) {
                return Optional.empty();
            }
        };

        Faction faction = new Faction("World", 1, 5, inventory, phaser, any);

        assertDoesNotThrow(() -> faction.run());
        assertEquals(0, faction.getRobotsBuilt());
    }

    @Test
    void robotRecipe_shouldReturnOneRobotWhenExactlyEnoughParts() {
        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        stash.put(PartType.HEAD, 1);
        stash.put(PartType.TORSO, 1);
        stash.put(PartType.HAND, 2);
        stash.put(PartType.FEET, 2);

        assertEquals(1, RobotRecipe.maxRobotsBuildable(stash));

        RobotRecipe.consumeForRobots(stash, 1);

        assertEquals(0, stash.get(PartType.HEAD));
        assertEquals(0, stash.get(PartType.TORSO));
        assertEquals(0, stash.get(PartType.HAND));
        assertEquals(0, stash.get(PartType.FEET));
    }
}

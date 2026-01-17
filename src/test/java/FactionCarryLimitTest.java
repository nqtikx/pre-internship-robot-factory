import com.innowise.robotfactory.Faction;
import com.innowise.robotfactory.FactoryInventory;
import com.innowise.robotfactory.PartSelectionStrategy;
import com.innowise.robotfactory.PartType;

import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.Phaser;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FactionCarryLimitTest {

    @Test
    void faction_shouldNotTakeMoreThanFivePartsPerNight() {
        FactoryInventory inventory = new FactoryInventory();
        for (int i = 0; i < 20; i++) {
            inventory.add(PartType.HAND);
        }

        PartSelectionStrategy handOnly = new FixedTypeStrategy(PartType.HAND);

        Phaser phaser = new Phaser(1);
        Faction faction = new Faction("World", 1, 5, inventory, phaser, handOnly);

        faction.run();

        EnumMap<PartType, Integer> snap = inventory.snapshot();
        assertEquals(15, snap.getOrDefault(PartType.HAND, 0));
    }

    private static final class FixedTypeStrategy implements PartSelectionStrategy {
        private final PartType type;

        private FixedTypeStrategy(PartType type) {
            this.type = type;
        }

        @Override
        public Optional<PartType> chooseNext(EnumMap<PartType, Integer> factoryCounts,
                                             EnumMap<PartType, Integer> stash) {
            int available = factoryCounts.getOrDefault(type, 0);
            return available > 0 ? Optional.of(type) : Optional.empty();
        }
    }
}

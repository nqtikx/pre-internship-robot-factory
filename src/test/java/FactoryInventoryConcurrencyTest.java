import com.innowise.robotfactory.FactoryInventory;
import com.innowise.robotfactory.PartSelectionStrategy;
import com.innowise.robotfactory.PartType;

import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class FactoryInventoryConcurrencyTest {

    @Test
    void takeOne_shouldAllowOnlyOneThreadToTakeLastPart() throws Exception {
        FactoryInventory inventory = new FactoryInventory();
        inventory.add(PartType.HEAD);

        PartSelectionStrategy headOnly = new FixedTypeStrategy(PartType.HEAD);

        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);

        var pool = Executors.newFixedThreadPool(2);
        try {
            var tasks = List.of(
                    pool.submit(() -> tryTake(inventory, headOnly, ready, start)),
                    pool.submit(() -> tryTake(inventory, headOnly, ready, start))
            );

            ready.await();
            start.countDown();

            boolean r1 = tasks.get(0).get();
            boolean r2 = tasks.get(1).get();

            int success = (r1 ? 1 : 0) + (r2 ? 1 : 0);
            assertEquals(1, success);

            EnumMap<PartType, Integer> snap = inventory.snapshot();
            assertEquals(0, snap.getOrDefault(PartType.HEAD, 0));
            assertTrue(snap.getOrDefault(PartType.HEAD, 0) >= 0);
        } finally {
            pool.shutdownNow();
        }
    }

    private boolean tryTake(FactoryInventory inventory,
                            PartSelectionStrategy strategy,
                            CountDownLatch ready,
                            CountDownLatch start) throws InterruptedException {
        EnumMap<PartType, Integer> stash = new EnumMap<>(PartType.class);
        for (PartType t : PartType.values()) {
            stash.put(t, 0);
        }

        ready.countDown();
        start.await();

        Optional<PartType> taken = inventory.takeOne(strategy, stash);
        return taken.isPresent();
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

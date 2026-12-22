package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class PurchaseOperationTest {
    private final OperationHandler handler = new PurchaseOperation();

    @AfterEach
    void tearDown() {
        Storage.clear();
    }

    @Test
    void handle_validPurchase_ok() {
        Storage.setQuantity("banana", 100);
        handler.handle(new FruitTransactional(Operation.PURCHASE, "banana", 20));
        assertEquals(80, Storage.getQuantity("banana"));
    }

    @Test
    void handle_allFruitsPurchased_ok() {
        Storage.setQuantity("banana", 100);
        handler.handle(new FruitTransactional(Operation.PURCHASE, "banana", 100));
        assertEquals(0, Storage.getQuantity("banana"));
    }

    @Test
    void handle_zeroQuantity_ok() {
        Storage.setQuantity("banana", 100);
        handler.handle(new FruitTransactional(Operation.PURCHASE, "banana", 0));
        assertEquals(100, Storage.getQuantity("banana"));
    }

    @Test
    void handle_insufficientQuantity_notOk() {
        Storage.setQuantity("banana", 100);
        assertThrows(RuntimeException.class,
                () -> handler.handle(new FruitTransactional(Operation.PURCHASE, "banana", 120)));
        assertEquals(100, Storage.getQuantity("banana"));
    }

    @Test
    void handle_missingFruit_notOk() {
        assertThrows(RuntimeException.class,
                () -> handler.handle(new FruitTransactional(Operation.PURCHASE, "banana", 20)));
        assertEquals(0, Storage.getQuantity("banana"));
    }

    @Test
    void handle_nullTransaction_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> handler.handle(null));
        assertEquals("Transaction can't be null.", e.getMessage());
    }
}

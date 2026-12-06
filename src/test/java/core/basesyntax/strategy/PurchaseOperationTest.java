package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PurchaseOperationTest {
    private Storage storage;
    private PurchaseOperation purchaseOperation;
    
    @BeforeEach
    void setUp() {
        storage = new Storage();
        purchaseOperation = new PurchaseOperation(storage);
    }

    @Test
    void apply_validTransaction_decreasesQuantity() {
        storage.getFruits().put("banana", 50);
        FruitTransaction fruitTransaction =
                new FruitTransaction(FruitTransaction.Operation.PURCHASE,
                "banana", 25);
        purchaseOperation.apply(fruitTransaction);
        int expected = 25;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_newFruit_notOk() {
        FruitTransaction fruitTransaction =
                new FruitTransaction(FruitTransaction.Operation.PURCHASE,
                "banana", 25);
        assertThrows(RuntimeException.class, () -> purchaseOperation.apply(fruitTransaction));
    }

    @Test
    void apply_insufficientQuantity_notOk() {
        storage.getFruits().put("banana", 25);
        FruitTransaction fruitTransaction =
                new FruitTransaction(FruitTransaction.Operation.PURCHASE,
                "banana", 35);
        assertThrows(RuntimeException.class, () -> purchaseOperation.apply(fruitTransaction));
        int expected = 25;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_nullTransaction_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> purchaseOperation.apply(null));
    }
}

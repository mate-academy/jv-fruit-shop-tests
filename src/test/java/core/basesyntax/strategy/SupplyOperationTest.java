package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SupplyOperationTest {
    private Storage storage;
    private SupplyOperation supplyOperation;

    @BeforeEach
    void setUp() {
        storage = new Storage();
        supplyOperation = new SupplyOperation(storage);
    }

    @Test
    void apply_validTransaction_increasesQuantity() {
        storage.getFruits().put("banana", 25);
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.SUPPLY,
                "banana", 50);
        supplyOperation.apply(fruitTransaction);
        int expected = 75;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_newFruit_addsQuantity() {
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.SUPPLY,
                "banana", 50);
        supplyOperation.apply(fruitTransaction);
        int expected = 50;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_nullTransaction_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> supplyOperation.apply(null));
    }
}

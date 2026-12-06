package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BalanceOperationTest {
    private Storage storage;
    private BalanceOperation balanceOperation;

    @BeforeEach
    void setUp() {
        storage = new Storage();
        balanceOperation = new BalanceOperation(storage);
    }

    @Test
    void apply_validTransaction_updatesBalance() {
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.BALANCE,
                "banana", 50);
        balanceOperation.apply(fruitTransaction);
        int expected = 50;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_existingFruit_replacesBalance() {
        storage.getFruits().put("banana", 100);
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.BALANCE,
                "banana", 50);
        balanceOperation.apply(fruitTransaction);
        int expected = 50;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_nullTransaction_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> balanceOperation.apply(null));
    }
}

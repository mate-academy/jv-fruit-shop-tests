package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReturnOperationTest {
    private Storage storage;
    private ReturnOperation returnOperation;

    @BeforeEach
    void setUp() {
        storage = new Storage();
        returnOperation = new ReturnOperation(storage);
    }

    @Test
    void apply_validTransaction_increasesQuantity() {
        storage.getFruits().put("banana", 50);
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.RETURN,
                "banana", 25);
        returnOperation.apply(fruitTransaction);
        int expected = 75;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void apply_noFruit_increasesQuantity() {
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.RETURN,
                "banana", 25);
        returnOperation.apply(fruitTransaction);
        int expected = 25;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }
    
    @Test
    void apply_nullTransaction_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> returnOperation.apply(null));
    }
}

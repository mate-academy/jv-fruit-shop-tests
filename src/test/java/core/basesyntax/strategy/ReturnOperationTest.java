package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ReturnOperationTest {
    private final OperationHandler handler = new ReturnOperation();

    @AfterEach
    void tearDown() {
        Storage.clear();
    }

    @Test
    void handle_existingFruit_ok() {
        Storage.setQuantity("banana", 100);
        handler.handle(new FruitTransactional(Operation.RETURN, "banana", 20));
        assertEquals(120, Storage.getQuantity("banana"));
    }

    @Test
    void handle_newFruit_ok() {
        handler.handle(new FruitTransactional(Operation.RETURN, "banana", 20));
        assertEquals(20, Storage.getQuantity("banana"));
    }

    @Test
    void handle_zeroQuantity_ok() {
        Storage.setQuantity("banana", 100);
        handler.handle(new FruitTransactional(Operation.RETURN, "banana", 0));
        assertEquals(100, Storage.getQuantity("banana"));
    }

    @Test
    void handle_nullTransaction_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> handler.handle(null));
        assertEquals("Transaction can't be null.", e.getMessage());
    }
}

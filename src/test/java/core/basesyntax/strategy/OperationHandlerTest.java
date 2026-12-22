package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import org.junit.jupiter.api.Test;

class OperationHandlerTest {
    private static final OperationHandler OPERATION_HANDLER = transactional -> {
    };

    @Test
    void validate_validTransaction_ok() {
        assertDoesNotThrow(() -> OPERATION_HANDLER.validate(
                new FruitTransactional(Operation.PURCHASE, "banana", 20)));
    }

    @Test
    void validate_zeroQuantity_ok() {
        assertDoesNotThrow(() -> OPERATION_HANDLER.validate(
                new FruitTransactional(Operation.PURCHASE, "banana", 0)));
    }

    @Test
    void validate_argumentNull_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> OPERATION_HANDLER.validate(null));
        assertEquals("Transaction can't be null.", e.getMessage());
    }

    @Test
    void validate_quantityNegative_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> OPERATION_HANDLER.validate(
                new FruitTransactional(Operation.PURCHASE, "banana", -1)));
        assertEquals("balance can't be negative: " + -1, e.getMessage());
    }

    @Test
    void validate_fruitNull_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> OPERATION_HANDLER.validate(
                new FruitTransactional(Operation.PURCHASE, null, 20)));
        assertEquals("Invalid fruit name.", e.getMessage());
    }

    @Test
    void validate_fruitEmpty_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> OPERATION_HANDLER.validate(
                new FruitTransactional(Operation.PURCHASE, "", 20)));
        assertEquals("Invalid fruit name.", e.getMessage());
    }
}

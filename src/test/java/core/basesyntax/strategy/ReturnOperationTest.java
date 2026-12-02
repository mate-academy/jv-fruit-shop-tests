
package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.Test;

class ReturnOperationTest {

    private final ReturnOperation returnOperation = new ReturnOperation();

    @Test
    void handle_validTransaction_shouldIncreaseFruitQuantity() {
        Storage.put("testReturnApple", 50);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.RETURN,
                "testReturnApple",
                20
        );

        returnOperation.handle(transaction);

        assertEquals(70, Storage.get("testReturnApple"));
    }

    @Test
    void handle_newFruit_shouldAddFruitToStorage() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.RETURN,
                "testReturnBanana",
                30
        );

        returnOperation.handle(transaction);

        assertEquals(30, Storage.get("testReturnBanana"));
    }

    @Test
    void handle_zeroQuantity_shouldKeepCurrentQuantity() {
        Storage.put("testReturnOrange", 15);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.RETURN,
                "testReturnOrange",
                0
        );

        returnOperation.handle(transaction);

        assertEquals(15, Storage.get("testReturnOrange"));
    }

    @Test
    void handle_nullTransaction_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> returnOperation.handle(null)
        );
    }

    @Test
    void handle_nullFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.RETURN,
                "testReturnPear",
                10
        ) {
            @Override
            public String getFruit() {
                return null;
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> returnOperation.handle(transaction)
        );
    }

    @Test
    void handle_blankFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.RETURN,
                "testReturnGrape",
                10
        ) {
            @Override
            public String getFruit() {
                return " ";
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> returnOperation.handle(transaction)
        );
    }
}

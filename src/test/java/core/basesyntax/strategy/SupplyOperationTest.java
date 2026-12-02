
package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.Test;

class SupplyOperationTest {

    private final SupplyOperation supplyOperation = new SupplyOperation();

    @Test
    void handle_validTransaction_shouldIncreaseFruitQuantity() {
        Storage.put("testSupplyApple", 50);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.SUPPLY,
                "testSupplyApple",
                30
        );

        supplyOperation.handle(transaction);

        assertEquals(80, Storage.get("testSupplyApple"));
    }

    @Test
    void handle_newFruit_shouldAddFruitToStorage() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.SUPPLY,
                "testSupplyBanana",
                40
        );

        supplyOperation.handle(transaction);

        assertEquals(40, Storage.get("testSupplyBanana"));
    }

    @Test
    void handle_zeroQuantity_shouldKeepCurrentQuantity() {
        Storage.put("testSupplyOrange", 25);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.SUPPLY,
                "testSupplyOrange",
                0
        );

        supplyOperation.handle(transaction);

        assertEquals(25, Storage.get("testSupplyOrange"));
    }

    @Test
    void handle_nullTransaction_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> supplyOperation.handle(null)
        );
    }

    @Test
    void handle_nullFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.SUPPLY,
                "testSupplyPear",
                10
        ) {
            @Override
            public String getFruit() {
                return null;
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> supplyOperation.handle(transaction)
        );
    }

    @Test
    void handle_blankFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.SUPPLY,
                "testSupplyGrape",
                10
        ) {
            @Override
            public String getFruit() {
                return " ";
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> supplyOperation.handle(transaction)
        );
    }
}

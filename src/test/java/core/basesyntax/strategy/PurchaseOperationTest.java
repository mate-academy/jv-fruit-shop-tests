
package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.Test;

class PurchaseOperationTest {

    private final PurchaseOperation purchaseOperation =
            new PurchaseOperation();

    @Test
    void handle_validTransaction_shouldDecreaseFruitQuantity() {
        Storage.put("testPurchaseApple", 100);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseApple",
                30
        );

        purchaseOperation.handle(transaction);

        assertEquals(70, Storage.get("testPurchaseApple"));
    }

    @Test
    void handle_purchaseAllFruits_shouldSetZeroBalance() {
        Storage.put("testPurchaseBanana", 50);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseBanana",
                50
        );

        purchaseOperation.handle(transaction);

        assertEquals(0, Storage.get("testPurchaseBanana"));
    }

    @Test
    void handle_insufficientQuantity_shouldThrowException() {
        Storage.put("testPurchaseOrange", 10);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseOrange",
                20
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> purchaseOperation.handle(transaction)
        );

        assertEquals(10, Storage.get("testPurchaseOrange"));
    }

    @Test
    void handle_unknownFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseUnknown",
                5
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> purchaseOperation.handle(transaction)
        );
    }

    @Test
    void handle_zeroQuantity_shouldKeepCurrentQuantity() {
        Storage.put("testPurchasePear", 25);

        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchasePear",
                0
        );

        purchaseOperation.handle(transaction);

        assertEquals(25, Storage.get("testPurchasePear"));
    }

    @Test
    void handle_nullTransaction_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> purchaseOperation.handle(null)
        );
    }

    @Test
    void handle_nullFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseGrape",
                10
        ) {
            @Override
            public String getFruit() {
                return null;
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> purchaseOperation.handle(transaction)
        );
    }

    @Test
    void handle_blankFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.PURCHASE,
                "testPurchaseMango",
                10
        ) {
            @Override
            public String getFruit() {
                return " ";
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> purchaseOperation.handle(transaction)
        );
    }
}

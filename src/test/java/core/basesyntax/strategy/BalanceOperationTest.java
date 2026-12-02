
package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import org.junit.jupiter.api.Test;

class BalanceOperationTest {

    private final BalanceOperation balanceOperation = new BalanceOperation();

    @Test
    void handle_validTransaction_shouldSetFruitBalance() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.BALANCE,
                "testBalanceApple",
                100
        );

        balanceOperation.handle(transaction);

        assertEquals(100, Storage.get("testBalanceApple"));
    }

    @Test
    void handle_zeroQuantity_shouldSetZeroBalance() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.BALANCE,
                "testBalanceBanana",
                0
        );

        balanceOperation.handle(transaction);

        assertEquals(0, Storage.get("testBalanceBanana"));
    }

    @Test
    void handle_nullTransaction_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> balanceOperation.handle(null)
        );
    }

    @Test
    void handle_nullFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.BALANCE,
                "testBalanceOrange",
                10
        ) {
            @Override
            public String getFruit() {
                return null;
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> balanceOperation.handle(transaction)
        );
    }

    @Test
    void handle_blankFruit_shouldThrowException() {
        FruitTransaction transaction = new FruitTransaction(
                FruitTransaction.Operation.BALANCE,
                "testBalancePear",
                10
        ) {
            @Override
            public String getFruit() {
                return " ";
            }
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> balanceOperation.handle(transaction)
        );
    }
}

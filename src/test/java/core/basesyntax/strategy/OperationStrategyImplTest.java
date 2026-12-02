
package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransaction;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class OperationStrategyImplTest {

    @Test
    void getHandler_registeredOperation_shouldReturnCorrectHandler() {
        OperationHandler balanceHandler = new BalanceOperation();
        OperationHandler supplyHandler = new SupplyOperation();

        Map<FruitTransaction.Operation, OperationHandler> handlers =
                new HashMap<>();
        handlers.put(FruitTransaction.Operation.BALANCE, balanceHandler);
        handlers.put(FruitTransaction.Operation.SUPPLY, supplyHandler);

        OperationStrategyImpl strategy = new OperationStrategyImpl(handlers);

        assertSame(
                balanceHandler,
                strategy.getHandler(FruitTransaction.Operation.BALANCE)
        );
        assertSame(
                supplyHandler,
                strategy.getHandler(FruitTransaction.Operation.SUPPLY)
        );
    }

    @Test
    void constructor_emptyMap_shouldCreateStrategy() {
        OperationStrategyImpl strategy = new OperationStrategyImpl(
                new HashMap<>()
        );

        assertNotNull(strategy);
    }

    @Test
    void constructor_nullMap_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new OperationStrategyImpl(null)
        );
    }

    @Test
    void getHandler_nullOperation_shouldThrowException() {
        OperationStrategyImpl strategy = new OperationStrategyImpl(
                new HashMap<>()
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.getHandler(null)
        );
    }

    @Test
    void getHandler_unregisteredOperation_shouldThrowException() {
        Map<FruitTransaction.Operation, OperationHandler> handlers =
                new HashMap<>();
        handlers.put(
                FruitTransaction.Operation.BALANCE,
                new BalanceOperation()
        );

        OperationStrategyImpl strategy = new OperationStrategyImpl(handlers);

        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.getHandler(FruitTransaction.Operation.RETURN)
        );
    }

    @Test
    void constructor_shouldCopyHandlersMap() {
        Map<FruitTransaction.Operation, OperationHandler> handlers =
                new HashMap<>();
        OperationHandler balanceHandler = new BalanceOperation();
        handlers.put(FruitTransaction.Operation.BALANCE, balanceHandler);

        OperationStrategyImpl strategy = new OperationStrategyImpl(handlers);

        handlers.put(
                FruitTransaction.Operation.SUPPLY,
                new SupplyOperation()
        );

        assertSame(
                balanceHandler,
                strategy.getHandler(FruitTransaction.Operation.BALANCE)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.getHandler(FruitTransaction.Operation.SUPPLY)
        );
    }
}

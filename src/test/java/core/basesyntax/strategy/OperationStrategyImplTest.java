package core.basesyntax.strategy;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OperationStrategyImplTest {
    private Map<FruitTransaction.Operation, OperationHandler> handlerMap;
    private OperationStrategyImpl strategy;
    private Storage storage;

    @BeforeEach
    void setUp() {
        handlerMap = new HashMap<>();
        strategy = new OperationStrategyImpl(handlerMap);
        storage = new Storage();
    }

    @Test
    void get_nullOperation_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> strategy.get(null));
    }

    @Test
    void get_existingOperation_returnsHandler() {
        BalanceOperation balanceOperation = new BalanceOperation(storage);
        handlerMap.put(FruitTransaction.Operation.BALANCE, balanceOperation);
        OperationHandler actual = strategy.get(FruitTransaction.Operation.BALANCE);
        assertSame(balanceOperation, actual);
    }

    @Test
    void get_missingOperation_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> strategy.get(FruitTransaction.Operation.PURCHASE));
    }
}

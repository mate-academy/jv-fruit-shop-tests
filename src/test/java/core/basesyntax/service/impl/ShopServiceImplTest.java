package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransaction;
import core.basesyntax.strategy.BalanceOperation;
import core.basesyntax.strategy.OperationHandler;
import core.basesyntax.strategy.OperationStrategy;
import core.basesyntax.strategy.OperationStrategyImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShopServiceImplTest {
    private OperationStrategy operationStrategy;
    private Map<FruitTransaction.Operation, OperationHandler> operationHandlers;
    private ShopServiceImpl shopService;
    private List<FruitTransaction> transactions;
    private Storage storage;
    private BalanceOperation balanceOperation;

    @BeforeEach
    void setUp() {
        operationHandlers = new HashMap<>();
        operationStrategy = new OperationStrategyImpl(operationHandlers);
        shopService = new ShopServiceImpl(operationStrategy);
        transactions = new ArrayList<>();
        storage = new Storage();
        balanceOperation = new BalanceOperation(storage);
    }

    @Test
    void process_nullTransactions_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> shopService.process(null));
    }

    @Test
    void process_nullTransaction_notOk() {
        transactions.add(null);
        assertThrows(IllegalArgumentException.class,
                () -> shopService.process(transactions));
    }

    @Test
    void process_validTransaction_callsHandler() {
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.BALANCE,
                "banana", 25);
        transactions.add(fruitTransaction);
        operationHandlers.put(FruitTransaction.Operation.BALANCE, balanceOperation);
        shopService.process(transactions);
        int expected = 25;
        int actual = storage.getFruits().get("banana");
        assertEquals(expected, actual);
    }

    @Test
    void process_emptyTransactions_doesNothing() {
        assertDoesNotThrow(() -> shopService.process(transactions));
    }

    @Test
    void process_missingHandler_notOk() {
        FruitTransaction fruitTransaction = new FruitTransaction(FruitTransaction.Operation.BALANCE,
                "banana", 25);
        transactions.add(fruitTransaction);
        assertThrows(IllegalArgumentException.class,
                () -> shopService.process(transactions));
    }
}

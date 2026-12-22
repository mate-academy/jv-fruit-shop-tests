package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.ShopService;
import core.basesyntax.strategy.OperationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShopServiceImplTest {
    private static final Map<Operation, OperationHandler> OPERATION_HANDLER_MAP = new HashMap<>();
    private static final List<FruitTransactional> ACTUAL = new ArrayList<>();
    private static ShopService shopService;
    private final List<FruitTransactional> transactional = new ArrayList<>();

    @BeforeAll
    static void beforeAll() {
        OPERATION_HANDLER_MAP.put(Operation.BALANCE, ACTUAL::add);
        shopService = new ShopServiceImpl(OPERATION_HANDLER_MAP);
    }

    @BeforeEach
    void setUp() {
        transactional.clear();
        ACTUAL.clear();

        transactional.add(new FruitTransactional(Operation.BALANCE, "banana", 13));
    }

    @Test
    void shopServiceImpl_validMap_ok() {
        assertDoesNotThrow(() -> new ShopServiceImpl(OPERATION_HANDLER_MAP));
    }

    @Test
    void process_argumentEmpty_ok() {
        assertDoesNotThrow(() -> shopService.process(new ArrayList<>()));
    }

    @Test
    void process_validArgument_ok() {
        assertDoesNotThrow(() -> shopService.process(transactional));
        assertEquals(transactional, ACTUAL);
    }

    @Test
    void shopServiceImpl_argumentNull_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> new ShopServiceImpl(null));
        assertEquals("Handlers map can't be null", e.getMessage());
    }

    @Test
    void process_argumentNull_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> shopService.process(null));
        assertEquals("Transaction list can't be null", e.getMessage());
    }

    @Test
    void process_valueListNull_notOk() {
        transactional.add(null);
        Exception e = assertThrows(RuntimeException.class,
                () -> shopService.process(transactional));
        assertEquals("Transaction can't be null", e.getMessage());
    }

    @Test
    void process_quantityNegative_notOk() {
        transactional.add(new FruitTransactional(Operation.BALANCE, "banana", -1));
        Exception e = assertThrows(RuntimeException.class,
                () -> shopService.process(transactional));
        assertEquals("Quantity can't be negative", e.getMessage());
    }

    @Test
    void process_operationNull_notOk() {
        transactional.add(new FruitTransactional(null, "banana", 12));
        Exception e = assertThrows(RuntimeException.class,
                () -> shopService.process(transactional));
        assertEquals("Operation can't be null", e.getMessage());
    }

    @Test
    void process_operationNoValid_notOk() {
        transactional.add(new FruitTransactional(Operation.PURCHASE, "banana", 12));
        Exception e = assertThrows(RuntimeException.class,
                () -> shopService.process(transactional));
        assertEquals("Handler not found for operation: PURCHASE", e.getMessage());
    }
}

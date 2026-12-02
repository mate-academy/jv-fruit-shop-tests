
package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransaction;
import core.basesyntax.strategy.OperationHandler;
import core.basesyntax.strategy.OperationStrategy;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShopServiceImplTest {

    private ShopServiceImpl shopService;
    private AtomicInteger handledTransactions;

    @BeforeEach
    void setUp() {
        handledTransactions = new AtomicInteger(0);

        OperationHandler handler = transaction ->
                handledTransactions.incrementAndGet();

        OperationStrategy strategy = operation -> handler;

        shopService = new ShopServiceImpl(strategy);
    }

    @Test
    void process_validTransactions_shouldProcessAllTransactions() {
        // Given
        List<FruitTransaction> transactions = List.of(
                new FruitTransaction(
                        FruitTransaction.Operation.BALANCE,
                        "banana", 100),
                new FruitTransaction(
                        FruitTransaction.Operation.SUPPLY,
                        "apple", 50),
                new FruitTransaction(
                        FruitTransaction.Operation.PURCHASE,
                        "banana", 20)
        );

        // When
        shopService.process(transactions);

        // Then
        assertEquals(3, handledTransactions.get());
    }

    @Test
    void process_emptyList_shouldNotCallHandler() {
        // Given
        List<FruitTransaction> transactions = List.of();

        // When
        shopService.process(transactions);

        // Then
        assertEquals(0, handledTransactions.get());
    }

    @Test
    void process_nullTransactions_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> shopService.process(null)
        );
    }

    @Test
    void process_nullTransaction_shouldThrowException() {
        // Given
        List<FruitTransaction> transactions =
                Arrays.asList((FruitTransaction) null);

        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> shopService.process(transactions)
        );
    }

    @Test
    void constructor_nullStrategy_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> new ShopServiceImpl(null)
        );
    }
}

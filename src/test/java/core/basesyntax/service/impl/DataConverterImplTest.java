package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransaction;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DataConverterImplTest {
    private List<String> input;
    private DataConverterImpl dataConverter;

    @BeforeEach
    void setUp() {
        input = new ArrayList<>();
        dataConverter = new DataConverterImpl();
    }

    @Test
    void convertToTransaction_validInput_returnsTransactions() {
        input.add("type,fruit,quantity");
        input.add("b,banana,50");
        List<FruitTransaction> actual = dataConverter.convertToTransaction(input);
        assertEquals(1, actual.size());
        FruitTransaction transaction = actual.get(0);
        assertEquals(50, transaction.getQuantity());
        assertEquals("banana", transaction.getFruit());
        assertEquals(FruitTransaction.Operation.BALANCE, transaction.getOperation());
    }

    @Test
    void convertToTransaction_nullInput_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(null));
    }

    @Test
    void convertToTransaction_nullLine_notOk() {
        input.add("type,fruit,quantity");
        input.add(null);
        assertThrows(IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_invalidCsvLine_notOk() {
        input.add("type,fruit,quantity");
        input.add("b,banana");
        assertThrows(IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_negativeQuantity_notOk() {
        input.add("type,fruit,quantity");
        input.add("b,banana,-25");
        assertThrows(IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_blankFruitName_notOk() {
        input.add("type,fruit,quantity");
        input.add("b,,25");
        assertThrows(IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_unknownOperation_notOk() {
        input.add("type,fruit,quantity");
        input.add("x,banana,25");
        assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_quantityNotANumber_notOk() {
        input.add("type,fruit,quantity");
        input.add("b,banana,abc");
        assertThrows(NumberFormatException.class,
                () -> dataConverter.convertToTransaction(input));
    }

    @Test
    void convertToTransaction_multipleValidLines_returnsTransactions() {
        input.add("type,fruit,quantity");
        input.add("b,banana,25");
        input.add("p,banana,10");
        List<FruitTransaction> actual = dataConverter.convertToTransaction(input);
        assertEquals(2, actual.size());
        FruitTransaction transaction = actual.get(1);
        assertEquals(FruitTransaction.Operation.PURCHASE, transaction.getOperation());
    }
}


package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransaction;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DataConverterImplTest {

    private DataConverterImpl dataConverter;

    @BeforeEach
    void setUp() {
        dataConverter = new DataConverterImpl();
    }

    @Test
    void convertToTransaction_validInput_shouldReturnTransactions() {
        // Given
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,banana,100",
                "s,apple,50",
                "p,banana,20",
                "r,apple,10"
        );

        // When
        List<FruitTransaction> actual =
                dataConverter.convertToTransaction(input);

        // Then
        assertEquals(4, actual.size());

        assertEquals(
                FruitTransaction.Operation.BALANCE,
                actual.get(0).getOperation()
        );
        assertEquals("banana", actual.get(0).getFruit());
        assertEquals(100, actual.get(0).getQuantity());

        assertEquals(
                FruitTransaction.Operation.SUPPLY,
                actual.get(1).getOperation()
        );
        assertEquals("apple", actual.get(1).getFruit());
        assertEquals(50, actual.get(1).getQuantity());

        assertEquals(
                FruitTransaction.Operation.PURCHASE,
                actual.get(2).getOperation()
        );

        assertEquals(
                FruitTransaction.Operation.RETURN,
                actual.get(3).getOperation()
        );
    }

    @Test
    void convertToTransaction_nullInput_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(null)
        );
    }

    @Test
    void convertToTransaction_emptyInput_shouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(List.of())
        );
    }

    @Test
    void convertToTransaction_emptyLine_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                ""
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_invalidCsvFormat_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,banana"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_emptyFruit_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,,100"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_emptyQuantity_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,banana,"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_invalidQuantity_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,banana,abc"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_negativeQuantity_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "b,banana,-10"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }

    @Test
    void convertToTransaction_unknownOperation_shouldThrowException() {
        List<String> input = List.of(
                "type,fruit,quantity",
                "x,banana,100"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dataConverter.convertToTransaction(input)
        );
    }
}

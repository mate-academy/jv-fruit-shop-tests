package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.DataConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DataConverterImplTest {
    private static final List<String> INPUT_DATA = new ArrayList<>();
    private static final List<FruitTransactional> OUTPUT_FRUIT = new ArrayList<>();
    private static final Map<String, Integer> STORAGE = new LinkedHashMap<>();
    private static DataConverter dataConverter;
    private static final String RESULT =
            "fruit,quantity" + System.lineSeparator() + "banana,152" + System.lineSeparator()
                    + "apple,90";

    @BeforeAll
    static void beforeAll() {
        dataConverter = new DataConverterImpl();

        OUTPUT_FRUIT.add(new FruitTransactional(Operation.BALANCE, "banana", 20));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.BALANCE, "apple", 100));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.SUPPLY, "banana", 100));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.PURCHASE, "banana", 13));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.RETURN, "apple", 10));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.PURCHASE, "apple", 20));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.PURCHASE, "banana", 5));
        OUTPUT_FRUIT.add(new FruitTransactional(Operation.SUPPLY, "banana", 50));

        STORAGE.put("banana", 152);
        STORAGE.put("apple", 90);
    }

    @BeforeEach
    void setUp() {
        INPUT_DATA.clear();
        INPUT_DATA.add("type,fruit,quantity");
        INPUT_DATA.add("b,banana,20");
        INPUT_DATA.add("b,apple,100");
        INPUT_DATA.add("s,banana,100");
        INPUT_DATA.add("p,banana,13");
        INPUT_DATA.add("r,apple,10");
        INPUT_DATA.add("p,apple,20");
        INPUT_DATA.add("p,banana,5");
        INPUT_DATA.add("s,banana,50");
    }

    @Test
    void convertToTransaction_listEmpty_ok() {
        assertEquals(new ArrayList<>(), dataConverter.convertToTransaction(new ArrayList<>()));
    }

    @Test
    void convertToTransaction_listValid_ok() {
        assertEquals(OUTPUT_FRUIT, dataConverter.convertToTransaction(INPUT_DATA));
    }

    @Test
    void convertToTransaction_zeroQuantity_ok() {
        INPUT_DATA.add("b,banana,0");
        List<FruitTransactional> result = dataConverter.convertToTransaction(INPUT_DATA);
        assertEquals(0, result.get(result.size() - 1).getQuantity());
    }

    @Test
    void convertToTransaction_onlyHeader_ok() {
        assertEquals(List.of(), dataConverter.convertToTransaction(List.of("type,fruit,quantity")));
    }

    @Test
    void convertToString_mapValid_ok() {
        assertEquals(RESULT, dataConverter.convertToString(STORAGE));
    }

    @Test
    void convertToString_mapEmpty_ok() {
        assertEquals("fruit,quantity" + System.lineSeparator(),
                dataConverter.convertToString(new HashMap<>()));
    }

    @Test
    void convertToTransaction_inputNull_notOk() {
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(null));
        assertEquals("Data can't be null", e.getMessage());
    }

    @Test
    void convertToTransaction_valueInListNull_notOk() {
        INPUT_DATA.add(null);
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("Data row can't be null", e.getMessage());
    }

    @Test
    void convertToTransaction_quantityNegative_notOk() {
        INPUT_DATA.add("b,banana,-1");
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("quantity can't be negative: " + -1, e.getMessage());
    }

    @Test
    void convertToTransaction_quantityNotNumber_notOk() {
        INPUT_DATA.add("a,apple,g");
        Exception e = assertThrows(NumberFormatException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("For input string: \"g\"", e.getMessage());
    }

    @Test
    void convertToTransaction_columnsLessThree_notOk() {
        INPUT_DATA.add("b,banana-1");
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("data: b,banana-1 most have three value.", e.getMessage());
    }

    @Test
    void convertToTransaction_columnsMoreThree_notOk() {
        INPUT_DATA.add("b,banana,1,34");
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("data: b,banana,1,34 most have three value.", e.getMessage());
    }

    @Test
    void convertToTransaction_fruitEmpty_notOk() {
        INPUT_DATA.add("b,,12");
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("Fruit name missing", e.getMessage());
    }

    @Test
    void convertToTransaction_typeOperationNoValid_notOk() {
        INPUT_DATA.add("h,banana,3");
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToTransaction(INPUT_DATA));
        assertEquals("code - " + "h" + " is not found.", e.getMessage());
    }

    @Test
    void convertToString_inputNull_notOK() {
        Exception e = assertThrows(RuntimeException.class,
                () -> dataConverter.convertToString(null));
        assertEquals("Fruits map can't be null", e.getMessage());
    }
}

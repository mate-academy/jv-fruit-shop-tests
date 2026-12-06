package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.db.Storage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReportGeneratorImplTest {
    private Storage storage;
    private ReportGeneratorImpl reportGenerator;

    @BeforeEach
    void setUp() {
        storage = new Storage();
        reportGenerator = new ReportGeneratorImpl(storage);
    }

    @Test
    void getReport_validReport_returnsReport() {
        storage.getFruits().put("banana", 50);
        String actual = reportGenerator.getReport();
        String expected = "fruit,quantity\n"
                + "banana,50";
        assertEquals(expected, actual);
    }

    @Test
    void getReport_emptyStorage_returnsHeader() {
        String expected = "fruit,quantity\n";
        String actual = reportGenerator.getReport();
        assertEquals(expected, actual);
    }

    @Test
    void constructor_nullStorage_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> new ReportGeneratorImpl(null));
    }
}

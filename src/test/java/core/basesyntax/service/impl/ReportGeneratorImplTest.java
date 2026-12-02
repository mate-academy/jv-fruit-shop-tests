
package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.db.Storage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReportGeneratorImplTest {

    private ReportGeneratorImpl reportGenerator;

    @BeforeEach
    void setUp() {
        reportGenerator = new ReportGeneratorImpl();
    }

    @Test
    void getReport_shouldReturnReportWithHeaderAndFruits() {
        // Given
        String banana = "testBanana";
        String apple = "testApple";

        Storage.put(banana, 100);
        Storage.put(apple, 50);

        // When
        String actual = reportGenerator.getReport();

        // Then
        String lineSeparator = System.lineSeparator();

        assertTrue(actual.startsWith(
                "fruit,quantity" + lineSeparator));

        assertTrue(actual.contains(
                banana + ",100" + lineSeparator));

        assertTrue(actual.contains(
                apple + ",50" + lineSeparator));
    }
}

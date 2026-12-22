package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.service.Reading;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FileReaderImplTest {

    private static final List<String> INPUT_DATA = new ArrayList<>();
    private static Reading reading;

    @BeforeAll
    static void beforeAll() {
        reading = new FileReaderImpl();

        INPUT_DATA.add("type,fruit,quantity");
        INPUT_DATA.add("b,banana,20");
    }

    @Test
    void read_fileValid_ok() {
        List<String> result = reading.read("src/test/resources/input.csv");
        assertFalse(result.isEmpty());
        assertEquals(INPUT_DATA, result);
    }

    @Test
    void read_emptyFile_ok() {
        List<String> result = reading.read("src/test/resources/empty.csv");
        assertTrue(result.isEmpty());
    }

    @Test
    void read_fileNull_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> reading.read(null));
        assertEquals("File - null can't be reading.", e.getMessage());
    }

    @Test
    void read_fileEmpty_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> reading.read(""));
        assertEquals("File -  can't be reading.", e.getMessage());
    }

    @Test
    void read_fileNotValid_notOk() {
        Exception e = assertThrows(RuntimeException.class,
                () -> reading.read("src/test/resources/notValidDirectory/input.csv"));
        assertEquals("File - src/test/resources/notValidDirectory/input.csv can't be reading.",
                e.getMessage());
    }
}

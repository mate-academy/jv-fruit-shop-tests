package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.basesyntax.service.Writing;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FileWriterImplTest {
    private static final String STRING_INPUT_DATA =
            "fruit,quantity" + System.lineSeparator() + "apple,90" + System.lineSeparator()
                    + "banana,152";
    private static Writing writing;

    @BeforeAll
    static void beforeAll() {
        writing = new FileWriterImpl();
    }

    @Test
    void write_fileSave_ok() throws IOException {
        writing.write("src/test/resources/output.csv", STRING_INPUT_DATA);
        String result = Files.readString(Path.of("src/test/resources/output.csv"));
        assertFalse(result.isEmpty());
        assertEquals(STRING_INPUT_DATA, result);
    }

    @Test
    void write_dataEmpty_ok() throws IOException {
        assertDoesNotThrow(() -> writing.write("src/test/resources/output.csv", ""));
        assertTrue(Files.readString(Path.of("src/test/resources/output.csv")).isEmpty());
    }

    @Test
    void write_fileNull_notOk() {
        Exception e = assertThrows(RuntimeException.class,
                () -> writing.write(null, STRING_INPUT_DATA));
        assertEquals("Invalid file path", e.getMessage());
    }

    @Test
    void write_fileEmpty_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> writing.write("", null));
        assertEquals("Invalid file path", e.getMessage());
    }

    @Test
    void write_fileBlank_notOk() {
        Exception e = assertThrows(RuntimeException.class, () -> writing.write("    ", null));
        assertEquals("Invalid file path", e.getMessage());
    }

    @Test
    void write_fileNotValid_notOk() {
        Exception e = assertThrows(RuntimeException.class,
                () -> writing.write("src/test/resources/nonExistingDirectory/output.csv",
                        STRING_INPUT_DATA));
        assertEquals("file: src/test/resources/nonExistingDirectory/output.csv can't be write.",
                e.getMessage());
    }

    @Test
    void write_dataNull_notOk() {
        Exception e = assertThrows(RuntimeException.class,
                () -> writing.write("src/test/resources/output.csv", null));
        assertEquals("Data can't be null", e.getMessage());
    }

}

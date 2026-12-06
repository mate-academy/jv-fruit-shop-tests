package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FileReaderImplTest {
    private String filename;
    private FileReaderImpl fileReader;

    @BeforeEach
    void setUp() {
        fileReader = new FileReaderImpl();
    }

    @Test
    void read_fileNameIsNull_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> fileReader.read(null));
    }

    @Test
    void read_nonExistingFile_notOk() {
        filename = "src/test/resources/nonExisting.csv";
        assertThrows(RuntimeException.class,
                () -> fileReader.read(filename));
    }

    @Test
    void read_ExistingFile_Ok() {
        filename = "src/test/resources/test.csv";
        List<String> actual = fileReader.read(filename);
        assertEquals(3, actual.size());
        assertEquals("type,fruit,quantity", actual.get(0));
    }
}

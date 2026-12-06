package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FileWriterImplTest {
    private String resultRep;
    private String csvFile;
    private FileWriterImpl fileWriter;

    @BeforeEach
    void setUp() {
        fileWriter = new FileWriterImpl();
    }

    @Test
    void write_nullContent_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> fileWriter.write(null,"src/test/resources/put.csv"));
    }

    @Test
    void write_nullFileName_notOk() {
        assertThrows(IllegalArgumentException.class,
                () -> fileWriter.write("lol",null));
    }

    @Test
    void write_validWriting_returnsCsvFile() throws IOException {
        resultRep = "lol";
        csvFile = "src/test/resources/output.csv";
        fileWriter.write(resultRep, csvFile);
        String actual = Files.readString(Path.of(csvFile));
        assertEquals("lol", actual);
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(Path.of("src/test/resources/output.csv"));
    }
}

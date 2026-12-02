
package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FileWriterImplTest {

    private FileWriterImpl fileWriter;

    @TempDir
    private Path tempDir;

    @BeforeEach
    void setUp() {
        fileWriter = new FileWriterImpl();
    }

    @Test
    void write_validReport_shouldWriteFile() throws IOException {
        // Given
        String report = "fruit,quantity\nbanana,100\napple,50\n";
        Path file = tempDir.resolve("report.csv");

        // When
        fileWriter.write(report, file.toString());

        // Then
        String actual = Files.readString(file);
        assertEquals(report, actual);
    }

    @Test
    void write_emptyReport_shouldCreateEmptyFile() throws IOException {
        // Given
        String report = "";
        Path file = tempDir.resolve("empty.csv");

        // When
        fileWriter.write(report, file.toString());

        // Then
        assertEquals("", Files.readString(file));
    }

    @Test
    void write_nullReport_shouldThrowException() {
        // Given
        Path file = tempDir.resolve("report.csv");

        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileWriter.write(null, file.toString())
        );
    }

    @Test
    void write_nullPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileWriter.write("fruit,quantity", null)
        );
    }

    @Test
    void write_emptyPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileWriter.write("fruit,quantity", "")
        );
    }

    @Test
    void write_blankPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileWriter.write("fruit,quantity", "   ")
        );
    }

    @Test
    void write_invalidPath_shouldThrowException() {
        // Given
        Path directory = tempDir.resolve("non-existing");
        Path file = directory.resolve("report.csv");

        // When & Then
        assertThrows(
                RuntimeException.class,
                () -> fileWriter.write("fruit,quantity", file.toString())
        );
    }
}

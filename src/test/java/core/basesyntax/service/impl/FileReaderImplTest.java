
package core.basesyntax.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FileReaderImplTest {

    private FileReaderImpl fileReader;

    @TempDir
    private Path tempDir;

    @BeforeEach
    void setUp() {
        fileReader = new FileReaderImpl();
    }

    @Test
    void read_validFile_shouldReturnLines() throws IOException {
        // Given
        Path file = tempDir.resolve("test.csv");
        List<String> expected = List.of(
                "type,fruit,quantity",
                "b,banana,100",
                "s,apple,50"
        );
        Files.write(file, expected);

        // When
        List<String> actual = fileReader.read(file.toString());

        // Then
        assertEquals(expected, actual);
    }

    @Test
    void read_emptyFile_shouldReturnEmptyList() throws IOException {
        // Given
        Path file = tempDir.resolve("empty.csv");
        Files.createFile(file);

        // When
        List<String> actual = fileReader.read(file.toString());

        // Then
        assertEquals(List.of(), actual);
    }

    @Test
    void read_nullPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileReader.read(null)
        );
    }

    @Test
    void read_emptyPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileReader.read("")
        );
    }

    @Test
    void read_blankPath_shouldThrowException() {
        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> fileReader.read("   ")
        );
    }

    @Test
    void read_nonExistingFile_shouldThrowException() {
        // Given
        Path file = tempDir.resolve("non-existing.csv");

        // When & Then
        assertThrows(
                RuntimeException.class,
                () -> fileReader.read(file.toString())
        );
    }
}

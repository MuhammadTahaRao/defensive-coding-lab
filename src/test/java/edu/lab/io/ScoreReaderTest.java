package edu.lab.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ScoreReaderTest {

    @Test
    void readLinesReturnsExpectedContent(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("scores.txt");
        Files.write(file, List.of("Ali 90", "Sara 95"));

        List<String> lines = ScoreReader.readLines(file);
        assertEquals(List.of("Ali 90", "Sara 95"), lines);
    }

    @Test
    void copyCreatesIdenticalFile(@TempDir Path tempDir) throws IOException {
        Path source = tempDir.resolve("source.txt");
        Path target = tempDir.resolve("target.txt");
        Files.write(source, List.of("Line 1", "Line 2", "Line 3"));

        ScoreReader.copy(source, target);
        assertEquals(Files.readAllLines(source), Files.readAllLines(target));
    }

    @Test
    void readMissingFileThrowsNoSuchFileException(@TempDir Path tempDir) {
        Path missing = tempDir.resolve("does-not-exist.txt");
        assertThrows(NoSuchFileException.class, () -> ScoreReader.readLines(missing));
    }
}
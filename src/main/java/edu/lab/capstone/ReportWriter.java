package edu.lab.capstone;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

public final class ReportWriter {
    private ReportWriter() { }

    public static void write(Path target, String sourceName, ImportResult result) throws IOException {
        String rejectedLines = result.rejected().stream()
            .map(r -> r.getLineNumber() + " (" + r.getField() + ")")
            .collect(Collectors.joining(", "));

        try (BufferedWriter writer = Files.newBufferedWriter(target)) {
            writer.write("Import summary for " + sourceName);
            writer.newLine();
            writer.write("Total records : " + result.total());
            writer.newLine();
            writer.write("Imported      : " + result.imported().size());
            writer.newLine();
            writer.write("Rejected      : " + result.rejected().size());
            writer.newLine();
            writer.write("Rejected lines: " + (rejectedLines.isEmpty() ? "none" : rejectedLines));
            writer.newLine();
        }
    }
}
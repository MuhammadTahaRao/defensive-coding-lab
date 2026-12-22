package edu.lab.capstone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EnrollmentImporter {
    private static final Logger log = LoggerFactory.getLogger(EnrollmentImporter.class);

    public ImportResult importFile(Path file) throws ImportException {
        log.info("Starting import from {}", file.getFileName());
        List<Enrollment> imported = new ArrayList<>();
        List<InvalidRecordException> rejected = new ArrayList<>();
        Set<String> seenIds = new HashSet<>();
        int total = 0;

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String header = reader.readLine(); // skip header
            if (header == null) {
                return new ImportResult(0, imported, rejected);
            }

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                total++;
                try {
                    Enrollment e = RecordParser.parse(line, lineNumber);
                    if (!seenIds.add(e.studentId())) {
                        throw new InvalidRecordException(lineNumber, "studentId",
                            "duplicate studentId: " + e.studentId());
                    }
                    imported.add(e);
                    log.debug("Accepted line {}: id={}, email={}",
                        lineNumber, e.studentId(), RecordParser.maskEmail(e.email()));
                } catch (InvalidRecordException e) {
                    rejected.add(e);
                    log.warn("Rejected line {} (field={}): {}",
                        e.getLineNumber(), e.getField(), e.getMessage());
                }
            }
        } catch (IOException e) {
            log.error("Failed to read enrollment file: {}", file, e);
            throw new ImportException("Cannot read file: " + file, e);
        }

        assert imported.size() + rejected.size() == total
            : "imported + rejected must equal total";
        assert seenIds.size() == imported.size()
            : "duplicate studentId detected in imported list";

        log.info("Finished import from {}: total={}, imported={}, rejected={}",
            file.getFileName(), total, imported.size(), rejected.size());
        return new ImportResult(total, imported, rejected);
    }
}
package edu.lab.capstone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Path;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java -ea edu.lab.capstone.Main <enrollments.csv>");
            System.exit(1);
        }

        Path input = Path.of(args[0]);
        Path report = Path.of("import-report.txt");
        EnrollmentImporter importer = new EnrollmentImporter();

        try {
            ImportResult result = importer.importFile(input);
            ReportWriter.write(report, input.getFileName().toString(), result);
            System.out.println("Report written to " + report);
        } catch (ImportException e) {
            log.error("Import aborted", e);
            System.exit(2);
        } catch (IOException e) {
            log.error("Failed to write report", e);
            System.exit(3);
        }
    }
}
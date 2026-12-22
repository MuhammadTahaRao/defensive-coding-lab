package edu.lab.capstone;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentImporterTest {

    private final EnrollmentImporter importer = new EnrollmentImporter();

    @Test
    void importsValidAndRejectsInvalidRows(@TempDir Path dir) throws Exception {
        Path csv = dir.resolve("enrollments.csv");
        Files.write(csv, List.of(
            "studentId,name,age,email,courseCode",
            "S001,Ayesha Khan,20,ayesha@example.com,SE301",
            "S002,,21,bilal@example.com,SE301",
            "S003,Chen Wei,abc,chen@example.com,SE305",
            "S004,Dina Park,19,dina@example,SE301",
            "S005,Omar Ali,22,omar@example.com,SE305"
        ));

        ImportResult res = importer.importFile(csv);
        assertEquals(5, res.total());
        assertEquals(2, res.imported().size());
        assertEquals(3, res.rejected().size());
    }

    @Test
    void missingFileThrowsImportExceptionWithCause(@TempDir Path dir) {
        Path missing = dir.resolve("no-such-file.csv");
        ImportException ex = assertThrows(ImportException.class, () -> importer.importFile(missing));
        assertInstanceOf(IOException.class, ex.getCause());
    }

    @Test
    void rejectsBlankStudentId() {
        assertThrows(InvalidRecordException.class,
            () -> RecordParser.parse(" ,Ali,20,ali@example.com,SE301", 2));
    }

    @Test
    void rejectsOutOfRangeAge() {
        assertThrows(InvalidRecordException.class,
            () -> RecordParser.parse("S010,Ali,150,ali@example.com,SE301", 2));
    }

    @Test
    void rejectsInvalidEmail() {
        assertThrows(InvalidRecordException.class,
            () -> RecordParser.parse("S010,Ali,20,not-an-email,SE301", 2));
    }

    @Test
    void rejectsWrongColumnCount() {
        assertThrows(InvalidRecordException.class,
            () -> RecordParser.parse("S010,Ali,20", 2));
    }

    @Test
    void rejectsDuplicateStudentId(@TempDir Path dir) throws Exception {
        Path csv = dir.resolve("dup.csv");
        Files.write(csv, List.of(
            "studentId,name,age,email,courseCode",
            "S001,Ayesha Khan,20,ayesha@example.com,SE301",
            "S001,Ayesha Duplicate,21,ayesha2@example.com,SE302"
        ));

        ImportResult res = importer.importFile(csv);
        assertEquals(1, res.imported().size());
        assertEquals(1, res.rejected().size());
    }

    @Test
    void reportWriterCreatesExpectedSummary(@TempDir Path dir) throws Exception {
        Path report = dir.resolve("import-report.txt");
        ImportResult res = new ImportResult(
            5,
            List.of(new Enrollment("S001", "Ayesha", 20, "a@example.com", "SE301")),
            List.of(new InvalidRecordException(3, "name", "blank"))
        );
        ReportWriter.write(report, "enrollments.csv", res);
        String content = Files.readString(report);
        assertTrue(content.contains("Total records : 5"));
        assertTrue(content.contains("3 (name)"));
    }
}
package sms;

import org.junit.jupiter.api.Test;
import sms.model.*;
import sms.persistence.CsvManager;

import java.io.File;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests CSV export and import logic.
 */
public class CsvManagerTest {

    @Test
    public void testExportImportCsv() throws Exception {
        // 1) Original repository
        StudentRepository repo = new StudentRepository();

        UndergraduateStudent u =
                new UndergraduateStudent("U1", "Alice", "CS", 2);
        u.addSubject(new Subject("Math", 6, 'A'));
        u.addSubject(new Subject("Prog", 4, 'B'));

        repo.addStudent(u);

        // 2) Create temporary CSV file
        File csv = Files.createTempFile("students", ".csv").toFile();
        csv.deleteOnExit();

        // 3) Export to CSV, then import back
        CsvManager.exportToCsv(repo, csv.getAbsolutePath());
        StudentRepository loaded =
                CsvManager.importFromCsv(csv.getAbsolutePath());

        // 4) Check that there is 1 student after import
        assertEquals(1, loaded.getStudents().size(),
                "Imported repository should contain 1 student");

        Student ls = loaded.getStudents().get(0);

        // 5) Check basic properties and GPA
        assertEquals("U1", ls.getId());
        assertEquals("Alice", ls.getName());
        assertEquals(u.getGpa(), ls.getGpa(), 0.0001,
                "GPA after CSV import should match original GPA");
    }
}

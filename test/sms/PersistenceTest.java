package sms;

import org.junit.jupiter.api.Test;
import sms.model.*;
import sms.persistence.PersistenceManager;

import java.io.File;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests binary serialization save/load using PersistenceManager.
 */
public class PersistenceTest {

    @Test
    public void testSaveAndLoadRepository() throws Exception {
        // 1) Build a repository with one student
        StudentRepository repo = new StudentRepository();

        UndergraduateStudent u =
                new UndergraduateStudent("U1", "Alice", "CS", 2);
        u.addSubject(new Subject("Math", 6, 'A'));
        u.addSubject(new Subject("Prog", 4, 'B'));

        repo.addStudent(u);

        // 2) Create a temporary file that will be deleted automatically
        File temp = Files.createTempFile("students", ".dat").toFile();
        temp.deleteOnExit();

        // 3) Save the repository, then load it back
        PersistenceManager.save(repo, temp);
        StudentRepository loaded = PersistenceManager.load(temp);

        // 4) Check that we got the same number of students
        assertEquals(1, loaded.getStudents().size(),
                "Loaded repository should contain 1 student");

        Student loadedStudent = loaded.getStudents().getFirst();

        // 5) Check that ID, name and GPA are preserved
        assertEquals("U1", loadedStudent.getId());
        assertEquals("Alice", loadedStudent.getName());
        assertEquals(u.getGpa(), loadedStudent.getGpa(), 0.0001,
                "Loaded GPA should match original GPA");
    }
}

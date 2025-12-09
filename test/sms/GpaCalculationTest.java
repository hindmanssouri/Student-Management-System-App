package sms;

import org.junit.jupiter.api.Test;
import sms.model.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests GPA calculation logic for both student types.
 */
public class GpaCalculationTest {

    @Test
    public void testUndergraduateGpa() {
        // Create an undergraduate student
        UndergraduateStudent u =
                new UndergraduateStudent("U1", "Alice", "Computer Science", 2);

        // Add subjects:
        // Math: 6 credits, grade A → 4.0 * 6 = 24 points
        // Programming: 4 credits, grade B → 3.0 * 4 = 12 points
        // Total points = 36, total credits = 10 → GPA = 3.6
        u.addSubject(new Subject("Math", 6, 'A'));
        u.addSubject(new Subject("Programming", 4, 'B'));

        double gpa = u.getGpa(); // Student.addSubject() should recalcGpa()

        // Expected GPA = 3.6, with small delta for double comparison
        assertEquals(3.6, gpa, 0.0001,
                "Undergraduate GPA should be 3.6");
    }

    @Test
    public void testGraduateGpa() {
        // A = 4, B = 3, C = 2, D = 1, F = 0
        GraduatedStudent g = new GraduatedStudent("G1", "Bob", "Physics", 1);
        // Research: 5 credits, A  -> 4.0 * 5 = 20 points
        // Seminar : 5 credits, C  -> 2.0 * 5 = 10 points
        // Total   : 30 points over 10 credits => GPA = 3.0
        g.addSubject(new Subject("Research", 5, 'A'));
        g.addSubject(new Subject("Seminar", 5, 'C'));

        double gpa = g.getGpa();

        assertEquals(3.0, gpa, 0.0001, "Graduate GPA should be 3.0");
    }

}

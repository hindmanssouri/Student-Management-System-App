package sms.persistence;

import sms.model.*;

import java.io.*;

/**
 * Handles exporting and importing StudentRepository in CSV format.
 */
public class CsvManager {

    /**
     * EXPORT students to a CSV file.
     */
    public static void exportToCsv(StudentRepository repo, String filename) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {//Creates a writer that writes text into a file

            // Header row
            pw.println("ID,Name,Type,Major,Year,GPA,Subject,Credits,Grade");

            // One line per subject
            for (Student s : repo.getStudents()) {
                for (Subject subj : s.getSubjects()) {
                    pw.printf("%s,%s,%s,%s,%d,%.2f,%s,%d,%c%n",
                            s.getId(),
                            s.getName(),
                            s.getType(),
                            s.getMajor(),
                            s.getYear(),
                            s.getGpa(),
                            subj.getName(),
                            subj.getCredits(),
                            subj.getGrade()
                    );
                }
            }
        }
    }

    /**
     * IMPORT students from a CSV file.
     */
    public static StudentRepository importFromCsv(String filename) throws IOException {
        StudentRepository repo = new StudentRepository();//Create a new StudentRepository object to hold the imported students

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) { //Read the file with BufferedReader line by line

            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                String id    = p[0];
                String name  = p[1];
                String type  = p[2];
                String major = p[3];
                int year     = Integer.parseInt(p[4]);

                String subjName = p[6];
                int credits     = Integer.parseInt(p[7]);
                char grade      = p[8].charAt(0);

                // find existing student or create new one
                Student student = repo.findById(id).orElse(null);

                if (student == null) {
                    if (type.equals("Undergraduate")) {
                        student = new UndergraduateStudent(id, name, major, year);
                    } else {
                        student = new GraduatedStudent(id, name, major, year);
                    }
                    repo.addStudent(student);
                }

                // add subject
                student.addSubject(new Subject(subjName, credits, grade));
            }
        }

        return repo;
    }
}

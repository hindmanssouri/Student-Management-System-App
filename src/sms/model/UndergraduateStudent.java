package sms.model;

public class UndergraduateStudent extends Student {

    public UndergraduateStudent(String id, String name, String major, int year) {
        super(id, name, major, year);
    }

    @Override
    public double calculateGpa() {
        int totalCredits = 0;
        double totalPoints = 0.0;

        for (Subject s : subjects) {
            int c = s.getCredits();
            double p = gradeToPoints(s.getGrade()); // A=4, B=3, C=2, D=1, F=0
            totalCredits += c;
            totalPoints += p * c;
        }

        if (totalCredits == 0) return 0.0;
        return totalPoints / totalCredits;
    }

    private double gradeToPoints(char g) {
        g = Character.toUpperCase(g);
        return switch (g) {
            case 'A' -> 4.0;
            case 'B' -> 3.0;
            case 'C' -> 2.0;
            case 'D' -> 1.0;
            default -> 0.0; // F or anything invalid
        };
    }

    @Override
    public String getType() {
        return "Undergraduate";
    }
}


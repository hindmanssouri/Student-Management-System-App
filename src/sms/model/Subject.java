package sms.model;

import java.io.Serializable;

public class Subject implements Serializable {
    private String name;
    private int credits;
    private char grade; // 'A','B','C','D','F'

    public Subject(String name, int credits, char grade) {
        this.name = name;
        this.credits = credits;
        setGrade(grade); // validation
    }

    public String getName() { return name; }
    public int getCredits() { return credits; }
    public char getGrade() { return grade; }

    public void setGrade(char grade) {
        grade = Character.toUpperCase(grade);
        if ("ABCDF".indexOf(grade) == -1) {
            throw new IllegalArgumentException("Invalid grade: " + grade);
        }
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " (" + credits + " cr, " + grade + ")";
    }
}


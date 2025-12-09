package sms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

//abstract base class; inherits from Person
public abstract class Student extends Person implements Serializable {

    //protected to allow subclass access
    protected List<Subject> subjects = new ArrayList<>();
    protected double gpa;
    protected String major;
    protected int year;

    public Student(String id, String name, String major, int year) {
        super(id, name);//Person constructor called
        this.major = major;
        // Validate and set year of study
        setYear(year);
        // Subjects start empty — GPA recalculated when subjects are added
        this.gpa = 0.0;
    }


    public List<Subject> getSubjects() { return subjects; }

    public String getMajor() { return major; }
    public int getYear() { return year; }
    public double getGpa() { return gpa; }


    public void setYear(int year) {
        if (year < 1 || year > 7) {
            throw new IllegalArgumentException("Year must be between 1 and 7.");
        }
        this.year = year;
    }

    //gpa is not calculated manually
    public void addSubject(Subject s) {
        subjects.add(s);
        recalcGpa();
    }

    //method to update grade for a subject and recalculate GPA
    public void updateGrade(String subjectName, char newGrade) {
        for (Subject s : subjects) {
            if (s.getName().equalsIgnoreCase(subjectName)) {
                s.setGrade(newGrade);
                recalcGpa();
                return;
            }
        }
        throw new IllegalArgumentException("Subject not found: " + subjectName);
    }

    //helper method to recalculate GPA whenever subjects/grades change
    protected void recalcGpa() {
        this.gpa = calculateGpa();
    }

    //abstract method to be implemented by subclasses
    public abstract double calculateGpa();
    public abstract String getType(); // "Undergraduate" / "Graduate"
}

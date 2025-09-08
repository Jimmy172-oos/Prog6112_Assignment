package edutrackconsole;

import java.util.Arrays;

public class Student {
    private String studentId;
    private String name;
    private int[] grades;

    public Student(String studentId, String name, int[] grades) {
        this.studentId = studentId;
        this.name = name;
        this.grades = grades;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int[] getGrades() { return grades; }
    public void setGrades(int[] grades) { this.grades = grades; }

    public double calculateAverage() {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int grade : grades) {
            if (grade < 0 || grade > 100) {
                System.out.println("Warning: Grade " + grade + " for " + name + " is out of bounds (0-100).");
            }
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public String getReportLine() {
        return String.format("%-7s | %-15s | %-15s | %-15s | %5.2f",
                studentId, name, "Standard", Arrays.toString(grades), calculateAverage());
    }
}
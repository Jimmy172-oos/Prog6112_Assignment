package edutrackconsole;

import java.util.Arrays;

public class HighSchoolStudent extends Student {
    private String gradeLevel;

    public HighSchoolStudent(String studentId, String name, int[] grades, String gradeLevel) {
        super(studentId, name, grades);
        this.gradeLevel = gradeLevel;
    }

    public String getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(String gradeLevel) { this.gradeLevel = gradeLevel; }

    @Override
    public String getReportLine() {
        return String.format("%-7s | %-15s | %-15s | %-15s | %5.2f",
                getStudentId(), getName(), "HS-" + gradeLevel, Arrays.toString(getGrades()), calculateAverage());
    }
}
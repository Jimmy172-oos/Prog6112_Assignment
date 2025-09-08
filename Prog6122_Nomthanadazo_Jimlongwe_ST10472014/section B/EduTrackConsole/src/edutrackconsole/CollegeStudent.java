package edutrackconsole;

import java.util.Arrays;

public class CollegeStudent extends Student {
    private String major;

    public CollegeStudent(String studentId, String name, int[] grades, String major) {
        super(studentId, name, grades);
        this.major = major;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    @Override
    public String getReportLine() {
        return String.format("%-7s | %-15s | %-15s | %-15s | %5.2f",
                getStudentId(), getName(), "Coll-" + major, Arrays.toString(getGrades()), calculateAverage());
    }
}
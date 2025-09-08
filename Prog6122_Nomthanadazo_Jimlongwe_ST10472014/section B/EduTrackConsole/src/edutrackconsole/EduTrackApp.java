package edutrackconsole;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class EduTrackApp {
    private List<Student> students;

    public static void main(String[] args) {
        EduTrackApp app = new EduTrackApp();
        app.initializeStudents();
        app.runMenu();
    }

    private void initializeStudents() {
        students = new ArrayList<>();
        students.add(new HighSchoolStudent("HS101", "Alice Johnson", new int[]{85, 92, 78}, "Sophomore"));
        students.add(new CollegeStudent("C201", "Bob Smith", new int[]{88, 95, 91, 87}, "Computer Science"));
        students.add(new HighSchoolStudent("HS102", "Charlie Brown", new int[]{70, 65, 80}, "Freshman"));
        students.add(new CollegeStudent("C202", "Diana Prince", new int[]{92, 99, 100, 98}, "Engineering"));
        students.add(new Student("S301", "Generic Student", new int[]{75, 80, 75}));
    }

    private void runMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n--- EduTrack Console ---");
            System.out.println("1. View All Students Report");
            System.out.println("2. View Class Statistics");
            System.out.println("3. Add a New Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        printStudentReport();
                        break;
                    case 2:
                        printClassStatistics();
                        break;
                    case 3:
                        addNewStudent(scanner);
                        break;
                    case 4:
                        System.out.println("Exiting EduTrack. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine();
                choice = 0;
            }

        } while (choice != 4);
        scanner.close();
    }

    private void addNewStudent(Scanner scanner) {
        System.out.println("\n--- Add a New Student ---");

        try {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter student type (1 for Standard, 2 for High School, 3 for College): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter grades separated by spaces (e.g., 85 92 78): ");
            String gradesInput = scanner.nextLine();
            String[] gradeStrings = gradesInput.split(" ");
            int[] grades = new int[gradeStrings.length];
            for (int i = 0; i < gradeStrings.length; i++) {
                grades[i] = Integer.parseInt(gradeStrings[i]);
            }

            Student newStudent;
            switch (type) {
                case 1:
                    newStudent = new Student(id, name, grades);
                    break;
                case 2:
                    System.out.print("Enter Grade Level (e.g., Freshman): ");
                    String level = scanner.nextLine();
                    newStudent = new HighSchoolStudent(id, name, grades, level);
                    break;
                case 3:
                    System.out.print("Enter Major: ");
                    String major = scanner.nextLine();
                    newStudent = new CollegeStudent(id, name, grades, major);
                    break;
                default:
                    System.out.println("Invalid type. Creating a Standard student.");
                    newStudent = new Student(id, name, grades);
                    break;
            }

            students.add(newStudent);
            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers for grades.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please try again.");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private void printStudentReport() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\n=== FULL STUDENT REPORT ===");
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.printf("%-7s | %-15s | %-15s | %-15s | %-5s\n", "ID", "Name", "Type", "Grades", "Avg");
        System.out.println("----------------------------------------------------------------------------------------");
        for (Student student : students) {
            System.out.println(student.getReportLine());
        }
        System.out.println("----------------------------------------------------------------------------------------");
    }

    private void printClassStatistics() {
        if (students == null || students.isEmpty()) {
            System.out.println("No student data available.");
            return;
        }

        double totalClassAverage = 0;
        Student topStudent = students.get(0);
        int hsCount = 0;
        double hsTotal = 0;
        int collCount = 0;
        double collTotal = 0;

        for (Student s : students) {
            double studentAvg = s.calculateAverage();
            totalClassAverage += studentAvg;

            if (studentAvg > topStudent.calculateAverage()) {
                topStudent = s;
            }

            if (s instanceof HighSchoolStudent) {
                hsCount++;
                hsTotal += studentAvg;
            } else if (s instanceof CollegeStudent) {
                collCount++;
                collTotal += studentAvg;
            }
        }

        totalClassAverage /= students.size();
        double hsAverage = (hsCount > 0) ? hsTotal / hsCount : 0;
        double collAverage = (collCount > 0) ? collTotal / collCount : 0;

        System.out.println("\n=== CLASS STATISTICS ===");
        System.out.printf("Overall Class Average: %.2f\n", totalClassAverage);
        System.out.printf("Top Performing Student: %s (Avg: %.2f)\n", topStudent.getName(), topStudent.calculateAverage());
        System.out.printf("High School Student Average: %.2f\n", hsAverage);
        System.out.printf("College Student Average: %.2f\n", collAverage);
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("================================");

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGrade();
                    break;
                case 3:
                    displayStudentReport();
                    break;
                case 4:
                    displaySummaryReport();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 5.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add a student");
        System.out.println("2. Add a grade");
        System.out.println("3. View an individual student report");
        System.out.println("4. View summary of all students");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        if (findStudent(name) != null) {
            System.out.println("A student with that name already exists.");
            return;
        }

        students.add(new Student(name));
        System.out.println("Student added successfully.");
    }

    private static void addGrade() {
        if (students.isEmpty()) {
            System.out.println("Please add a student first.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        double grade = readDouble("Enter grade (0-100): ");
        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100.");
            return;
        }

        student.addGrade(grade);
        System.out.println("Grade added successfully.");
    }

    private static void displayStudentReport() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\nReport for " + student.getName());
        System.out.println("Grades: " + student.getGrades());
        if (student.getGrades().isEmpty()) {
            System.out.println("No grades have been added yet.");
            return;
        }

        System.out.printf("Average: %.2f%n", student.getAverage());
        System.out.printf("Highest: %.2f%n", student.getHighestGrade());
        System.out.printf("Lowest : %.2f%n", student.getLowestGrade());
    }

    private static void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n================ STUDENT SUMMARY ================");
        System.out.printf("%-20s %-10s %-10s %-10s %-10s%n",
                "Student", "Subjects", "Average", "Highest", "Lowest");

        for (Student student : students) {
            if (student.getGrades().isEmpty()) {
                System.out.printf("%-20s %-10d %-10s %-10s %-10s%n",
                        student.getName(), 0, "N/A", "N/A", "N/A");
            } else {
                System.out.printf("%-20s %-10d %-10.2f %-10.2f %-10.2f%n",
                        student.getName(),
                        student.getGrades().size(),
                        student.getAverage(),
                        student.getHighestGrade(),
                        student.getLowestGrade());
            }
        }
        System.out.println("==================================================");
    }

    private static Student findStudent(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

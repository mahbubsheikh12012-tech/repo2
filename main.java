import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void displayStudent() {
        System.out.println("----------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Marks        : " + marks);
        System.out.println("Grade        : " + getGrade());
        System.out.println("Result       : " + getResult());
    }

    String getGrade() {
        if (marks >= 80) {
            return "A+";
        } else if (marks >= 70) {
            return "A";
        } else if (marks >= 60) {
            return "A-";
        } else if (marks >= 50) {
            return "B";
        } else if (marks >= 40) {
            return "C";
        } else if (marks >= 33) {
            return "D";
        } else {
            return "F";
        }
    }

    String getResult() {
        if (marks >= 33) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
}

public class Main {

    static Scanner input = new Scanner(System.in);

    static Student[] students = new Student[100];

    static int studentCount = 0;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Show Highest Marks");
            System.out.println("6. Show Passed Students");
            System.out.println("7. Show Failed Students");
            System.out.println("8. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    showAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    showHighestMarks();
                    break;

                case 6:
                    showPassedStudents();
                    break;

                case 7:
                    showFailedStudents();
                    break;

                case 8:
                    System.out.println("Program closed.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add Student
    static void addStudent() {

        if (studentCount >= students.length) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.println("\n----- Add New Student -----");

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        input.nextLine();

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Marks: ");
        double marks = input.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        students[studentCount] =
                new Student(id, name, marks);

        studentCount++;

        System.out.println("Student added successfully!");
    }

    // Show All Students
    static void showAllStudents() {

        if (studentCount == 0) {
            System.out.println("No student found!");
            return;
        }

        System.out.println("\n========== ALL STUDENTS ==========");

        for (int i = 0; i < studentCount; i++) {
            students[i].displayStudent();
        }
    }

    // Search Student
    static void searchStudent() {

        if (studentCount == 0) {
            System.out.println("No student available!");
            return;
        }

        System.out.print("Enter Student ID to search: ");
        int id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (students[i].id == id) {

                System.out.println("\nStudent Found!");

                students[i].displayStudent();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Calculate Average
    static void calculateAverage() {

        if (studentCount == 0) {
            System.out.println("No student available!");
            return;
        }

        double total = 0;

        for (int i = 0; i < studentCount; i++) {
            total = total + students[i].marks;
        }

        double average = total / studentCount;

        System.out.println("\nTotal Students : " + studentCount);
        System.out.println("Average Marks  : " + average);
    }

    // Highest Marks
    static void showHighestMarks() {

        if (studentCount == 0) {
            System.out.println("No student available!");
            return;
        }

        Student highest = students[0];

        for (int i = 1; i < studentCount; i++) {

            if (students[i].marks > highest.marks) {
                highest = students[i];
            }
        }

        System.out.println("\n===== HIGHEST MARKS =====");

        highest.displayStudent();
    }

    // Passed Students
    static void showPassedStudents() {

        if (studentCount == 0) {
            System.out.println("No student available!");
            return;
        }

        System.out.println("\n===== PASSED STUDENTS =====");

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (students[i].marks >= 33) {

                System.out.println(
                        students[i].id + " - "
                        + students[i].name + " - "
                        + students[i].marks
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No student passed.");
        }
    }

    // Failed Students
    static void showFailedStudents() {

        if (studentCount == 0) {
            System.out.println("No student available!");
            return;
        }

        System.out.println("\n===== FAILED STUDENTS =====");

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (students[i].marks < 33) {

                System.out.println(
                        students[i].id + " - "
                        + students[i].name + " - "
                        + students[i].marks
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No student failed.");
        }
    }
}
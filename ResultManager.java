import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class Student {
    private int rollNumber;
    private String studentName;
    private int[] marks;

    public Student(int rollNumber, String studentName, int[] marks) throws InvalidMarksException {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (marks == null || marks.length != 3) {
            throw new IllegalArgumentException("Marks array must contain exactly 3 values.");
        }

        this.rollNumber = rollNumber;
        this.studentName = studentName.trim();
        this.marks = new int[3];

        for (int i = 0; i < 3; i++) {
            validateMark(marks[i], i + 1);
            this.marks[i] = marks[i];
        }
    }

    private void validateMark(int mark, int subjectNo) throws InvalidMarksException {
        if (mark < 0 || mark > 100) {
            throw new InvalidMarksException(
                "Invalid marks for subject " + subjectNo + ": " + mark + ". (Allowed: 0 - 100)"
            );
        }
    }

    public double calculateAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / 3.0;
    }

    public String getResult() {
        for (int m : marks)
            if (m < 40) return "Fail";
        return "Pass";
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.print("Marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + (i < marks.length - 1 ? ", " : ""));
        }
        System.out.println();
        System.out.println("Average: " + calculateAverage());
        System.out.println("Result: " + getResult());
    }
}

public class ResultManager {

    private static final int MAX_STUDENTS = 100;
    private Student[] students = new Student[MAX_STUDENTS];
    private int studentCount = 0;
    private Scanner scanner = new Scanner(System.in);

    private int readInt() {
        while (true) {
            try {
                int val = scanner.nextInt();
                scanner.nextLine(); 
                return val;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.nextLine();
            }
        }
    }

    private int findStudent(int roll) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getRollNumber() == roll) return i;
        }
        return -1;
    }

    public void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = readInt();

        if (findStudent(roll) != -1) {
            System.out.println("Error: Student already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        int[] marks = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = readInt();
        }

        try {
            students[studentCount++] = new Student(roll, name, marks);
            System.out.println("Student added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    public void showStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = readInt();

        int index = findStudent(roll);
        if (index == -1) {
            System.out.println("Student not found.");
        } else {
            students[index].displayResult();
        }
    }

    public void mainMenu() {
        while (true) {
            System.out.println("\n===== Student Result Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Student Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showStudent();
                    break;
                case 3:
                    System.out.println("Exiting Program...");
                    return;
                default:
                    System.out.println("Invalid Choice! Try again.");
            }
        }
    }

    public static void main(String[] args) {
        new ResultManager().mainMenu();
    }
}
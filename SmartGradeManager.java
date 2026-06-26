import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 90)
             return "A";
        else if (marks >= 75)
             return "B";
        else if (marks >= 50)
             return "C";
        else 
            return "F";
    }
}

public class SmartGradeManager {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SMART GRADE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Show Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents();
                case 3 -> searchStudent();
                case 4 -> showStatistics();
                case 5 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
    static void addStudent() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        students.add(new Student(name, marks));
        System.out.println("Student added successfully!");
    }
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found!");
            return;
        }

        System.out.println("\n Student List");
        for (Student s : students) {
            System.out.println("Name: " + s.getName() +
                    " | Marks: " + s.getMarks() +
                    " | Grade: " + s.getGrade());
        }
    }
    static void searchStudent() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + s.getName() +
                        " | Marks: " + s.getMarks() +
                        " | Grade: " + s.getGrade());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }
    static void showStatistics() {
        if (students.isEmpty()) {
            System.out.println("No data available!");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        for (Student s : students) {
            total += s.getMarks();

            if (s.getMarks() > highest) highest = s.getMarks();
            if (s.getMarks() < lowest) lowest = s.getMarks();
        }

        double avg = total / students.size();

        System.out.println("\n Statistics");
        System.out.println("Average Marks: " + avg);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }
}
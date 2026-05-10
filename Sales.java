import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Student5 {
    private int id;
    private String name;
    private int age;
    private double marks;

    Student5(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Id: " + id);
        System.out.println("Student Age: " + age);
        System.out.println("Student Marks: " + marks);
        System.out.println();
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setMarks(double marks) { this.marks = marks; }
}

public class Sales {
    private static final Scanner scan = new Scanner(System.in);
    private static final ArrayList<Student5> studentList = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        System.out.println("\n\t--- Students Management System ---\n");
        do {
            System.out.print("1. Add Student\n2. View Students\n3. Update Student\n4. Delete Student\n5. Exit\nEnter your choice: ");
            choice = scan.nextInt();
            scan.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> System.out.println("Exiting the program...");
                default -> System.out.println("Invalid choice! Please try again.\n");
            }
        } while (choice != 5);
    }

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scan.nextInt();
        scan.nextLine();
        if (isDuplicateId(id)) {
            System.out.println("Student with this ID already exists.\n");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scan.nextLine();
        System.out.print("Enter student age: ");
        int age = scan.nextInt();
        System.out.print("Enter student marks: ");
        double marks = scan.nextDouble();

        studentList.add(new Student5(id, name, age, marks));
        System.out.println("Student added successfully.\n");
    }

    private static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        for (Student5 s : studentList) {
            s.displayDetails();
        }
    }

    private static void updateStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        System.out.print("Enter student ID to update: ");
        int id = scan.nextInt();
        scan.nextLine();

        Student5 s = findStudentById(id);
        if (s == null) {
            System.out.println("No student found with this ID.\n");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scan.nextLine();
        System.out.print("Enter new ID: ");
        int newId = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter new age: ");
        int age = scan.nextInt();
        System.out.print("Enter new marks: ");
        double marks = scan.nextDouble();

        s.setName(name);
        s.setId(newId);
        s.setAge(age);
        s.setMarks(marks);
        System.out.println("Student record updated successfully.\n");
    }

    private static void deleteStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        System.out.print("Enter student ID to delete: ");
        int id = scan.nextInt();

        Iterator<Student5> iterator = studentList.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Student5 s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                found = true;
                System.out.println("Student record deleted successfully.\n");
                break;
            }
        }

        if (!found) {
            System.out.println("No student found with this ID.\n");
        }
    }

    private static boolean isDuplicateId(int id) {
        return studentList.stream().anyMatch(s -> s.getId() == id);
    }

    private static Student5 findStudentById(int id) {
        for (Student5 s : studentList) {
            if (s.getId() == id) return s;
        }
        return null;
    }
}

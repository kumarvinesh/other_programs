import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

class Student3{
    int id;
    String name;
    int age;
    double marks;

    Student3(int id, String name, int age, double marks){
    this.id = id;
    this.age = age;
    this.name = name;
    this.marks = marks;
    }
    
    void displayDetails(){
        System.out.println("Student Name: " + name);
        System.out.println("Student Id: " + id);
        System.out.println("Student Age: " + age);
        System.out.println("Student Marks: " + marks);
        System.out.println();
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setMarks(double marks){
        this.marks = marks;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
     return id;
    }
   
}
public class SMS_CRUD {
   private static final Scanner scan = new Scanner(System.in);
   private static final  ArrayList<Student3> list = new ArrayList<>();
    public static void main(String[] args) {
        
        System.out.println("\n\tStudents Management System\n");
        int choice;
       do{
        System.out.print("1. Add Students\n2. View Students\n3. Update Students Record\n4. Delete Students Record\n5. Exit\nEnter your choice: ");
        choice = scan.nextInt();
        scan.nextLine(); // consume new Line
        switch (choice) {
            case 1 -> addStudent();
            case 2 -> viewStudents();
            case 3 -> updateStudent();
            case 4 -> deleteStudent();
            case 5 -> System.out.println("Exiting the program...");
            default -> System.out.println("Invalid choice! Please try again.\n");
        }
        }while(choice != 5);
        
        // scan.close();
        
        
    }
    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scan.nextInt();
        scan.nextLine(); // consume new line.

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

        list.add(new Student3(id, name, age, marks));
        System.out.println("Student added successfully.\n");
    }
    private static void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        for (Student3 s : list) {
            s.displayDetails();
        }
    }
    
    private static void updateStudent() {
        if (list.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        System.out.print("Enter student ID to update: ");
        int id = scan.nextInt();
        scan.nextLine();

        Student3 s = findStudentById(id);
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
        if (list.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        System.out.print("Are you sure you want to delete the student record (yes/no)?: ");
        String choice = scan.next();
        if (choice.equalsIgnoreCase("yes")) {
        System.out.print("Enter student ID to delete: ");
        int id = scan.nextInt();

        Iterator<Student3> iterator = list.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            Student3 s = iterator.next();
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
      
    }
    private static boolean isDuplicateId(int id) {
        return list.stream().anyMatch(s -> s.getId() == id);
    }
    
    private static Student3 findStudentById(int id) {
        for (Student3 s : list) {
            if (s.getId() == id) 
            return s;
        }
        return null;
    }
    
}

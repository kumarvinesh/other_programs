import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;
class Library2{
    int bookId;
    String bookName;
    String authorName;

    public Library2(int bookId, String bookName, String authorName){
    this.authorName = authorName;
    this.bookId = bookId;
    this.bookName = bookName;
    }

    public int getBookId(){
        return bookId;
    }
    public void setBookName(String bookName){
        this.bookName = bookName;
    }
    public void authorName(String authorName){
        this.authorName = authorName;
    }
    public void setBookId(int bookId){
     this.bookId = bookId;
    }
    void displayBooksDetails(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author name: " + authorName);
    }
}
    public class LibraryManagementSystem {
        private static final Scanner scan = new Scanner(System.in);
        private static final ArrayList<Library2> list = new ArrayList<>();
    public static void main(String[] args) {
        int choice;
        
        do{
            System.out.print("\t\nLibrary Management System\n1. Add Books\n2. View Books\n3. Update Books record\n4. Delete Books record\n5.Exit\nEnter your choice: ");
            choice = scan.nextInt();
            scan.nextLine(); // consume new line.
            switch(choice){
            case 1 -> addBooks();
            case 2 -> viewBooks();
            case 3 -> updateBookDetails();
            case 4 -> deleteBookDetails();
            case 5 -> System.out.println("Existing...");
            default -> System.out.println("Invalid choice.\n");
            }
        }while(choice != 5);
    }
    private static void addBooks(){
        System.out.print("Enter book ID: ");
        int id = scan.nextInt();
        scan.nextLine(); // consume new line.

        if (isDuplicateId(id)) {
            System.out.println("Book with this ID already exist.\n");
            return;
        }
        System.out.print("Enter book name: ");
        String bName = scan.nextLine();
        System.out.print("Enter author name: ");
        String authorName = scan.nextLine();

        list.add(new Library2(id, bName, authorName));
        System.out.println("Book added successfully.\n"); 
    }
    private static void viewBooks(){
        if (list.isEmpty()) {
            System.out.println("Library is empty.\n");
        }
        for(Library2 l : list){
           l.displayBooksDetails();
        }
    }
    private static void updateBookDetails(){
        if (list.isEmpty()) {
            System.out.println("Library is empty.\n");
            return;
        }
        System.out.print("Enter book ID to update: ");
        int id = scan.nextInt();
        scan.nextLine(); // consume new line.
        
        Library2 lb = findBookById(id);
        if (lb == null) {
            System.out.println("No book found with this ID.\n");
            return;
        }
        System.out.print("Enter new book ID: ");
        int newBookId = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter new book name: ");
        String newBookName = scan.nextLine();
        System.out.print("Enter new author name: ");
        String newAuthorName = scan.nextLine();
        lb.setBookName(newBookName);
        lb.authorName(newAuthorName);
        lb.setBookId(newBookId);
        System.out.println("Books record updated successfully.\n");
    }
    private static void deleteBookDetails(){
        if (list.isEmpty()) {
            System.out.println("Library is empty.\n");
            return;
        }
        System.out.print("Are you sure you want to delete the record(yes/no)? ");
        String ch = scan.next();
        if (ch.equalsIgnoreCase("yes")) {
        System.out.print("Enter book ID to delete: ");
        int id = scan.nextInt();

        Iterator<Library2> itr = list.iterator();
        boolean found = false;
        while (itr.hasNext()) {
            Library2 lb = itr.next();
            if (lb.getBookId() == id) {
                itr.remove();
                found = true;
                System.out.println("Record deleted successfully.\n");
                break;
            }
        }
        if (!found) {
            System.out.println("No book found with this ID.\n");
        }
    }
    }
    private static boolean isDuplicateId(int id){
        return list.stream().anyMatch(s -> s.getBookId() == id);
    }

    private static Library2 findBookById(int id) {
        for (Library2 s : list) {
            if (s.getBookId() == id) 
            return s;
        }
        return null;
    }
   
}

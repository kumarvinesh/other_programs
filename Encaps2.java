
import java.util.Scanner;

class Book {
    private String bookTitle;
    private String authorName;
    private String bookIsbn;
    private int availableCopies;
    private int totalCopies; // Store original number of copies
    private boolean isBorrowed = false; // Track if book was borrowed

    // Setter and Getter for Book Title
    void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    public String getBookTitle() {
        return bookTitle;
    }

    // Setter and Getter for Author Name
    void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    public String getAuthorName() {
        return authorName;
    }

    // Setter and Getter for ISBN
    void setBookIsbn(String bookIsbn) {
        if (bookIsbn.length() == 13) { // ISBN validation
            this.bookIsbn = bookIsbn;
        } else {
            System.out.println("Invalid ISBN! Must be 13 digits.");
        }
    }
    public String getBookIsbn() {
        return bookIsbn;
    }

    // Setter and Getter for Available Copies
    void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
        this.totalCopies = availableCopies; // Store the original count
    }
    public int getAvailableCopies() {
        return availableCopies;
    }

    // Borrow a Book
    void borrowBook(String book) {
        if (!book.equalsIgnoreCase(bookTitle)) {
            System.out.println("Sorry, this book is not available in the library.");
            return;
        }
        if (availableCopies <= 0) {
            System.out.println("Sorry, no copies left to borrow.");
            return;
        }
        availableCopies--;
        isBorrowed = true; // Mark as borrowed
        System.out.println("You have successfully borrowed: " + bookTitle + " book");
        showBookDetails();
    }

    // Return a Book (Only if it was borrowed)
    void returnBook(String book) {
        if (!book.equalsIgnoreCase(bookTitle)) {
            System.out.println("This book does not belong to our library.");
            return;
        }
        if (!isBorrowed) {
            System.out.println("You haven't borrowed this book, so you can't return it!");
            return;
        }
        if (availableCopies < totalCopies) { // Prevent exceeding total copies
            availableCopies++;
            isBorrowed = false; // Reset borrow status
            System.out.println("Thank you for returning: " + bookTitle + " book");
            showBookDetails();
        } 
    }

    void showBookDetails() {
        System.out.println("\nBook Details:");
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Author: " + authorName);
        System.out.println("Available Copies: " + availableCopies);
    }
}

public class Encaps2 {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            Book b1 = new Book();
            
            // Setting Book Details
            b1.setBookTitle("Computer Science");
            b1.setAuthorName("Richard Feynman");
            b1.setBookIsbn("9780131103627");
            b1.setAvailableCopies(5);
            
           
            
            System.out.print("1. Borrow a Book\n2. Return a Book\n3. Exit\nEnter your choice: ");
            int choice = s.nextInt();
            s.nextLine(); // Consume newline
            
            System.out.print("Enter book name: ");
            String bk = s.nextLine();
            
            switch(choice){
                case 1 -> b1.borrowBook(bk);
                case 2 -> b1.returnBook(bk);
                default -> System.out.println("have a great day");
            }}
        
    }
}


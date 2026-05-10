// Book class (Represents individual books)
class Book4 {
    private String title;
    private String author;

    public Book4(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayBookInfo() {
        System.out.println("Title: " + title + " | Author: " + author);
    }
}

// Library class (Has-a Relationship with Book)
class Library {
    private Book4[] books;  // Array of Book objects
    private int bookCount;

    public Library(int capacity) { 
        books = new Book4[capacity]; // Initialize array with given capacity
        bookCount = 0;
    }

    public void addBook(Book4 book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }

    public void displayBooks() {
        if (bookCount == 0) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\nLibrary Books:");
        for (int i = 0; i < bookCount; i++) {
            books[i].displayBookInfo();
        }
    }
}

// Main class to test the Library system
public class oopExercise5 {
    public static void main(String[] args) {
        Library library = new Library(5); // Create a library with space for 5 books

        // Creating books
        Book4 book1 = new Book4("The Catcher in the Rye", "J.D. Salinger");
        Book4 book2 = new Book4("To Kill a Mockingbird", "Harper Lee");
        Book4 book3 = new Book4("1984", "George Orwell");

        // Adding books to the library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display all books in the library
        library.displayBooks();
    }
}

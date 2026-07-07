package library;

public class Book {

    String title;
    String author;
    String isbn;
    boolean isBorrowed;

    // Constructor
    public Book(String title, String author,
                String isbn, boolean isBorrowed) {

        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = isBorrowed;
    }

    // Borrow method
    public void borrowBook() {

        isBorrowed = true;

        System.out.println(title + " is borrowed");
    }

    // Return method
    public void returnBook() {

        isBorrowed = false;

        System.out.println(title + " is returned");
    }
}
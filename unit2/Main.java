import library.Book;

public class Main {

    public static void main(String[] args) {

        Book b1 = new Book(
                "Java",
                "James Gosling",
                "101",
                false);

        Book b2 = new Book(
                "Python",
                "Guido",
                "102",
                false);

        b1.borrowBook();

        b1.returnBook();

        b2.borrowBook();
    }
}
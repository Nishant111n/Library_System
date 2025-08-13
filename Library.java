import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added.");
    }

    void showBooks() {
        for (Book b : books) {
            System.out.println(b.id + " - " + b.title + " - " + (b.isIssued ? "Issued" : "Available"));
        }
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued.");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book returned.");
                return;
            }
        }
        System.out.println("Invalid book ID.");
    }
}
 

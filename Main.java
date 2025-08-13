import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book\n2. Show Books\n3. Issue Book\n4. Return Book\n5. Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Title: ");
                String title = sc.nextLine();
                lib.addBook(new Book(id, title));
            }
            else if (ch == 2) {
                lib.showBooks();
            }
            else if (ch == 3) {
                System.out.print("Enter Book ID to issue: ");
                int id = sc.nextInt();
                lib.issueBook(id);
            }
            else if (ch == 4) {
                System.out.print("Enter Book ID to return: ");
                int id = sc.nextInt();
                lib.returnBook(id);
            }
            else if (ch == 5) {
                break;
            }
        }
        sc.close();
    }
}
 
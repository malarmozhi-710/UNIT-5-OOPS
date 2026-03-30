import java.util.ArrayList;
import java.util.Scanner;

// Book Class (Encapsulation)
class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println("✅ Book issued successfully!");
        } else {
            System.out.println("❌ Book already issued.");
        }
    }

    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("✅ Book returned successfully!");
        } else {
            System.out.println("❌ Book was not issued.");
        }
    }
}

// Library Class (Composition: Library HAS Books)
class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void showBooks() {
        System.out.println("\n📚 Available Books:");
        for (Book b : books) {
            System.out.println("Title: " + b.getTitle() +
                               " | Author: " + b.getAuthor() +
                               " | Issued: " + b.isIssued());
        }
    }

    public Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }
}

// Main Class
public class library{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Adding books
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Python Guide", "Guido van Rossum"));
        library.addBook(new Book("C Programming", "Dennis Ritchie"));

        int choice;

        do {
            System.out.println("\n📌 Library Menu");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    library.showBooks();
                    break;

                case 2:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = sc.nextLine();
                    Book book1 = library.findBook(issueTitle);
                    if (book1 != null) {
                        book1.issueBook();
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    Book book2 = library.findBook(returnTitle);
                    if (book2 != null) {
                        book2.returnBook();
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;

                case 4:
                    System.out.println("👋 Exiting...");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
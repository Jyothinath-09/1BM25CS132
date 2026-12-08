import java.util.ArrayList;
import java.util.List;

class Book {
    private static int totalBooksCreated = 0;

    private final int bookId;
    private final String title;
    private final String author;
    private final double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooksCreated++;
    }

    public static int getTotalBooksCreated() {
        return totalBooksCreated;
    }

    public void displayBookInfo() {
        System.out.printf("Book ID: %d | Title: \"%s\" | Author: %s | Price: Rs. %.2f%n",
                bookId, title, author, price);
    }

    // Overloaded search #1: by Book ID
    public boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search #2: by Title
    public boolean search(String titleQuery) {
        return this.title.equalsIgnoreCase(titleQuery);
    }

    // Returns the costlier Book between this and another Book
    public Book getCostlierBook(Book other) {
        if (other == null) {
            return this;
        }
        return this.price >= other.price ? this : other;
    }
}

public class BookStoreDemo {
    private static void searchByIdAcrossCatalog(List<Book> catalog, int id) {
        for (Book b : catalog) {
            if (b.search(id)) {
                System.out.print("Search by ID (" + id + ") -> Found: ");
                b.displayBookInfo();
                return;
            }
        }
        System.out.println("Search by ID (" + id + ") -> Not found.");
    }

    private static void searchByTitleAcrossCatalog(List<Book> catalog, String title) {
        for (Book b : catalog) {
            if (b.search(title)) {
                System.out.print("Search by Title (\"" + title + "\") -> Found: ");
                b.displayBookInfo();
                return;
            }
        }
        System.out.println("Search by Title (\"" + title + "\") -> Not found.");
    }

    public static void main(String[] args) {
        List<Book> catalog = new ArrayList<>();

        Book b1 = new Book(101, "Effective Java", "Joshua Bloch", 650.00);
        Book b2 = new Book(102, "Clean Code", "Robert C. Martin", 580.00);
        Book b3 = new Book(103, "Design Patterns", "Gamma et al.", 890.00);

        catalog.add(b1);
        catalog.add(b2);
        catalog.add(b3);

        System.out.println("=== All Books ===");
        for (Book b : catalog) {
            b.displayBookInfo();
        }

        System.out.println("\nTotal Book objects created: " + Book.getTotalBooksCreated());

        System.out.println("\n=== Overloaded Search Operations ===");
        searchByIdAcrossCatalog(catalog, 102);
        searchByTitleAcrossCatalog(catalog, "effective java");
        searchByTitleAcrossCatalog(catalog, "Operating Systems");

        System.out.println("\n=== Costlier Book Comparison ===");
        Book costlier1 = b1.getCostlierBook(b2);
        System.out.print("Comparing Book 101 and Book 102 -> Costlier: ");
        costlier1.displayBookInfo();

        Book costlier2 = b1.getCostlierBook(b3);
        System.out.print("Comparing Book 101 and Book 103 -> Costlier: ");
        costlier2.displayBookInfo();
    }
}

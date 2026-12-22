
class LibraryItem {
    int id;
    String title;
    int year;

    static int totalItems = 0;

    LibraryItem() {
        totalItems++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
    }

    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
    }

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Late Fee: " + lateFee(5));
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        if (isRestricted)
            return 0;

        return super.lateFee(days);
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        if (isRestricted)
            System.out.println("Cannot be borrowed");
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {
        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
        System.out.println("Late Fee: " + lateFee(5));
    }
}

public class Q10 {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book(101, "Java", 2024, "James", 500),

            new ReferenceBook(102, "Python", 2025,
                              "John", 600, 2, true),

            new Magazine(103, "Tech Today", 2026,
                         10, "ABC Publishers"),

            new Book()
        };

        for (LibraryItem item : items) {
            System.out.println("\nLibrary Item:");
            item.display();

            if (!(item instanceof ReferenceBook)) {
                System.out.println("5-Day Late Fee: "
                                   + item.lateFee(5));
            }
        }

        System.out.println("\nTotal Items Created: "
                           + LibraryItem.totalItems);
    }
}

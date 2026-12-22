
class LibraryFine {

    String title;
    String author;

    LibraryFine() {
        this("Unknown", "Unknown");
    }

    LibraryFine(String title) {
        this(title, "Unknown");
    }

    LibraryFine(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println(title + " by " + author);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(LibraryFine b) {
        System.out.println(name + " borrowed " + b.title);
    }

    void borrow(LibraryFine b, int days) {
        System.out.println(name + " borrowed " +
                b.title + " for " + days + " days");
    }

    void borrow(LibraryFine... books) {
        System.out.println(name + " borrowed multiple books");

        for (LibraryFine b : books)
            System.out.println(b.title);
    }

    long calculateFine(int days) {
        return Math.max(0, days - 7) * 200L;
    }

    long calculateFine(long milliseconds) {
        long days = milliseconds / (24L * 60 * 60 * 1000);
        return calculateFine((int) days);
    }

    long calculateFine(int days, boolean isPremiumMember) {

        long fine = calculateFine(days);

        return isPremiumMember ? fine / 2 : fine;
    }

    public static void main(String[] args) {

        LibraryFine b1 = new LibraryFine("Java", "James");
        LibraryFine b2 = new LibraryFine("Python");
        LibraryFine b3 = new LibraryFine();

        Member m = new Member("Arun");

        m.borrow(b1);
        m.borrow(b2, 10);

        // Multiple books: varargs overload.
        m.borrow(b1, b2, b3);

        // Widening: int days to long milliseconds is NOT automatic
        // in this call; this explicitly supplies a long duration.
        long milliseconds = 10L * 24 * 60 * 60 * 1000;

        System.out.println("Fine: Rs. " + m.calculateFine(10));
        System.out.println("Fine with milliseconds: Rs. " +
                m.calculateFine(milliseconds));

        System.out.println("Premium fine: Rs. " +
                m.calculateFine(10, true));

        // borrow(null) is ambiguous between Book and Book[] varargs.
        // Use borrow((Book) null) to select borrow(Book).
    }
}


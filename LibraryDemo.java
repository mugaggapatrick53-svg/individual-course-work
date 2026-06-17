public class LibraryDemo {
    public static void main(String[] args) {

        // Create library
        Library library = new Library();

        // Create books
        Book book1 = new Book("001", "Java Basics", "James Gosling");
        Book book2 = new Book("002", "Data Structures", "Mark Allen");
        Book book3 = new Book("003", "Database Systems", "Elmasri");

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Create members
        Member member1 = new Member("M01", "Alice");
        Member member2 = new Member("M02", "Bob");

        // Register members
        library.registerMember(member1);
        library.registerMember(member2);

        // Print initial state
        System.out.println("=== LIBRARY BEFORE OPERATIONS ===");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(member1);
        System.out.println(member2);

        // Lend book to Alice
        library.lendBook("Java Basics",
                member1,
                "17/06/2026",
                "01/07/2026");

        // Attempt to lend the same book to Bob (should be rejected)
        library.lendBook("Java Basics",
                member2,
                "17/06/2026",
                "01/07/2026");

        // Lend another book to Bob
        library.lendBook("Data Structures",
                member2,
                "17/06/2026",
                "01/07/2026");

        // Return book from Alice
        library.returnBook("Java Basics", member1);

        // Lend it again to Bob
        library.lendBook("Java Basics",
                member2,
                "18/06/2026",
                "02/07/2026");

        // Print final state
        System.out.println("\n=== LIBRARY AFTER OPERATIONS ===");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(member1);
        System.out.println(member2);
    }
}
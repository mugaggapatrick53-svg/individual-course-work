import java.util.*;
import java.time.LocalDate;

public class LibrarySystem {

    // ================= BOOK =================
    static class Book {
        String isbn;
        String title;
        String author;
        boolean available = true;

        Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
        }

        public String toString() {
            return isbn + " | " + title + " | " + author + " | " +
                   (available ? "Available" : "On Loan");
        }
    }

    // ================= MEMBER =================
    static class Member {
        String id;
        String name;
        List<Loan> loans = new ArrayList<>();

        Member(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String toString() {
            return id + " | " + name + " | Loans: " + loans.size();
        }
    }

    // ================= LOAN =================
    static class Loan {
        Member member;
        Book book;
        LocalDate borrowDate;
        LocalDate dueDate;

        Loan(Member member, Book book) {
            this.member = member;
            this.book = book;
            this.borrowDate = LocalDate.now();
            this.dueDate = borrowDate.plusDays(14);
        }

        public String toString() {
            return book.title + " borrowed by " + member.name +
                   " | Due: " + dueDate;
        }
    }

    // ================= LIBRARY =================
    static class Library {
        List<Book> books = new ArrayList<>();
        List<Member> members = new ArrayList<>();
        List<Loan> loans = new ArrayList<>();

        // Add book
        void addBook(Book b) {
            books.add(b);
        }

        // Register member
        void addMember(Member m) {
            members.add(m);
        }

        // Search book by title
        Book searchBook(String title) {
            for (Book b : books) {
                if (b.title.equalsIgnoreCase(title)) {
                    return b;
                }
            }
            return null;
        }

        // Lend book
        String lendBook(String isbn, String memberId) {

            Book book = null;
            Member member = null;

            for (Book b : books)
                if (b.isbn.equals(isbn)) book = b;

            for (Member m : members)
                if (m.id.equals(memberId)) member = m;

            if (book == null || member == null)
                return "Book or Member not found.";

            if (!book.available)
                return "Book already on loan.";

            Loan loan = new Loan(member, book);
            loans.add(loan);
            member.loans.add(loan);
            book.available = false;

            return "Book successfully loaned.";
        }

        // Return book
        String returnBook(String isbn) {

            for (Loan l : new ArrayList<>(loans)) {
                if (l.book.isbn.equals(isbn)) {

                    l.book.available = true;
                    l.member.loans.remove(l);
                    loans.remove(l);

                    return "Book returned successfully.";
                }
            }
            return "Loan not found.";
        }

        // Display books
        void showBooks() {
            for (Book b : books) {
                System.out.println(b);
            }
        }

        // Display members
        void showMembers() {
            for (Member m : members) {
                System.out.println(m);
            }
        }
    }

    // ================= MAIN MENU =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n===== LIBRARY SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Lend Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Show Books");
            System.out.println("7. Show Members");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    lib.addBook(new Book(isbn, title, author));
                    System.out.println("Book added.");
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    lib.addMember(new Member(id, name));
                    System.out.println("Member added.");
                    break;

                case 3:
                    System.out.print("ISBN: ");
                    String lendIsbn = sc.nextLine();
                    System.out.print("Member ID: ");
                    String lendId = sc.nextLine();

                    System.out.println(lib.lendBook(lendIsbn, lendId));
                    break;

                case 4:
                    System.out.print("ISBN: ");
                    String returnIsbn = sc.nextLine();

                    System.out.println(lib.returnBook(returnIsbn));
                    break;

                case 5:
                    System.out.print("Title: ");
                    String search = sc.nextLine();

                    Book b = lib.searchBook(search);
                    System.out.println(b != null ? b : "Not found.");
                    break;

                case 6:
                    lib.showBooks();
                    break;

                case 7:
                    lib.showMembers();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

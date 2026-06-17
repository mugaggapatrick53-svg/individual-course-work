import java.util.ArrayList;

// Book Class
class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    // Overloaded Constructor 2
    public Book(String isbn, String title, String author, boolean available) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book: " + title + " by " + author +
               " (Available: " + available + ")";
    }
}

// Loan Class
class Loan {
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;

    public Loan(Member member, Book book, String borrowDate, String dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Book getBook() {
        return book;
    }

    @Override
    public String toString() {
        return "Loan: " + book.getTitle() +
               ", Borrowed: " + borrowDate +
               ", Due: " + dueDate;
    }
}

// Member Class
class Member {
    private String memberId;
    private String name;
    private ArrayList<Loan> loans;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        loans = new ArrayList<>();
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }

    @Override
    public String toString() {
        return "Member: " + name +
               " | Active Loans: " + loans.size();
    }
}

// Library Class
class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void lendBook(String title, Member member,
                         String borrowDate, String dueDate) {

        Book book = searchBookByTitle(title);

        if (book != null && book.isAvailable()) {
            Loan loan = new Loan(member, book, borrowDate, dueDate);
            member.addLoan(loan);
            book.setAvailable(false);
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book unavailable.");
        }
    }

    public void returnBook(String title, Member member) {
        for (Loan loan : member.getLoans()) {
            if (loan.getBook().getTitle().equalsIgnoreCase(title)) {
                loan.getBook().setAvailable(true);
                member.getLoans().remove(loan);
                System.out.println("Book returned successfully.");
                return;
            }
        }
    }

    @Override
    public String toString() {
        return "Library has " + books.size() +
               " books and " + members.size() + " members.";
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("001", "Java Basics", "James");
        Book b2 = new Book("002", "OOP Concepts", "John");

        Member m1 = new Member("M01", "Alice");

        library.addBook(b1);
        library.addBook(b2);
        library.registerMember(m1);

        System.out.println(library);

        library.lendBook("Java Basics", m1,
                "17/06/2026", "01/07/2026");

        System.out.println(m1);
        System.out.println(b1);

        library.returnBook("Java Basics", m1);

        System.out.println(b1);
    }
}
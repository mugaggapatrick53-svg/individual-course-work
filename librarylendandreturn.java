// Lend a book to a member
public void lendBook(String title, Member member,
                     String borrowDate, String dueDate) {

    Book book = searchBookByTitle(title);

    if (book == null) {
        System.out.println("Book not found.");
        return;
    }

    // Enforce the rule: one active loan per book
    if (!book.isAvailable()) {
        System.out.println("Loan rejected: Book is already on loan.");
        return;
    }

    Loan loan = new Loan(member, book, borrowDate, dueDate);
    member.addLoan(loan);
    book.setAvailable(false);

    System.out.println("Book lent successfully.");
}

// Return a book
public void returnBook(String title, Member member) {

    for (int i = 0; i < member.getLoans().size(); i++) {

        Loan loan = member.getLoans().get(i);

        if (loan.getBook().getTitle().equalsIgnoreCase(title)) {

            // Make the book available again
            loan.getBook().setAvailable(true);

            // Remove the loan from the member's active loans
            member.getLoans().remove(i);

            System.out.println("Book returned successfully.");
            return;
        }
    }

    System.out.println("No active loan found for this book.");
}
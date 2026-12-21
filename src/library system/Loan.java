package librarysystem;

public class Loan {
    private String bookTitle;
    private String memberName;
    private int daysBorrowed;
    private boolean returned;
    private double fine;

    private static int totalLoans = 0;

    public Loan() {
        this("Unknown book", "Unknown member", 0, false, 0.0);
    }

    public Loan(String bookTitle, String memberName, int daysBorrowed,
                boolean returned, double fine) {
        this.setBookTitle(bookTitle);
        this.setMemberName(memberName);
        this.setDaysBorrowed(daysBorrowed);
        this.setReturned(returned);
        this.setFine(fine);
        totalLoans++;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        if (bookTitle != null && !bookTitle.trim().isEmpty()) {
            this.bookTitle = bookTitle;
        } else {
            this.bookTitle = "Unknown book";
        }
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        if (memberName != null && !memberName.trim().isEmpty()) {
            this.memberName = memberName;
        } else {
            this.memberName = "Unknown member";
        }
    }

    public int getDaysBorrowed() {
        return daysBorrowed;
    }

    public void setDaysBorrowed(int daysBorrowed) {
        if (daysBorrowed >= 0) {
            this.daysBorrowed = daysBorrowed;
        } else {
            this.daysBorrowed = 0;
        }
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        if (fine >= 0) {
            this.fine = fine;
        } else {
            this.fine = 0.0;
        }
    }

    // Returns information based on this loan's attributes.
    public String getLoanInfo() {
        return "Book: " + bookTitle
                + "\nMember: " + memberName
                + "\nDays borrowed: " + daysBorrowed
                + "\nReturned: " + (returned ? "Yes" : "No")
                + "\nFine: $" + String.format("%.2f", fine);
    }

    // Changes the loan state and calculates a late-return fine.
    public void returnBook() {
        if (!returned) {
            returned = true;

            if (daysBorrowed > 14) {
                fine = (daysBorrowed - 14) * 0.50;
            }

            System.out.println(bookTitle + " was returned. Fine: $"
                    + String.format("%.2f", fine));
        } else {
            System.out.println("This book has already been returned.");
        }
    }

    public static int getTotalLoans() {
        return totalLoans;
    }
}

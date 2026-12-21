package librarysystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        // Get information for one Book object from the user.
        System.out.print("Enter a book title: ");
        String inputTitle = scanner.nextLine();

        System.out.print("Enter the author: ");
        String inputAuthor = scanner.nextLine();

        System.out.print("Enter the number of pages: ");
        int inputPages = readPositiveInt(scanner);

        Book book1 = new Book(inputTitle, inputAuthor, inputPages, true);

        // Demonstrate both constructors and create multiple objects.
        Book book2 = new Book();
        book2.setTitle("The Hobbit");
        book2.setAuthor("J.R.R. Tolkien");
        book2.setPages(310);
        book2.setAvailable(true);

        Book book3 = new Book("Clean Code", "Robert C. Martin", 464, true);

        System.out.println("\n--- Book details ---");
        System.out.println(book1.getDescription());

        System.out.println("\nBook 2 before modification:");
        System.out.println(book2.getDescription());

        // Demonstrate getters and setters.
        book2.setPages(320);
        System.out.println("\nBook 2 after changing its page count:");
        System.out.println(book2.getDescription());
        System.out.println("Updated page count using getter: " + book2.getPages());

        // Array of at least three objects of the same class.
        Book[] books = {book1, book2, book3};

        System.out.println("\n--- All books in the library ---");
        for (int i = 0; i < books.length; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            System.out.println(books[i].getDescription());
        }

        System.out.println("\n--- Borrowing a book ---");
        book1.borrowBook();
        System.out.println("Book availability after borrowing: "
                + book1.isAvailable());

        // Demonstrate Member constructors, getters, setters and methods.
        Member member1 = new Member("Alex", 101, "alex@example.com", true);
        Member member2 = new Member();
        member2.setName("Maria");
        member2.setMemberId(102);
        member2.setEmail("maria@example.com");

        System.out.println("\n--- Member profile ---");
        System.out.println(member1.getProfile());

        System.out.println("\nMember status before modification: "
                + member2.isActive());
        member2.deactivate();
        System.out.println("Member status after modification: "
                + member2.isActive());

        // Demonstrate Loan constructors and methods.
        Loan loan1 = new Loan(book1.getTitle(), member1.getName(),
                18, false, 0.0);
        Loan loan2 = new Loan();

        System.out.println("\n--- Loan information before return ---");
        System.out.println(loan1.getLoanInfo());

        loan1.returnBook();

        System.out.println("\n--- Loan information after return ---");
        System.out.println(loan1.getLoanInfo());

        System.out.println("\n--- Default loan object ---");
        System.out.println(loan2.getLoanInfo());

        // Demonstrate static methods using class names.
        System.out.println("\n--- Statistics ---");
        System.out.println("Total books created: " + Book.getTotalBooks());
        System.out.println("Total members created: " + Member.getTotalMembers());
        System.out.println("Total loans created: " + Loan.getTotalLoans());

        scanner.close();
        System.out.println("\nProgram finished successfully.");
    }

    // Reads a positive integer and prevents invalid page counts.
    private static int readPositiveInt(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();

                if (value > 0) {
                    return value;
                }
            } else {
                scanner.nextLine();
            }

            System.out.print("Please enter a positive whole number: ");
        }
    }
}

package librarysystem;

public class Book {
    private String title;
    private String author;
    private int pages;
    private boolean available;

    private static int totalBooks = 0;

    public Book() {
        this("Unknown title", "Unknown author", 1, true);
    }

    public Book(String title, String author, int pages, boolean available) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setPages(pages);
        this.setAvailable(available);
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            this.title = "Unknown title";
        }
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        } else {
            this.author = "Unknown author";
        }
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            this.pages = 1;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Returns information based on this book's attributes.
    public String getDescription() {
        return "Title: " + title
                + "\nAuthor: " + author
                + "\nPages: " + pages
                + "\nAvailable: " + (available ? "Yes" : "No");
    }

    // Changes the state of the book.
    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("\"" + title + "\" has been borrowed.");
        } else {
            System.out.println("\"" + title + "\" is not available.");
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}

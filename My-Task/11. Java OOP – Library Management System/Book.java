public class Book extends LibraryItem implements Borrowable {
    // Private fields enforce encapsulation
    private int bookId;
    private String title;
    private String author;
    private double price;
    private boolean isBorrowed;

    // No-arg constructor so "new Book()" works cleanly for polymorphism
    public Book() {
        this.bookId = 0;
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 0.0;
        this.isBorrowed = false;
    }

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isBorrowed = false;
    }

    // Getters and setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }

    // Overridden abstract method from LibraryItem
    @Override
    public void displayInfo() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Price   : " + price);
        System.out.println("Status  : " + (isBorrowed ? "Borrowed" : "Available"));
    }

    // Borrowable interface methods
    @Override
    public void borrowItem() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Book \"" + title + "\" has been borrowed.");
        } else {
            System.out.println("Book \"" + title + "\" is already borrowed.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Book \"" + title + "\" has been returned.");
        } else {
            System.out.println("Book \"" + title + "\" was not borrowed.");
        }
    }
}
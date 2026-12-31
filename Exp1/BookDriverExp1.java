package ExperimentsJava;

public class Exp1 {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.display();

        Book b2 = new Book("Wings of Fire");
        b2.display();

        Book b3 = new Book("The Guide", "R. K. Narayan");
        b3.display();

        Book b4 = new Book("Effective Java", "Joshua Bloch", 650.0, 416);
        System.out.println("Four-parameter constructor called");
        b4.display();

        Book b5 = new Book(b4);
        b5.display();
    }
}

class Book {
    private String title;
    private String author;
    private double price;
    private int pages;

    // 1. Default constructor
    public Book() {
        this("Untitled", "Unknown", 0.0, 0);
        System.out.println("Default constructor called");
    }

    // 2. Overloaded: title only
    public Book(String title) {
        this(title, "Unknown", 0.0, 0);
        System.out.println("One-parameter constructor called");
    }

    // 3. Overloaded: title and author
    public Book(String title, String author) {
        this(title, author, 0.0, 0);
        System.out.println("Two-parameter constructor called");
    }

    // 4. Parameterised: all fields (the others chain to this one)
    public Book(String title, String author, double price, int pages) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
    }

    // 5. Copy constructor
    public Book(Book other) {
        this(other.title, other.author, other.price, other.pages);
        System.out.println("Copy constructor called");
    }

    public void display() {
        System.out.printf("Title: %s | Author: %s | Price: Rs. %.2f | Pages: %d%n%n",
                title, author, price, pages);
    }
}


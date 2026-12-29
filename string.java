class Book {
    String title;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2. Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // 3. Overloaded Constructor (Two Parameters)
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // Display Book Details
    void display() {
        System.out.println("Book Title  : " + title);
        System.out.println("Author      : " + author);
        System.out.println("Price       : " + price);
        System.out.println("-------------------------");
    }
}

// Driver Class
 class BookDemo {
    public static void main(String[] args) {

        // Object using Default Constructor
        Book b1 = new Book();

        // Object using Parameterized Constructor
        Book b2 = new Book("Java Programming", "James Gosling", 750.0);

        // Object using Overloaded Constructor
        Book b3 = new Book("Python Programming", "Guido van Rossum");

        // Display all objects
        System.out.println("BOOK DETAILS");
        System.out.println("=========================");

        b1.display();
        b2.display();
        b3.display();
    }
}


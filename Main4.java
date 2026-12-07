class Book {
    int bookId;
    String title;
    boolean available = true;

    Book(int id, String title) {
        this.bookId = id;
        this.title = title;
    }
}

class Member {
    int memberId;
    String name;

    Member(int id, String name) {
        this.memberId = id;
        this.name = name;
    }

    void borrowBook(Book book) {
        if (book.available) {
            book.available = false;
            System.out.println(name + " borrowed " + book.title);
        } else {
            System.out.println("Book is already issued");
        }
    }

    void returnBook(Book book) {
        if (!book.available) {
            book.available = true;
            System.out.println(name + " returned " + book.title);
        } else {
            System.out.println("Book was not issued");
        }
    }
}

class Library {
    void displayBook(Book book) {
        System.out.println("Book ID: " + book.bookId);
        System.out.println("Title: " + book.title);
        System.out.println("Available: " + book.available);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming");
        Book b2 = new Book(102, "Python Programming");

        Member m1 = new Member(1, "Priya");
        Library library = new Library();

        m1.borrowBook(b1);
        m1.borrowBook(b1);

        library.displayBook(b1);

        m1.returnBook(b1);

        library.displayBook(b1);
    }
}

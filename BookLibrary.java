class Library {
    String[] books;
    int numberOfBooks;

    // constructor
    Library() {
        this.books = new String[100];
        this.numberOfBooks = 0;
    }

    // method to add a book
    void addBook(String book) {
        this.books[numberOfBooks] = book;
        numberOfBooks++;
        System.out.println(book + " has been added!");
    }

    // method to show available books
    void showAvailableBooks() {
        System.out.println("Available books are:");
        for (int i = 0; i < numberOfBooks; i++) {
            if (books[i] != null) { 
                System.out.println("* " + books[i]);
            }
        }
    }

    // method to issue a book
    void issueBook(String book) {
        for (int i = 0; i < numberOfBooks; i++) {
            if (this.books[i] != null && this.books[i].equals(book)) {
                System.out.println(book + " has been issued!");
                this.books[i] = null;
                return;
            }
        }
        System.out.println("This book does not exist.");
    }

    // method to return a book
    void returnBook(String book) {
        addBook(book); 
    }
}

public class BookLibrary {
    public static void main(String[] args) {
        Library centralLibrary = new Library();

        centralLibrary.addBook("Harry Potter");
        centralLibrary.addBook("Rich Dad Poor Dad");
        centralLibrary.addBook("Home Alone");
        centralLibrary.addBook("Happy");
        centralLibrary.showAvailableBooks();
        centralLibrary.issueBook("Harry Potter");
        centralLibrary.showAvailableBooks();
        centralLibrary.returnBook("Harry Potter");
        centralLibrary.showAvailableBooks();
    }
}
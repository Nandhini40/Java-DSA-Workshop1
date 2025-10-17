//library management system

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Book{
    String title;
    String author;
    String isbn;
    boolean isBorrowed;
    //constructor
    public Book(String title,String author,String isbn){
        this.title=title;
        this.author = author;
        this.isbn=isbn;
        this.isBorrowed = false;

    }
    //method
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getIsbn(){
        return isbn;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }
    public void setBorrowed(boolean borrowed){
        isBorrowed = borrowed;
    }
    public String toString(){
        return "Title: " + title + " , Author:" + author + ", ISBN: " + isbn +" , Borreowd: " + isBorrowed;
    }
}
public class LibraryManagementSystem{
    private List<Book>books;
    private Scanner scanner;
    public LibraryManagementSystem(){
    books = new ArrayList<>();
    scanner = new Scanner(System.in);
    books.add(new Book ("richdadpoordad","nandhini","9585-8686690"));
    books.add(new Book ("harrypotter","jkrowling","9564-86883790"));
    books.add(new Book ("homealone","jake","7365-86898663"));
    books.add(new Book ("atomic habit","stephen","9634-9876543"));
    }
    //CRUD operation
    public void addBook(){
        System.out.println("enter title: ");
        String title = scanner.nextLine();
        System.out.println("author name: ");
        String author = scanner.nextLine();
        System.out.println("enter ISBN");
        String isbn = scanner.nextLine();
        Book newBook = new Book(title,author,isbn);
        books.add(newBook);
        System.out.println("Book added successfully!!!");


    }
    public void viewAllBooks(){
        if(books.isEmpty()){
            System.out.println("no book in the library");
            return;
        }
    System.out.println("\n all Book--");
    for(Book book: books){
        System.out.println(book);
    }
    }

    public void updateBookStatus(){
        System.out.println("enter ISBN of the book update:");
        String isbn = scanner.nextLine();
        int index = findBookByisbn(isbn);
        if(index != -1){
            Book book = books.get(index);
            System.out.println("Is the book borrowed? (true/false)");
            boolean borrowed = Boolean.parseBoolean(isbn);
            book.setBorrowed(borrowed);
            System.out.println("Book status update");
        }else{
            System.out.println("Book not found!!");

        }
    }
    public void deleteBook(){
        System.out.println("enter ISBN of the book to delet:");
        String isbn = scanner.nextLine();
        Iterator<Book>iterator = books.iterator();
        boolean found = false;
        while(iterator.hasNext()){
            Book book = iterator.next();
            if(book.getIsbn().equals(isbn)){
                iterator.remove();
                found = true;
                System.out.println("Book deleted successfully!");
                break;

            }
            if(!found){
                System.out.println("Book not found!!");


            }
            
        }
    }
    //sorting
    public void sortbooksByTitle(){
        Collections.sort(books,Comparator.comparing(Book::getTitle));
        System.out.println("Books sorted by title");
        viewAllBooks();
    }
    public void sortBookByAuthor(){
        Collections.sort(books,Comparator.comparing(Book::getAuthor));
       System.out.println("books sorted by author");
       viewAllBooks();
    }
    public void searchBookByIsbn(){
        System.out.println("enter ISBN to search:");
        String isbnToSearch = scanner.nextLine();
        Collections.sort(books,Comparator.comparing(Book::getIsbn));
        Book dummyBook=new Book(" ", " ", isbnToSearch);
        int index = Collections.binarySearch(books, dummyBook,Comparator.comparing(Book::getIsbn));
        if(index >= 0){
            System.out.println("Book found" + books.get(index));
        }else{
            System.out.println("Book not found");
        }
    }
    private int findBookByisbn(String isbn){
        for(int i = 0; i < books.size();i++){
            if(books.get(i).getIsbn().equals(isbn)){
                return i;
            }


        }
        return -1;
        
    }
    public void displayMenu(){
        System.out.println("\n Library management System---");
        System.out.println("1.Add Book ");
        System.out.println("2.view all Book");
        System.out.println("3.update book satus(Borrowed/Returened)");
        System.out.println("4.Delete book");
        System.out.println("5.sort books by Title");
        System.out.println("6.sort book by Author");
        System.out.println("7.search books by ISBN");
        System.out.println("8.Exit");
        System.out.println("Enter your choice:");
    }

    public static void main(String[] args) {
        LibraryManagementSystem library = new LibraryManagementSystem();
        int choice;
        do { 
            library.displayMenu();
            choice = Integer.parseInt(library.scanner.nextLine());
            switch(choice){
                case 1:
                library.addBook();
                break;
                case 2:
                library.viewAllBooks();
                break;
                case 3:
                library.updateBookStatus();
                break;
                case 4:
                library.deleteBook();
                break;
                case 5:
                library.sortbooksByTitle();
                break;
                case 6:
                library.sortBookByAuthor();
                break;
                case 7:
                library.searchBookByIsbn();
                break;
                case 8:
                System.out.println("Exit the Library System!! Goodbyee");
                break;
                default:
                System.out.println("invalid choice please try again");
            }
        } while (choice != 8);
        library.scanner.close();

        
    }

    
}
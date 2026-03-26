package encapsulation.module3;

import java.util.ArrayList;
import java.util.List;

public class LibraryManagement {

    private List<Book> libraryList;

    public LibraryManagement() {
        this.libraryList = new ArrayList<>();
    }

    public void addBook(Book book) {
        if(libraryList.contains(book)) {
            System.out.println("This book is already exists!");
            System.out.println("-------------------------------------");
            return;
        }
        libraryList.add(book);
        System.out.println("Book was added successfully!");
        System.out.println("-----------------------------------------");
    }

    public void removeBook(String bookID) {
        for(Book book : libraryList) {
            if(book.getBookID().equals(bookID)) {
                libraryList.remove(book);
                System.out.println("Book was removed successfully!");
                System.out.println("---------------------------------------");
                return;
            }
        }
        System.out.println("This " + bookID + " was not exist in library");
        System.out.println("-----------------------------------------------");
    }

    public void viewBook(String bookID) {
        for(Book book : libraryList) {
            if (book.getBookID().equals(bookID)) {
                System.out.println("Book ID: " + book.getBookID());
                System.out.println("Book Name: " + book.getBookName());
                System.out.println("Book Author Name: " + book.getAuthorName());
                return;
            }
        }
        System.out.println("This " + bookID + " was not exists in library");
        System.out.println("------------------------------------------------");
    }

    public void viewAllBooks() {
        for(Book book : libraryList) {
            viewBook(book.getBookID());
        }
    }

}

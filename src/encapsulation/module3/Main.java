package encapsulation.module3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try(Scanner scanner = new Scanner(System.in)) {

            boolean isRunning = true;
            String bookID, bookName, authorName;
            LibraryManagement management = new LibraryManagement();

            while (isRunning) {

                System.out.println("1. Add book");
                System.out.println("2. Remove book");
                System.out.println("3. View book with ID");
                System.out.println("4. View all books");
                System.out.println("5. Exit");

                System.out.println("Choose your option: ");
                int yourChoice = scanner.nextInt();
                scanner.nextLine();

                switch (yourChoice) {
                    case 1:
                        System.out.println("Enter book ID: ");
                        bookID = scanner.nextLine();
                        System.out.println("Enter book Name: ");
                        bookName = scanner.nextLine();
                        System.out.println("Enter author Name: ");
                        authorName = scanner.nextLine();
                        management.addBook(new Book(bookID, bookName, authorName));
                    break;
                    case 2:
                        System.out.println("Enter the book Id that you want to remove: ");
                        bookID = scanner.nextLine();
                        management.removeBook(bookID);
                    break;
                    case 3:
                        System.out.println("Enter the book ID that you want to view: ");
                        bookID = scanner.nextLine();
                        management.viewBook(bookID);
                    break;
                    case 4:
                        management.viewAllBooks();
                    break;
                    case 5:
                        isRunning = false;
                    break;
                    default:
                        System.out.println("Invalid option. Choose the correct option.");
                }
            }

        }

    }
}

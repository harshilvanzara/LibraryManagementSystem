import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Add sample books
        library.addBook(new Book(1, "Javaa Basics"));
        library.addBook(new Book(2, "OOP Concepts"));
        library.addBook(new Book(3, "Elevate Labs"));

        while (true) {
            System.out.println("\n1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4.Exit");

            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    library.showBooks();
                    break;
                case 2:
                    System.out.print("Enter book ID: ");
                    int issueId = sc.nextInt();
                    Book bookToIssue = library.findBook(issueId);
                    if (bookToIssue != null) {

                        bookToIssue.issueBook();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter book ID: ");
                    int returnId = sc.nextInt();
                    Book bookToReturn = library.findBook(returnId);
                    if (bookToReturn != null) {
                        bookToReturn.returnBook();
                    } else {
                        
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}        
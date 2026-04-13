import java.util.ArrayList; 

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.title + " added to library.");
    }

    public void showBooks() {
        for (Book book : books) {
            System.out.println(book.id + " - " + book.title + (book.isIssued ? " (Issued)" : " (Available)"));
        }
    }
    
    public Book findBook(int id) {
        for (Book book : books) {
            if (book.id == id) {
                return book;
            }
        }
        return null;
    }
}
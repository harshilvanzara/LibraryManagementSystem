public class Book{
    
    int id;
    String title;
    boolean isIssued;

    public Book(int id, String title) {
    
        this.id = id;
        this.title = title;
        this.isIssued = false;
    }
    
    public void issueBook() {
            isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }
}
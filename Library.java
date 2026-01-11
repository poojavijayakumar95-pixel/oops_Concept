package task2;

 public class Library {
    private Book[] books;
    private int count;

    // Constructor
    public Library() {
        books = new Book[5]; // fixed size array
        count = 0;
    }

    // Add a book
    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Library is full.");
        }
    }

    // Remove a book by ID
    public void removeBook(int bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId() == bookId) {
                books[i] = books[count - 1];
                count--;
                System.out.println("Book removed successfully.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Search book by ID
    public void searchBook(int bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId() == bookId) {
                System.out.println("Book found:");
                books[i].displayBook();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Display all books
    public void displayBooks() {
        if (count == 0) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("ID | Title | Author | Available");
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }
}
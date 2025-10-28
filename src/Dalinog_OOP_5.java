import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Dalinog_OOP_5 {
    public static void main(String[] args) {
        BookCollection library = new BookCollection();

        Book b1 = new Book("1984", "George Orwell", "9780451524935");
        Book b2 = new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084");
        Book b3 = new Book("Clean Code", "Robert C. Martin", "9780132350884");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("All books:");
        library.listBooks();

        System.out.println("\nRemoving book with ISBN 9780061120084");
        boolean removed = library.removeByISBN("9780061120084");
        System.out.println("Removed: " + removed);

        System.out.println("\nBooks after removal:");
        library.listBooks();
    }
}

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    @Override
    public String toString() {
        return String.format("%s by %s (ISBN: %s)", title, author, isbn);
    }
}

class BookCollection {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) return;
        books.add(book);
    }

    public boolean removeByISBN(String isbn) {
        if (isbn == null) return false;
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            if (isbn.equals(it.next().getIsbn())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public Book findByISBN(String isbn) {
        if (isbn == null) return null;
        for (Book b : books) {
            if (isbn.equals(b.getIsbn())) return b;
        }
        return null;
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the collection.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }
}

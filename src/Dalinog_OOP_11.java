// ...existing code...
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Dalinog_OOP_11 {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("1984", "George Orwell", "9780451524935");
        Book b2 = new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084");
        Book b3 = new Book("Clean Code", "Robert C. Martin", "9780132350884");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        System.out.println("Library contents:");
        lib.listBooks();

        System.out.println("\nRemoving ISBN 9780061120084");
        boolean removed = lib.removeByISBN("9780061120084");
        System.out.println("Removed: " + removed);

        System.out.println("\nAfter removal:");
        lib.listBooks();
    }
}

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title  = title == null ? "" : title;
        this.author = author == null ? "" : author;
        this.isbn   = isbn == null ? "" : isbn;
    }

    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public String getIsbn()   { return isbn; }

    public void setTitle(String title)   { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn)     { this.isbn = isbn; }

    @Override
    public String toString() {
        return String.format("%s by %s (ISBN: %s)", title, author, isbn);
    }
}

class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) return;
        // avoid duplicate ISBN
        if (findByISBN(book.getIsbn()) != null) return;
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
            System.out.println("No books in the library.");
            return;
        }
        for (Book b : books) System.out.println(b);
    }
}
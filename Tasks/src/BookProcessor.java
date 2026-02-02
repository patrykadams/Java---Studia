import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Book {
    private String isbn;
    private String title;
    private String author;
    private int pageCount;

    public Book(String isbn, String title, String author, int pageCount) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPageCount() {
        return pageCount;
    }
}

public class BookProcessor {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("books.txt"));
            String line;
            List<Book> books = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    String isbn = parts[0];
                    String title = parts[1];
                    String author = parts[2];
                    int pageCount = Integer.parseInt(parts[3]);
                    Book book = new Book(isbn, title, author, pageCount);
                    books.add(book);
                }
            }

            if (!books.isEmpty()) {
                Book bookWithMostPages = findBookWithMostPages(books);
                System.out.println("The book with the most pages is: " +
                        bookWithMostPages.getTitle());
                System.out.println("Author: " + bookWithMostPages.getAuthor());
                System.out.println("ISBN: " + bookWithMostPages.getIsbn());
                System.out.println("Page count: " + bookWithMostPages.getPageCount());
            } else {
                System.out.println("No books found in the file.");
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid page count format in file.");
        }
    }

    private static Book findBookWithMostPages(List<Book> books) {
        Book bookWithMostPages = null;
        int maxPageCount = Integer.MIN_VALUE;

        for (Book book : books) {
            if (book.getPageCount() > maxPageCount) {
                maxPageCount = book.getPageCount();
                bookWithMostPages = book;
            }
        }
        return bookWithMostPages;
    }
}
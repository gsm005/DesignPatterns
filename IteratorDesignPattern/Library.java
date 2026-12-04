package DesignPatterns.IteratorDesignPattern;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library implements Iterable<Book> {
    private final List<Book> books;
    private final int libraryId;

    public Library(int libraryId) {
        this.libraryId = libraryId;
        this.books = new ArrayList<>();
    }

    @Override
    public Iterator<Book> iterator() {
        return new BookIterator(books);
    }

    public int getLibraryId() {
        return libraryId;
    }
    public void addBook(Book book) {
        books.add(book);
    }
    public void removeBook(Book book) {
        books.remove(book);
    }
}

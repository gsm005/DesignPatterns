package DesignPatterns.IteratorDesignPattern;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class BookIterator implements Iterator<Book> {
    private final List<Book> books;
    private final int expectedModCount;
    private int position;

    public BookIterator(List<Book> books) {
        this.books = books;
        this.position = 0;
        this.expectedModCount = books.size();
    }

    @Override
    public boolean hasNext() {
        return position < books.size();
    }

    @Override
    public Book next() {
        checkForComodification();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return books.get(position++);
    }

    private void checkForComodification() {
        if (books.size() != expectedModCount) {
            throw new java.util.ConcurrentModificationException();
        }
    }
}

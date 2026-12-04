package DesignPatterns.IteratorDesignPattern;

public class Book { 
    private final String title;
    private final int bookId;

    public Book(String title, int bookId) {
        this.title = title;
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getBookId() {
        return bookId;
    }
    
}

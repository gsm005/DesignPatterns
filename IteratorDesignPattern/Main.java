package DesignPatterns.IteratorDesignPattern;

public class Main {
    public static void main(String[] args) {
        Library library = new Library(1);
        library.addBook(new Book("Book 1", 101));
        library.addBook(new Book("Book 2", 102));

        for (Book book : library) {
            System.out.println("Book ID: " + book.getBookId() + ", Title: " + book.getTitle());
        }
    }
}

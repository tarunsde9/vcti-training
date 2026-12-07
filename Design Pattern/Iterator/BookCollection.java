package Iterator;

import java.util.ArrayList;

import java.util.List;

import java.util.Iterator;

import java.util.NoSuchElementException;

public class BookCollection {
    private List<Book> books;

    public BookCollection() {
        this.books = new ArrayList<>();
    }

    void addBook(Book book) {
        books.add(book);
    }

    int size() { return books.size(); }

    Book getBookAt(int index) { return books.get(index); }

    public BookIterator creatreIterator() { return new BookIterator(this); }
}

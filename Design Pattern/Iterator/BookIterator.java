package Iterator;

import java.util.ArrayList;

import java.util.List;

import java.util.Iterator;

import java.util.NoSuchElementException;

public class BookIterator implements Iterator<Book> {
    private BookCollection books;
    private int index = 0;

    public BookIterator(BookCollection books) {
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return (books.size() > index);
    }

    @Override
    public Book next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        return books.getBookAt(index++);
    }
}

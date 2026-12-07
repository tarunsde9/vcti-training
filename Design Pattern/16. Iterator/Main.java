package Iterator;

import java.util.ArrayList;

import java.util.List;

import java.util.Iterator;

import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("T1", "A1");
        Book b2 = new Book("T2", "A2");
        Book b3 = new Book("T3", "A3");

        BookCollection books = new BookCollection();
        books.addBook(b1);
        books.addBook(b2);
        books.addBook(b3);

        BookIterator iterator = books.creatreIterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}

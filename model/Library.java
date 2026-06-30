package model;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, Book> books;
    private Map<String, Reader> readers;
    public Library() {
        this.books = new HashMap<>();
        this.readers = new HashMap<>();
    }

    public void addBook(Book book) {
        books.put(book.getTitle(), book);
    }

    public void addReader(Reader reader) {
        readers.put(reader.getMembershipId(), reader);
    }

    public Book findBookByTitle(String title) {
        return books.get(title);
    }

    public Reader findReaderById(String membershipId) {
        return readers.get(membershipId);
    }
}
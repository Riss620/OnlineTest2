package org.example;

import java.util.*;

public class Library {
    private final Map<String, Book> bookMap = new HashMap<>();

    // Requirement: addBook()
    public void addBook(Book book) {
        bookMap.put(book.getBookId(), book);
    }
    public void issueBook(String bookId) throws LibraryExcep{
        Book book = bookMap.get(bookId);
        if (book == null) {
            throw new LibraryExcep("Exception: Book ID " + bookId + " not found.");
        }
        if (!book.isAvailable()) {
            throw new LibraryExcep("Exception: Book '" + book.getTitle() + "' is already issued.");
        }
        book.setAvailable(false);
        System.out.println("Success: Book issued successfully.");
    }
    public void returnBook(String bookId) throws LibraryExcep{
        Book book = bookMap.get(bookId);
        if (book == null || book.isAvailable()) {
            throw new LibraryExcep("Exception: Invalid return attempt for ID " + bookId);
        }
        book.setAvailable(true);
        System.out.println("Success: Book returned successfully.");
    }
    public void displayAvailableBooks() {
        System.out.println("List of Available Books:-");
        for (Book b : bookMap.values()) {
            if (b.isAvailable()) {
                System.out.println(b);
            }
        }
    }
}

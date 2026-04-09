package org.example;

public class Book  {
    private final String bookId;
    private final String title;
    private final String author;
    private boolean isAvailable;

    // Constructor to initialize book details
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    // Overriding toString() for readable output
    @Override
    public String toString() {
        return "ID: " + bookId + " | Title: " + title + " | Author: " + author +
                " | Status: " + (isAvailable ? "Available" : "Issued");
    }
}

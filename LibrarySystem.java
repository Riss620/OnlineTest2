package org.example;

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("101", "Java Programming", "James G."));
        library.addBook(new Book("102", "Clean Code", "Robert M."));
        library.addBook(new Book("103", "Design Patterns", "Gang of Four"));
        library.addBook(new Book("104", "Data Structures", "Ellis H."));
        library.addBook(new Book("105", "Effective Java", "Joshua B."));
        try {
            System.out.println("Testing Issue Logic:");
            library.issueBook("102");
            library.displayAvailableBooks();

            System.out.println("\nTesting Error: Issuing same book again...");
            library.issueBook("102");

        } catch (LibraryExcep e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\nTesting Error: Returning invalid ID");
            library.returnBook("999");
        } catch (LibraryExcep e) {
            System.out.println(e.getMessage());
        }
    }
}
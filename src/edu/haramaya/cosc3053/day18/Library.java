
package edu.haramaya.cosc3053.day18;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Book> books = new ArrayList<>();

    // Milestone 1: Book Registration
    public void registerBook(Book book) {

        boolean exists = books.stream()
                .anyMatch(b -> b.getId() == book.getId());

        if (exists) {
            throw new IllegalArgumentException(
                    "Book ID already exists.");
        }

        books.add(book);
    }

    // Milestone 2: Stream API Search
    public List<Book> searchBook(String keyword) {

        return books.stream()
                .filter(b -> b.getTitle()
                        .toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

    // Find book by ID
    public Book findBook(int id) {

        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Book not found."));
    }

    // Milestone 3: Borrow / Return Invariants
    public void borrowBook(int id) {
        findBook(id).borrow();
    }

    public void returnBook(int id) {
        findBook(id).returnBook();
    }

    public void displayBooks() {
        books.forEach(System.out::println);
    }
}

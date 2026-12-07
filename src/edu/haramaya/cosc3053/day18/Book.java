
package edu.haramaya.cosc3053.day18;

public class Book {

    private final int id;
    private final String title;
    private final String author;
    private boolean borrowed;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrow() {
        if (borrowed) {
            throw new IllegalStateException(
                    "Book is already borrowed.");
        }
        borrowed = true;
    }

    public void returnBook() {
        if (!borrowed) {
            throw new IllegalStateException(
                    "Book is not currently borrowed.");
        }
        borrowed = false;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author
                + " | " + (borrowed ? "Borrowed" : "Available");
    }
}

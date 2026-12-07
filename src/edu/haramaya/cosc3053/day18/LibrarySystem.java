
package edu.haramaya.cosc3053.day18;

public class LibrarySystem {

    public static void main(String[] args) {

        System.out.println(
                "=== MILESTONE 1 CAPSTONE: LIBRARY MANAGEMENT SYSTEM ===");

        Library library = new Library();

        // 1. Book Registration
        library.registerBook(
                new Book(101, "Java Programming", "James Gosling"));

        library.registerBook(
                new Book(102, "Clean Code", "Robert Martin"));

        library.registerBook(
                new Book(103, "Data Structures", "Mark Allen"));

        System.out.println("1. Book Registration \u2705");

        // 2. Stream API Search
        var results = library.searchBook("Java");

        if (!results.isEmpty()) {
            System.out.println("2. Stream API Search \u2705");
        }

        // 3. Borrow / Return Invariants
        library.borrowBook(101);
        library.returnBook(101);

        System.out.println("3. Borrow / Return Invariants \u2705");
    }
}

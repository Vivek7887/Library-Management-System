package com;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // View Books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    // Add User
    public void addUser(User user) {
        users.add(user);
        System.out.println(" User added successfully!");
    }

    // View Users
    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
        } else {
            for (User u : users) {
                System.out.println(u);
            }
        }
    }

    // Issue Book
    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println(" Book not found!");
            return;
        }
        if (user == null) {
            System.out.println(" User not found!");
            return;
        }
        if (book.isIssued()) {
            System.out.println(" Book is already issued!");
        } else {
            book.issue();
            System.out.println(" Book '" + book.getTitle() + "' issued to " + user.getName());
        }
    }

    // Return Book
    public void returnBook(int bookId) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println(" Book not found!");
            return;
        }
        if (!book.isIssued()) {
            System.out.println(" Book is not issued!");
        } else {
            book.returnBook();
            System.out.println(" Book '" + book.getTitle() + "' returned successfully!");
        }
    }

    // Helpers methods --->
    private Book findBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }
}

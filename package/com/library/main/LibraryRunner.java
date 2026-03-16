package com.library.main;

import com.library.books.Book;
import com.library.members.Member;
import com.library.transactions.Transaction;

public class LibraryRunner {

    public static void main(String[] args) {

        Book b = new Book("Java Programming", "James Gosling");

        Member m = new Member("Rahul", 101);

        Transaction t = new Transaction();
        t.issueBook(b, m);
    }
}
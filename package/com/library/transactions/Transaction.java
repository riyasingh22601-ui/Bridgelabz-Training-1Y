package com.library.transactions;

import com.library.books.Book;
import com.library.members.Member;

public class Transaction {

    public void issueBook(Book book, Member member) {

        System.out.println("Book Issued Successfully!");
        book.displayBook();
        member.displayMember();
    }
}
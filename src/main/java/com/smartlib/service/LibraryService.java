package com.smartlib.service;

import com.smartlib.dao.*;
import com.smartlib.model.*;

import java.time.LocalDate;
import java.util.List;

public class LibraryService {
    private final UserDAO userDAO = new UserDAO();
    private final BookDAO bookDAO = new BookDAO();
    private final LoanDAO loanDAO = new LoanDAO();

    public User registerUser(String name, String email, String role){
        if(name==null || name.isBlank()) throw new IllegalArgumentException("Name required");
        if(email==null || email.isBlank()) throw new IllegalArgumentException("Email required");
        if(userDAO.findByEmail(email)!=null) throw new IllegalArgumentException("Email already exists");
        return userDAO.create(new User(name,email,role));
    }

    public Book addBook(String title, String author, int copies){
        if(title==null || title.isBlank()) throw new IllegalArgumentException("Title required");
        if(copies<=0) throw new IllegalArgumentException("Copies must be > 0");
        return bookDAO.create(new Book(title,author,copies));
    }

    public Loan borrowBook(int userId,int bookId){
        User u = userDAO.findById(userId); if(u==null) throw new IllegalArgumentException("User not found");
        Book b = bookDAO.findById(bookId); if(b==null) throw new IllegalArgumentException("Book not found");
        synchronized (b) {
            if(b.getAvailable()<=0) throw new IllegalStateException("Book not available");
            b.setAvailable(b.getAvailable()-1);
            bookDAO.update(b);
        }
        LocalDate now = LocalDate.now();
        Loan l = new Loan(); l.setUserId(userId); l.setBookId(bookId); l.setBorrowDate(now); l.setDueDate(now.plusDays(14)); l.setReturned(false);
        return loanDAO.create(l);
    }

    public void returnBook(int loanId){
        Loan l = loanDAO.findById(loanId); if(l==null) throw new IllegalArgumentException("Loan not found");
        if(l.isReturned()) throw new IllegalStateException("Already returned");
        Book b = bookDAO.findById(l.getBookId()); if(b==null) throw new IllegalArgumentException("Book not found");
        synchronized (b) {
            b.setAvailable(b.getAvailable()+1);
            bookDAO.update(b);
        }
        loanDAO.markReturned(loanId);
    }

    public List<Loan> getOverdueLoans(){ return loanDAO.findOverdue(LocalDate.now()); }
    public List<Book> listBooks(){ return bookDAO.findAll(); }
    public List<User> listUsers(){ return userDAO.findAll(); }
    public List<Loan> listLoans(){ return loanDAO.findAll(); }
}

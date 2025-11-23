package com.smartlib.model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private int userId;
    private int bookId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan() {}
    public Loan(int id,int userId,int bookId,LocalDate borrowDate,LocalDate dueDate,boolean returned){
        this.id=id;this.userId=userId;this.bookId=bookId;this.borrowDate=borrowDate;this.dueDate=dueDate;this.returned=returned;
    }

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getUserId(){return userId;} public void setUserId(int userId){this.userId=userId;}
    public int getBookId(){return bookId;} public void setBookId(int bookId){this.bookId=bookId;}
    public LocalDate getBorrowDate(){return borrowDate;} public void setBorrowDate(LocalDate borrowDate){this.borrowDate=borrowDate;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
    public boolean isReturned(){return returned;} public void setReturned(boolean returned){this.returned=returned;}

    @Override public String toString(){ return String.format("Loan[id=%d,userId=%d,bookId=%d,borrow=%s,due=%s,returned=%b]",id,userId,bookId,borrowDate,dueDate,returned); }
}

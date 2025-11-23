package com.smartlib.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int total;
    private int available;

    public Book() {}
    public Book(int id, String title, String author, int total) { this.id=id; this.title=title; this.author=author; this.total=total; this.available=total; }
    public Book(String title, String author, int total) { this.title=title; this.author=author; this.total=total; this.available=total; }

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getAuthor(){return author;} public void setAuthor(String author){this.author=author;}
    public int getTotal(){return total;} public void setTotal(int total){this.total=total;}
    public int getAvailable(){return available;} public void setAvailable(int available){this.available=available;}

    @Override public String toString(){ return String.format("Book[id=%d,title=%s,author=%s,available=%d/%d]",id,title,author,available,total); }
}

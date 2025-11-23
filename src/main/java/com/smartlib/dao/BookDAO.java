package com.smartlib.dao;

import com.smartlib.model.Book;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class BookDAO {
    private final ConcurrentHashMap<Integer, Book> books = new ConcurrentHashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    public Book create(Book b){
        int id = idGen.getAndIncrement(); b.setId(id); books.put(id,b); return b;
    }
    public Book findById(int id){ return books.get(id); }
    public List<Book> findAll(){ return new ArrayList<>(books.values()); }
    public void update(Book b){ books.put(b.getId(), b); }
    public void delete(int id){ books.remove(id); }
    public void updateAvailable(int bookId, int newAvail){
        books.computeIfPresent(bookId,(k,book)->{ book.setAvailable(newAvail); return book; });
    }
}

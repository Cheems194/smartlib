package com.smartlib.dao;

import com.smartlib.model.Loan;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class LoanDAO {
    private final ConcurrentHashMap<Integer, Loan> loans = new ConcurrentHashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    public Loan create(Loan l){ int id = idGen.getAndIncrement(); l.setId(id); loans.put(id,l); return l; }
    public Loan findById(int id){ return loans.get(id); }
    public List<Loan> findAll(){ return new ArrayList<>(loans.values()); }
    public List<Loan> findActiveByUser(int userId){
        List<Loan> res = new ArrayList<>();
        for(Loan l: loans.values()) if(!l.isReturned() && l.getUserId()==userId) res.add(l);
        return res;
    }
    public List<Loan> findOverdue(LocalDate today){
        List<Loan> res = new ArrayList<>();
        for(Loan l: loans.values()) if(!l.isReturned() && l.getDueDate()!=null && l.getDueDate().isBefore(today)) res.add(l);
        return res;
    }
    public void markReturned(int loanId){ loans.computeIfPresent(loanId,(k,l)->{ l.setReturned(true); return l; }); }
}

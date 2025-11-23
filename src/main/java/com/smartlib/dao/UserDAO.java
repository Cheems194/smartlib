package com.smartlib.dao;

import com.smartlib.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class UserDAO {
    private final ConcurrentHashMap<Integer, User> users = new ConcurrentHashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    public User create(User user) {
        int id = idGen.getAndIncrement();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public User findById(int id) { return users.get(id); }

    public User findByEmail(String email) {
        return users.values().stream().filter(u->u.getEmail()!=null && u.getEmail().equals(email)).findFirst().orElse(null);
    }

    public List<User> findAll() { return new ArrayList<>(users.values()); }

    public void update(User u){ users.put(u.getId(), u); }

    public void delete(int id){ users.remove(id); }
}

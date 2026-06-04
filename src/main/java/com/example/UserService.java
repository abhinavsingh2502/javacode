package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserService {

    private final Map<Integer, User> store = new HashMap<>();
    private int nextId = 1;

    public User createUser(String name, String email) {
        User user = new User(nextId++, name, email);
        store.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    public boolean deleteUser(int id) {
        return store.remove(id) != null;
    }

    public int count() {
        return store.size();
    }
}

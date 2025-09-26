package com.microshop.user_service.service;

import com.microshop.user_service.entity.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> users = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<User> getAll() {
        return new ArrayList<>(users.values());
    }

    public User getById(Long id) {
        return users.get(id);
    }

    public User create(User user) {
        long id = counter.getAndIncrement();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public User update(Long id, User user) {
        if (!users.containsKey(id)) return null;
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public boolean delete(Long id) {
        return users.remove(id) != null;
    }
}

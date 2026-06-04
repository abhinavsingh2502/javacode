package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void testCreateAndFind() {
        UserService svc = new UserService();
        User u = svc.createUser("Alice", "alice@example.com");
        assertTrue(svc.findById(u.getId()).isPresent());
    }

    @Test
    void testDelete() {
        UserService svc = new UserService();
        User u = svc.createUser("Bob", "bob@example.com");
        assertTrue(svc.deleteUser(u.getId()));
        assertFalse(svc.findById(u.getId()).isPresent());
    }

    @Test
    void testCount() {
        UserService svc = new UserService();
        svc.createUser("A", "a@x.com");
        svc.createUser("B", "b@x.com");
        assertEquals(2, svc.count());
    }
}

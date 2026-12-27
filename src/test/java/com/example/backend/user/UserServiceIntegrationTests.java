package com.example.backend.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceIntegrationTests {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserService service;

    @BeforeEach
    void clearUsers() {
        repository.deleteAll();
    }

    @Test
    void supportsUserCrud() {
        User created = service.create(new UserRequest("Ada Lovelace", "ada@example.com"));

        assertTrue(created.getId() > 0);
        assertEquals("Ada Lovelace", service.findById(created.getId()).getName());
        assertEquals(1, service.findAll().size());

        User updated = service.update(created.getId(), new UserRequest("Ada Byron", "ada.byron@example.com"));
        assertEquals("Ada Byron", updated.getName());
        assertEquals("ada.byron@example.com", updated.getEmail());

        service.delete(created.getId());
        assertTrue(service.findAll().isEmpty());
        assertThrows(UserNotFoundException.class, () -> service.findById(created.getId()));
    }

    @Test
    void rejectsUpdateAndDeleteForMissingUser() {
        assertThrows(UserNotFoundException.class,
                () -> service.update(999L, new UserRequest("Ada Lovelace", "ada@example.com")));
        assertThrows(UserNotFoundException.class, () -> service.delete(999L));
    }
}
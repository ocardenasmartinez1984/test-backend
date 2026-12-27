package com.example.backend.user;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> findAll() {
        return repository.findAll(Sort.by("id"));
    }

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public User create(UserRequest request) {
        return repository.save(new User(request.name(), request.email()));
    }

    public User update(Long id, UserRequest request) {
        User user = findById(id);
        user.setName(request.name());
        user.setEmail(request.email());
        return repository.save(user);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
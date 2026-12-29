package com.example.backend.user;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> findAll() {
        return repository.findAll(Sort.by("id"));
    }

    public User findById(Long id) {
        log.debug("Buscando usuario id={}", id);
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public User create(UserRequest request) {
        log.info("Guardando usuario nuevo name={} email={}", request.name(), request.email());
        return repository.save(new User(request.name(), request.email()));
    }

    public User update(Long id, UserRequest request) {
        log.info("Actualizando usuario id={} name={} email={}", id, request.name(), request.email());
        User user = findById(id);
        user.setName(request.name());
        user.setEmail(request.email());
        return repository.save(user);
    }

    public void delete(Long id) {
        log.info("Eliminando usuario id={}", id);
        repository.delete(findById(id));
    }
}
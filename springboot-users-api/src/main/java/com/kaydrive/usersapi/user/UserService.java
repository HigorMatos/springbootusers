package com.kaydrive.usersapi.user;

import com.kaydrive.usersapi.user.dto.UserRequest;
import com.kaydrive.usersapi.user.dto.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return repository.findAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getCreatedAt()))
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        var u = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getCreatedAt());
    }

    @Transactional
    public UserResponse create(UserRequest req) {
        if (repository.existsByEmail(req.email())) {
            throw new UserEmailAlreadyUsedException(req.email());
        }
        var u = new User(null, req.name(), req.email());
        u = repository.save(u);
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getCreatedAt());
    }

    @Transactional
    public UserResponse update(Long id, UserRequest req) {
        var u = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if (!u.getEmail().equals(req.email()) && repository.existsByEmail(req.email())) {
            throw new UserEmailAlreadyUsedException(req.email());
        }
        u.setName(req.name());
        u.setEmail(req.email());
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getCreatedAt());
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new UserNotFoundException(id);
        repository.deleteById(id);
    }
}

package com.trading.repository.memory;

import com.trading.domain.model.User;
import com.trading.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<UUID, User> usersById = new ConcurrentHashMap<>();
    private final Map<String, UUID> idsByUsername = new ConcurrentHashMap<>();
    private final Map<String, UUID> idsByEmail = new ConcurrentHashMap<>();

    @Override
    public User save(User user) {
        usersById.put(user.getId(), user);
        idsByUsername.put(normalize(user.getUsername()), user.getId());
        idsByEmail.put(normalize(user.getEmail()), user.getId());
        return user;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(usersById.get(id));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        UUID id = idsByUsername.get(normalize(username));
        return id == null ? Optional.empty() : findById(id);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        UUID id = idsByEmail.get(normalize(email));
        return id == null ? Optional.empty() : findById(id);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(usersById.values());
    }

    @Override
    public boolean existsByUsername(String username) {
        return idsByUsername.containsKey(normalize(username));
    }

    @Override
    public boolean existsByEmail(String email) {
        return idsByEmail.containsKey(normalize(email));
    }

    @Override
    public void deleteAll() {
        usersById.clear();
        idsByUsername.clear();
        idsByEmail.clear();
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}

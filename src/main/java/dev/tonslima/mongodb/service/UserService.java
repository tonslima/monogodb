package dev.tonslima.mongodb.service;

import dev.tonslima.mongodb.domain.User;
import dev.tonslima.mongodb.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User create(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public User updateById(String id, User user) {
        var existingUser = userRepository.findById(id).orElse(null);
        if (existingUser.getId() != null) {
            existingUser.update(user.getName(), user.getEmail());
            return this.userRepository.save(existingUser);
        }
        return null;
    }

    @Transactional(readOnly = true)
    public User findById(String id) {
        return this.userRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return this.userRepository.findAll();
    }

    @Transactional
    public void deleteById(String id) {
        this.userRepository.deleteById(id);
    }
}

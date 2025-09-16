package dev.tonslima.mongodb.controller;

import dev.tonslima.mongodb.domain.User;
import dev.tonslima.mongodb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    @PatchMapping("/{id}")
    public User update(@RequestBody User user, @PathVariable String id) {
        return userService.updateById(id, user);
    }

    @GetMapping("{id}")
    public User getById(@PathVariable String id) {
        return userService.findById(id);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.findAll();
    }

    @DeleteMapping("{id}")
    public void deleteById(@PathVariable String id) {
        userService.deleteById(id);
    }
}

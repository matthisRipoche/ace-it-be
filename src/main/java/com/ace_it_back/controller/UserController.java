package com.ace_it_back.controller;

import org.springframework.web.bind.annotation.*;

import com.ace_it_back.model.Profil;
import com.ace_it_back.model.User;
import com.ace_it_back.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public void createUser(@RequestBody User user) {
        System.out.println("Password reçu dans controller : " + user.getPassword());
        userService.createUser(user);
    }

    @PutMapping("/{id}")
    public void updateUser(@PathVariable Long id, @RequestBody User user) {
        userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @GetMapping("/{id}/profils")
    public List<Profil> getProfilsByUserId(@PathVariable Long id) {
        return userService.getProfilsByUserId(id);
    }
}

package com.rl.rlationship.controller;


import com.rl.rlationship.model.User;
import com.rl.rlationship.repositoriy.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("user")
public class UserController {
    private UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/add")
    public void addStudent(@RequestBody User user){
        repository.save(user);
    }
    @RequestMapping("/get/{id}")
    public Optional<User> getStudent(@PathVariable Long id){
        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
  System.out.println(user.getIssues().size());
        return Optional.of(user);
    }

}

package com.fullproject.leap.controller;

import com.fullproject.leap.entity.User;
import com.fullproject.leap.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/user")
public class UserController {
    private final UserRepository repo;
    public UserController(UserRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<User> getUsers(){
        return repo.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        user.setId(null);
        return repo.save(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User updated){
        User u =repo.findById(id).orElseThrow();
        u.setName(updated.getName());
        u.setAge(updated.getAge());
        return repo.save(u);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id){
        repo.deleteById(id);
    }
}

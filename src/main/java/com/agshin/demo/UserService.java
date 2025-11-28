package com.agshin.demo;

public class UserService {
    private UserRepository repo;

    public void register(String name) {
        repo.save(name);
        System.out.println("User registered: " + name);
    }
}

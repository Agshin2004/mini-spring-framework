package com.agshin.demo;

import com.agshin.annotations.Component;

@Component
public class UserRepository {
    public void save(String name) {
        System.out.println("Saving user: " + name);
    }
}

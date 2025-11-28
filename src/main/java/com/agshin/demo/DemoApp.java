package com.agshin.demo;

import com.agshin.core.MiniContext;

public class DemoApp {
    public static void main(String[] args) {
        MiniContext context = new MiniContext("com.agshin.demo");
        UserService service = context.getBean(UserService.class);

        service.register("Agshin");
    }
}

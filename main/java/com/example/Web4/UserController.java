package com.example.Web4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/api/register")
    public void register(@RequestParam("login") String login, @RequestParam("password") String password) {
        userService.register(login, password);
    }

    @PostMapping("/api/login")
    public void login(@RequestParam("login") String login, @RequestParam("password") String password) {
        userService.login(login, password);
    }
}
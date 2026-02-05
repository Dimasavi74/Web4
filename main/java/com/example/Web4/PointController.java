package com.example.Web4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
public class PointController {
    private final PointService pointService;
    private final UserService userService;


    @Autowired
    public PointController(PointService pointService, UserService userService) {
        this.pointService = pointService;
        this.userService = userService;
    }

    @PostMapping("/api/points/add")
    public Point addPoint(@RequestParam("x") float x, @RequestParam("y") float y, @RequestParam(name = "r", defaultValue = "-1") float r,
                      @RequestParam("login") String login, @RequestParam("password") String password) {
        User user = userService.login(login, password);
        return pointService.addPoint(x, y, r, user.getLogin());
    }

    @PostMapping("/api/points/get")
    public List<Point> getPoints(@RequestParam("login") String login, @RequestParam("password") String password) {
        User user = userService.login(login, password);
        return pointService.getPointsByOwnerLogin(user.getLogin());
    }
}
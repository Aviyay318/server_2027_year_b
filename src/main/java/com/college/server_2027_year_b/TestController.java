package com.college.server_2027_year_b.controllers;

import com.college.server_2027_year_b.utils.DB;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;
import java.sql.SQLException;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TestController {

    private final DB db;

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot";
    }

    @GetMapping("/db")
    public String checkDB() throws SQLException {

        try (Connection connection = db.getConnection()) {
            return "Connected to MySQL successfully";
        }
    }
}
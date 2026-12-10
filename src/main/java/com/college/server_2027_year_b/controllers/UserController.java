package com.college.server_2027_year_b.controllers;

import com.college.server_2027_year_b.utils.DB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private DB db;

    @GetMapping("/hello")
    public String hello() {
        return "Hello from server!";
    }


}
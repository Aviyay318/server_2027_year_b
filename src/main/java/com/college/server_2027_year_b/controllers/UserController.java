package com.college.server_2027_year_b.controllers;

import com.college.server_2027_year_b.entities.User;
import com.college.server_2027_year_b.requests.LoginRequest;
import com.college.server_2027_year_b.responses.BasicResponse;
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

    @PostMapping ("/register")
    public BasicResponse register(@RequestBody User user){
        System.out.println("@@@@@@@@");
        System.out.println(user.getPassword());
     boolean successes = false;
        System.out.println(user);
     if (!this.db.isUserExist(user.getPhone(), user.getEmail())){
         if (this.db.addUser(user)){
             successes = true;
         }
     }
     return new BasicResponse(successes);
    }

    @PostMapping("/login")
    public BasicResponse login(@RequestBody LoginRequest loginRequest){
        boolean successes = false;
        if (this.db.canLogin(loginRequest.getEmail(),loginRequest.getPassword())){
            successes = true;
        }
        return new BasicResponse(successes);
    }
}
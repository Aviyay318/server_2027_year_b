package com.college.server_2027_year_b.controllers;

import com.college.server_2027_year_b.entities.Genre;
import com.college.server_2027_year_b.entities.Movie;
import com.college.server_2027_year_b.utils.DB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cinema")
public class CinemaController {

    @Autowired
    private DB db;

    @GetMapping("/get-all-movies")
    public List<Movie> getAllMovies(){
        return this.db.getAllMovies();
    }

    @GetMapping("/get-all-genres")
    public List<Genre> getAllGenres(){
        return this.db.getAllGenres();
    }
}

package com.college.server_2027_year_b.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    private int id;
    private String name;
    private String imageUrl;
    private String description;
    private int genreId;
    private String genreName;
    private int durationMinutes;

}
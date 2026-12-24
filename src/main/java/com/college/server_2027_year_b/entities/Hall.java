package com.college.server_2027_year_b.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hall {

    private int id;
    private int hallNumber;
    private String type;
    private int totalSeats;
    private int totalRows;
    private int seatsPerRow;

}
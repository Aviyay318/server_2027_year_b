package com.college.server_2027_year_b.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {

    private int id;
    private int screeningId;
    private int seatRow;
    private int seatNumber;
    private String status;

}
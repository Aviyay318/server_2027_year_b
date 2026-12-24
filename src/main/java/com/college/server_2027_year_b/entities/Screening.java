package com.college.server_2027_year_b.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Screening {

    private int id;
    private int movieId;
    private int hallId;
    private LocalDateTime startTime;
    private Double ticketPrice;

    private int hallNumber;
    private String hallType;

}
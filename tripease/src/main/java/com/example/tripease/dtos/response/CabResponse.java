package com.example.tripease.dtos.response;

import lombok.*;

@NoArgsConstructor // generates default Constructor
@AllArgsConstructor // generates all arguments constructor
@Getter
@Setter
@Builder
public class CabResponse {
    private String cabNumber;

    private String cabModel;

    private double perKmRate;

    private boolean isAvailable;

    private driverResponse driver;
}

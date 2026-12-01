package com.example.tripease.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor // generates default Constructor
@AllArgsConstructor // generates all arguments constructor
@Getter
@Setter
public class driverRequest {

    private String name;
    private String emailId;
    private int age;
}

package com.example.tripease.dtos.response;


import lombok.*;

@NoArgsConstructor // generates default Constructor
@AllArgsConstructor // generates all arguments constructor
@Getter
@Setter
@Builder
public class driverResponse {

    private String name;
    private String emailId;
    private int age;
}

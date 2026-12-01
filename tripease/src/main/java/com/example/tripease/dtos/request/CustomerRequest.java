package com.example.tripease.dtos.request;

import com.example.tripease.entity.Gender;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor // generates default Constructor
@AllArgsConstructor // generates all arguments constructor
@Getter
@Setter
public class CustomerRequest {

    private String name;

    private int age ;
    private String emailId;


    private Gender gender;
}

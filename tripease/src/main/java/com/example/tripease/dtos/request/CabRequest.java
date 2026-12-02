package com.example.tripease.dtos.request;


import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CabRequest {

    private String cabNumber;

    private String cabModel;

    private double perKmRate;


}

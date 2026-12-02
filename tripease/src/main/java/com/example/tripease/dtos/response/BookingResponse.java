package com.example.tripease.dtos.response;

import com.example.tripease.entity.TripStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponse {
    private String pickup;

    private String destination;

    private TripStatus tripStatus;

    private double tripDistanceKM;

    private  double billAmount;

    private Date bookedAt;

    private  Date LastUpdate;

    CustomerResponse customerResponse;

    CabResponse cab;


}

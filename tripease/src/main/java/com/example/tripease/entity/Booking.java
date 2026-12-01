package com.example.tripease.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.util.Date;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId;

  private String pickup;

   private String destination;

    @Enumerated(value=EnumType.STRING)
    private TripStatus tripStatus;

   private double tripDistanceKM;

  private  double billAmount;

    @CreationTimestamp
   private Date bookedAt;
    @UpdateTimestamp
  private  Date LastUpdate;




}

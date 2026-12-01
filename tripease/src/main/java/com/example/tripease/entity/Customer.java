package com.example.tripease.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor // generates default Constructor
@AllArgsConstructor // generates all arguments constructor
@Getter
@Setter
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;
    private String name;

    private int age ;
    @Column(unique = true,nullable = false)
    private String emailId;
    @Enumerated(value=EnumType.STRING)
    private Gender gender;

    @OneToMany(cascade = CascadeType.ALL) // all the curd operations
    @JoinColumn(name="customer_id")
   private  List<Booking> bookingList  = new ArrayList<>();
}

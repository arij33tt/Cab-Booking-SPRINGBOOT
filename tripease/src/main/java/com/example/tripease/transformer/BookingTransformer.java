package com.example.tripease.transformer;

import com.example.tripease.dtos.request.BookingRequest;
import com.example.tripease.dtos.response.BookingResponse;
import com.example.tripease.dtos.response.CustomerResponse;
import com.example.tripease.entity.*;

import java.awt.print.Book;

public class BookingTransformer {

    public static Booking bookingRequestToBooking(BookingRequest bookingRequest, double perKmRate){

        return Booking.builder()
                .pickup(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripDistanceKM(bookingRequest.getTripDistanceKM())
                .tripStatus(TripStatus.ONGOING)
                .billAmount(bookingRequest.getTripDistanceKM()*perKmRate)
                .build();
    }

    public static BookingResponse bookingToBookingResponse(Booking booking, Customer customer, Cab cab, Driver driver){
        return BookingResponse.builder()
                .pickup(booking.getPickup())
                .destination(booking.getDestination())
                .tripDistanceKM(booking.getTripDistanceKM())
                .tripStatus(booking.getTripStatus())
                .billAmount(booking.getBillAmount())
                .bookedAt(booking.getBookedAt())
                .LastUpdate(booking.getLastUpdate())
                .customerResponse(CustomerTransformer.customerToCustomerResponse(customer))
                .cab(CabTransformer.cabToCabResponse(cab,driver))
                .build();
    }
}

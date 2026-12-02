package com.example.tripease.Controller;

import com.example.tripease.Service.BookingService;
import com.example.tripease.dtos.request.BookingRequest;
import com.example.tripease.dtos.response.BookingResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trip-ease/booking")
public class  BookingController {
    private  final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/newBooking/customer/{customerId}")
    public BookingResponse newBooking(@RequestBody BookingRequest bookingRequest,
                                      @PathVariable("customerId") int customerId){
        return bookingService.newBooking(bookingRequest,customerId);
    }
}

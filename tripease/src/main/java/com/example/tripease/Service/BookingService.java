package com.example.tripease.Service;

import com.example.tripease.Exceptionhandler.CabNotFoundExeption;
import com.example.tripease.Exceptionhandler.CustomerException;
import com.example.tripease.Repository.BookingRepository;
import com.example.tripease.Repository.CabRepository;
import com.example.tripease.Repository.CustomerRepository;
import com.example.tripease.Repository.driverRepository;
import com.example.tripease.dtos.request.BookingRequest;
import com.example.tripease.dtos.response.BookingResponse;
import com.example.tripease.dtos.response.CustomerResponse;
import com.example.tripease.entity.Booking;
import com.example.tripease.entity.Cab;
import com.example.tripease.entity.Customer;
import com.example.tripease.entity.Driver;
import com.example.tripease.transformer.BookingTransformer;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private  final CabRepository cabRepository;
    private final driverRepository driverRepository;
    public BookingService(BookingRepository bookingRepository, CustomerRepository customerRepository, CabRepository cabRepository, driverRepository driverRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.cabRepository = cabRepository;
        this.driverRepository = driverRepository;
    }

    public BookingResponse newBooking(BookingRequest bookingRequest,int customerId){
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerException("Customer Not Found with ID "+customerId);
        }
        Customer customer = optionalCustomer.get();
        Cab avaiableCab = cabRepository.getFreeCabRandomly();
        if(avaiableCab==null) throw new CabNotFoundExeption("No Free Cab at this moment , " +
                "Please Try after some time , SORRY ;) ");
        // get avalbe cab from new repo func
        Booking booking = BookingTransformer.bookingRequestToBooking(bookingRequest,avaiableCab.getPerKmRate());
        Booking savedBooking = bookingRepository.save(booking);

        avaiableCab.setAvailable(false);
        customer.getBookingList().add(savedBooking);

        Driver driver = driverRepository.getDriverByCabId(avaiableCab.getCabId());
        // if null aavble cab then throw
        driver.getBookings().add(savedBooking);

       Customer savedCustomer =  customerRepository.save(customer);
       Driver savedDriver =  driverRepository.save(driver);


        return BookingTransformer.bookingToBookingResponse(savedBooking,savedCustomer,avaiableCab,savedDriver);
    }
}

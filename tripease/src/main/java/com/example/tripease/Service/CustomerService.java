package com.example.tripease.Service;

import com.example.tripease.Exceptionhandler.CustomerException;
import com.example.tripease.Repository.CustomerRepository;
import com.example.tripease.dtos.request.CustomerRequest;
import com.example.tripease.dtos.response.CustomerResponse;
import com.example.tripease.entity.Customer;
import com.example.tripease.entity.Gender;
import com.example.tripease.transformer.CustomerTransformer;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;


    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    public CustomerResponse  addCustomer(CustomerRequest c) {
        // RequestDTO transfer to original Entity class


        //saving the original customer using repository
        Customer customer = CustomerTransformer.customerRequestToCustomer(c);

        Customer savedCustomer =  customerRepository.save(customer);

        // conversion of Customer ( saved) to CustomerResponse DTO

        return CustomerTransformer.customerToCustomerResponse(savedCustomer);
    }


    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public  Customer getCustomerById(int id) {
        return customerRepository.findById(id)
                .orElseThrow(()-> new CustomerException("Invalid User id"));
    }

    public List<CustomerResponse> getCustomerByGender(Gender gender) {
        List<Customer> customerByGender = customerRepository.findByGender(gender);

        List<CustomerResponse> customerResponses = new ArrayList<>();

        for(Customer c: customerByGender){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(c));
        }
        return customerResponses;
    }
}

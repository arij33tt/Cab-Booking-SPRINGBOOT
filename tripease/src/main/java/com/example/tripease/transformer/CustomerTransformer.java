package com.example.tripease.transformer;

import com.example.tripease.dtos.request.CustomerRequest;
import com.example.tripease.dtos.response.CustomerResponse;
import com.example.tripease.entity.Customer;

public class CustomerTransformer {

    public static Customer customerRequestToCustomer(CustomerRequest c){
        Customer customer = new Customer();
        customer.setName(c.getName());
        customer.setAge(c.getAge());
        customer.setEmailId(c.getEmailId());
        customer.setGender(c.getGender());

        return customer;

    }

    public static CustomerResponse customerToCustomerResponse(Customer c){
        CustomerResponse customerResponse = new CustomerResponse();

        customerResponse.setName(c.getName());
        customerResponse.setAge(c.getAge());
        customerResponse.setEmailId(c.getEmailId());

        return customerResponse;
    }
}

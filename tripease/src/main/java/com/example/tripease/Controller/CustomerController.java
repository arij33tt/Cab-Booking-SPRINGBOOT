package com.example.tripease.Controller;
import com.example.tripease.Service.CustomerService;
import com.example.tripease.dtos.request.CustomerRequest;
import com.example.tripease.dtos.response.CustomerResponse;
import com.example.tripease.entity.Customer;
import com.example.tripease.entity.Gender;
import lombok.Getter;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/trip-ease/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {

        this.customerService = customerService;
    }


    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest c){

        return customerService.addCustomer(c);
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers(){
        return ResponseEntity.ok( customerService.getAllCustomers());
    }

    @GetMapping("customerId/{id}")

    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") int id){
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }
//
//    @GetMapping("/get/{gender}")
//    public List<CustomerResponse> getCustomerByGender(@PathVariable("gender") Gender gender){
//        return customerService.getCustomerByGender(gender);
//
//    }

    @GetMapping("/get/gender")
    public List<CustomerResponse> getCustomerByGender(@RequestParam ("gender") Gender gender){
        return customerService.getCustomerByGender(gender);

    }

}

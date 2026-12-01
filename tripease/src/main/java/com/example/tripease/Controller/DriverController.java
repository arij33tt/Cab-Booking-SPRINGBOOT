package com.example.tripease.Controller;


import com.example.tripease.Service.DriverService;
import com.example.tripease.dtos.request.driverRequest;
import com.example.tripease.dtos.response.driverResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/trip-ease/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/addDriver")
    public driverResponse addDriver(@RequestBody driverRequest driverReq){
        return  driverService.addDriver(driverReq);
    }
}

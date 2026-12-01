package com.example.tripease.transformer;

import com.example.tripease.dtos.request.driverRequest;
import com.example.tripease.dtos.response.driverResponse;
import com.example.tripease.entity.Driver;

public class DriverTransformer {

    public static Driver driverRequestToDriver(driverRequest dReq){
        Driver driver = new Driver();
        driver.setAge(dReq.getAge());
        driver.setName(dReq.getName());
        driver.setEmailId(dReq.getEmailId());

        return driver;
    }

    public static driverResponse DriverToDriverResponse(Driver driver){
        driverResponse driverResponse = new driverResponse();
        driverResponse.setAge(driver.getAge());
        driverResponse.setName(driver.getName());
        driverResponse.setEmailId(driver.getEmailId());
        return driverResponse;
    }
}

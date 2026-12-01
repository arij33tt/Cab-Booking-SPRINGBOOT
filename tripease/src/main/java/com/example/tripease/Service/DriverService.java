package com.example.tripease.Service;

import com.example.tripease.Repository.driverRepository;
import com.example.tripease.dtos.request.driverRequest;
import com.example.tripease.dtos.response.driverResponse;
import com.example.tripease.entity.Driver;
import com.example.tripease.transformer.DriverTransformer;
import org.springframework.stereotype.Service;

@Service
public class DriverService {

    private  final driverRepository driverRepository;
    public DriverService(driverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }


    public driverResponse addDriver(driverRequest driverRequest) {
        Driver driver1 = DriverTransformer.driverRequestToDriver(driverRequest);
        Driver d = driverRepository.save(driver1);
        return DriverTransformer.DriverToDriverResponse(d);


    }
}

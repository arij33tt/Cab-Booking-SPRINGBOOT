package com.example.tripease.Service;

import com.example.tripease.Exceptionhandler.DriverNotFound;
import com.example.tripease.Repository.CabRepository;
import com.example.tripease.Repository.driverRepository;
import com.example.tripease.dtos.request.CabRequest;
import com.example.tripease.dtos.response.CabResponse;
import com.example.tripease.entity.Cab;
import com.example.tripease.entity.Driver;
import com.example.tripease.transformer.CabTransformer;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {

private  final CabRepository cabRepository;
    private final driverRepository driverRepository;
    public CabService(CabRepository cabRepository, driverRepository driverRepository) {
        this.cabRepository = cabRepository;
        this.driverRepository = driverRepository;
    }


    public CabResponse addCab(CabRequest cabRequest,int driverId) {
        Optional <Driver> optionalDriver = driverRepository.findById(driverId);

        if(optionalDriver.isEmpty()) throw new DriverNotFound("no Driver With id "+driverId);


        Driver driver = optionalDriver.get();
        Cab cab = CabTransformer.cabRequestToCab(cabRequest);
        driver.setCab(cab);
       Driver savedDriver =  driverRepository.save(driver); // saved both updated driver and cab
       return CabTransformer.cabToCabResponse(savedDriver.getCab(),savedDriver);
    }
}

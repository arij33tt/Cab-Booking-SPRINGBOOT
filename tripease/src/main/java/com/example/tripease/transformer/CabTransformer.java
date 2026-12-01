package com.example.tripease.transformer;

import com.example.tripease.dtos.request.CabRequest;
import com.example.tripease.dtos.response.CabResponse;
import com.example.tripease.entity.Cab;
import com.example.tripease.entity.Driver;

public class CabTransformer {

    public static Cab cabRequestToCab(CabRequest cabRequest){
        /* Cab.builder()
         .cabNumber()
        .build()*/
        Cab cab = new Cab();
        cab.setCabModel(cabRequest.getCabModel());
        cab.setCabNumber(cabRequest.getCabNumber());
        cab.setPerKmRate(cabRequest.getPerKmRate());
        return cab;
    }

    public static CabResponse cabToCabResponse(Cab cab, Driver driver){
        CabResponse cabResponse = new CabResponse();
        cabResponse.setPerKmRate(cab.getPerKmRate());
        cabResponse.setCabModel(cab.getCabModel());
        cabResponse.setCabNumber(cab.getCabNumber());
        cabResponse.setDriver(DriverTransformer.DriverToDriverResponse(driver));
        return cabResponse;

    }
}

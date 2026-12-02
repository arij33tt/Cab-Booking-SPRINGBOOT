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
        return Cab.builder()
                .cabModel(cabRequest.getCabModel())
                .cabNumber(cabRequest.getCabNumber())
                .perKmRate(cabRequest.getPerKmRate())
                .isAvailable(true)
                .build();
    }

    public static CabResponse cabToCabResponse(Cab cab, Driver driver){
        return CabResponse.builder()
                .cabNumber(cab.getCabNumber())
                .cabModel(cab.getCabModel())
                .perKmRate(cab.getPerKmRate())
                .isAvailable(cab.isAvailable())
                .driver(DriverTransformer.DriverToDriverResponse(driver))
                .build();

    }
}

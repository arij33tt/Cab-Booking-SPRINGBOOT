package com.example.tripease.Controller;


import com.example.tripease.Service.CabService;
import com.example.tripease.dtos.request.CabRequest;
import com.example.tripease.dtos.response.CabResponse;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {

private final CabService cabService;

    public CabController(CabService cabService) {
        this.cabService = cabService;
    }

    @PostMapping("/addCab/driver/{driverId}")
    public CabResponse addCab(@RequestBody CabRequest cabRequest,
                              @PathVariable("driverId") int driverId){
        return cabService.addCab(cabRequest,driverId);
    }
}

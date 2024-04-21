package com.nwt.usermanagement.controller;

import com.nwt.usermanagement.dto.CarrierDTO;
import com.nwt.usermanagement.model.Carrier;
import com.nwt.usermanagement.service.CarrierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/carriers")
public class CarrierController {
    @Autowired
    private CarrierService carrierService;

    @GetMapping
    public Iterable<Carrier> getCarriers() {
        return carrierService.getAllCarriers();
    }
    @GetMapping("/{id}")
    public Carrier getCarrierById(@PathVariable Long id) {
        return carrierService.getCarrier(id);
    }
    @PostMapping
    public Carrier addCarrier(@RequestBody CarrierDTO carrierDTO) {
        return carrierService.createCarrier(carrierDTO);
    }

    @PutMapping("/{id}")
    public Carrier updateCarrier(@PathVariable Long id, @RequestBody CarrierDTO carrierDTO) {
       return carrierService.updateCarrier(id, carrierDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteCarrier(@PathVariable Long id) {
        carrierService.deleteCarrier(id);
    }

}


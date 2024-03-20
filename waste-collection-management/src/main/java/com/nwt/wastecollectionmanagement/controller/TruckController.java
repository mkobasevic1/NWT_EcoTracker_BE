package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.model.Truck;
import com.nwt.wastecollectionmanagement.service.TuckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trucks")
public class TruckController {

    @Autowired
    private TuckService tuckService;

    @GetMapping
    public Iterable<Truck> getAllTrucks() {
        return tuckService.getAllTrucks();
    }

    @GetMapping("/{id}")
    public Truck getTruckById(@PathVariable Long id) {
        return tuckService.getTruckById(id);
    }

    @PostMapping
    public Truck addTruck(@RequestBody Truck truck) {
        return tuckService.addTruck(truck);
    }

    @PutMapping("/{id}")
    public Truck updateTruck(@PathVariable Long id, @RequestBody Truck truck) {
        return tuckService.updateTruck(id,truck);
    }

    @DeleteMapping("/{id}")
    public void deleteTruck(@PathVariable Long id) {
        tuckService.deleteTruck(id);
    }
}

package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.model.Truck;
import com.nwt.wastecollectionmanagement.service.TuckService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trucks")
@Tag(name="Trucks", description="Endpoints for waste collection trucks")
public class TruckController {

    @Autowired
    private TuckService tuckService;

    @Operation(summary = "Get all trucks", description = "Get array of all trucks")
    @GetMapping
    public Iterable<Truck> getAllTrucks() {
        return tuckService.getAllTrucks();
    }

    @Operation(summary = "Get depots", description = "Get one truck by id")
    @GetMapping("/{id}")
    public Truck getTruckById(@PathVariable Long id) {
        return tuckService.getTruckById(id);
    }

    @Operation(summary = "Add truck", description = "Add a new truck")
    @PostMapping
    public ResponseEntity<String> addTruck(@RequestBody Truck truck) {
        return tuckService.addTruck(truck);
    }

    @Operation(summary = "Update truck", description = "Update an already existing truck")
    @PutMapping("/{id}")
    public Truck updateTruck(@PathVariable Long id, @RequestBody Truck truck) {
        return tuckService.updateTruck(id,truck);
    }

    @Operation(summary = "Delete truck", description = "Delete truck by id")
    @DeleteMapping("/{id}")
    public void deleteTruck(@PathVariable Long id) {
        tuckService.deleteTruck(id);
    }

    @Operation(summary = "Empty the truck", description = "Set Waste Collections to depot")
    @PutMapping("/{truckId}/depot/{depotId}")
    public ResponseEntity<String> emptyTruck(@PathVariable Long truckId, @PathVariable Long depotId) {
        return tuckService.emptyTruck(truckId,depotId);
    }
}

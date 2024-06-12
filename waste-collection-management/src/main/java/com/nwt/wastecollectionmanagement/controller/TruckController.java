package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.dto.TruckDTO;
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

    @Operation(summary = "Get truck for carrier", description = "Get truck for the carrier provided")
    @GetMapping("/carrier/{id}")
    public Truck getTruckForCarrier(@PathVariable Long id) {
        return tuckService.getTruckForCarrier(id);
    }

    @Operation(summary = "Get truck", description = "Get one truck by id")
    @GetMapping("/{id}")
    public Truck getTruckById(@PathVariable Long id) {
        return tuckService.getTruckById(id);
    }

    @Operation(summary = "Add truck", description = "Add a new truck")
    @PostMapping
    public ResponseEntity<String> addTruck(@RequestBody TruckDTO truckDTO) {
        return tuckService.addTruck(truckDTO);
    }

    @Operation(summary = "Update truck", description = "Update an already existing truck")
    @PutMapping("/{id}")
    public Truck updateTruck(@PathVariable Long id, @RequestBody TruckDTO truckDTO) {
        return tuckService.updateTruck(id,truckDTO);
    }

    @Operation(summary = "Assign a carrier to truck", description = "Assign a carrier to truck")
    @PutMapping("/{truckId}/carrier/{carrierId}")
    public Truck addCarrierToTruck(@PathVariable Long truckId, @PathVariable Long carrierId) {
        return tuckService.addCarrierToTruck(truckId,carrierId);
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

    @Operation(summary = "Collect waste", description = "Collect waste with the truck")
    @PutMapping("/{truckId}/container/{containerId}")
    public ResponseEntity<String> collectWasteFromContainer(@PathVariable Long truckId, @PathVariable Long containerId) {
        return tuckService.collectWasteFromContainer(truckId,containerId);
    }

    @Operation(summary = "Truck + container address", description = "Truck + container address")
    @GetMapping("/{truckId}/containeraddress/{containerId}")
    public ResponseEntity<String> truckAndContainer(@PathVariable Long truckId, @PathVariable Long containerId) {
        return tuckService.getTruckandContainerAddress(truckId,containerId);
    }
}

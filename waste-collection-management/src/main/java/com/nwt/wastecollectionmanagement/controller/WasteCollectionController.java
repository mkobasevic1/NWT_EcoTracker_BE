package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.dto.WasteCollectionDTO;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.WasteCollectionRepository;
import com.nwt.wastecollectionmanagement.service.WasteCollectionService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@OpenAPIDefinition(
        info = @Info(
                title = "API for waste-collection management app for EcoTracker app",
                version = "1.0.0",
                description = "This API is used as one of the microservices of EcoTracker app"
        )
)

@Tag(name="Waste collections", description="Endpoints for waste collections")
@RestController
@RequestMapping("/waste-collections")
public class WasteCollectionController {

    @Autowired
    private WasteCollectionService wasteCollectionService;

    @Operation(summary = "Get all waste collections", description = "Get array of all waste collections")
    @GetMapping
    public Iterable<WasteCollection> getAllWasteCollections() {
        return wasteCollectionService.findAll();
    }

    @Operation(summary = "Get waste collection", description = "Get waste collection by id")
    @GetMapping("/{id}")
    public WasteCollection getWasteCollectionById(@PathVariable Long id) {
        return wasteCollectionService.getById(id);
    }

    @Operation(summary = "Get waste collections for the truck", description = "Get waste collections for the truck")
    @GetMapping("/truck/{truckId}")
    public Iterable<WasteCollection> findForTruck(@PathVariable Long truckId) {
        return wasteCollectionService.findForTruck(truckId);
    }

    @Operation(summary = "Get Active waste collections for the truck", description = "Get waste collections for the truck")
    @GetMapping("/truck_active/{truckId}")
    public WasteCollectionDTO findActiveForTruck(@PathVariable Long truckId) {
        return wasteCollectionService.findActiveForTruck(truckId);
    }

    @Operation(summary = "Add waste collection", description = "Add a new waste collection")
    @PostMapping
    public ResponseEntity<String> addWasteCollection(@RequestBody WasteCollectionDTO wasteCollection) {
        return wasteCollectionService.createWasteCollection(wasteCollection);
    }

    @Operation(summary = "Update waste collection", description = "Update an already existing waste collection")
    @PutMapping("/{id}")
    public WasteCollection updateWasteCollection(@PathVariable Long id, @RequestBody WasteCollectionDTO wasteCollection) {
        return wasteCollectionService.update(id,wasteCollection);
    }

    @Operation(summary = "Change status", description = "Change waste collection status")
    @PutMapping("/{id}/status")
    public WasteCollection changeWasteCollectionStatus(@PathVariable Long id, @RequestBody int status) {
        return wasteCollectionService.changeWasteColelctionStatus(id,status);
    }

    @Operation(summary = "Delete waste collection", description = "Delete waste collection by id")
    @DeleteMapping("/{id}")
    public void deleteWasteCollection(@PathVariable Long id) {
        wasteCollectionService.delete(id);
    }
}

package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.service.DepotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Tag(name="Depots", description="Endpoints for waste collection depots")
@RestController
@RequestMapping("/depots")
public class DepotController {
    @Autowired
    private DepotService depotService;

    @Operation(summary = "Get all depots", description = "Get array of all depots")
    @GetMapping
    public Iterable<Depot> getAllDepots() {
        return depotService.getAll();
    }

    @Operation(summary = "Get depot", description = "Get depot by id")
    @GetMapping("/{id}")
    public Depot getDepotById(@PathVariable Long id) {
        return depotService.getById(id);
    }

    @Operation(summary = "Add depot", description = "Add a new depot")
    @PostMapping
    public ResponseEntity<String> addDepot(@RequestBody Depot depot) {
        return depotService.addDepot(depot);
    }

    @Operation(summary = "Update depot", description = "Update an already existing depot")
    @PutMapping("/{id}")
    public Depot updateDepot(@PathVariable Long id, @RequestBody Depot depot) {
        return depotService.updateDepot(id, depot);
    }

    @Operation(summary = "Delete depot", description = "Delete depot by id")
    @DeleteMapping("/{id}")
    public void deleteDepot(@PathVariable Long id) {
        depotService.deleteDepot(id);
    }
}

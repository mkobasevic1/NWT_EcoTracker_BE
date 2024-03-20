package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.service.DepotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/depots")
public class DepotController {
    @Autowired
    private DepotService depotService;

    @GetMapping
    public Iterable<Depot> getAllDepots() {
        return depotService.getAll();
    }

    @GetMapping("/{id}")
    public Depot getDepotById(@PathVariable Long id) {
        return depotService.getById(id);
    }

    @PostMapping
    public Depot addDepot(@RequestBody Depot depot) {
        return depotService.addDepot(depot);
    }

    @PutMapping("/{id}")
    public Depot updateDepot(@PathVariable Long id, @RequestBody Depot depot) {
        return depotService.updateDepot(id, depot);
    }

    @DeleteMapping("/{id}")
    public void deleteDepot(@PathVariable Long id) {
        depotService.deleteDepot(id);
    }
}

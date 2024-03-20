package com.nwt.wastecollectionmanagement.controller;

import com.nwt.wastecollectionmanagement.dto.WasteCollectionDTO;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.WasteCollectionRepository;
import com.nwt.wastecollectionmanagement.service.WasteCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/waste-collections")
public class WasteCollectionController {

    @Autowired
    private WasteCollectionService wasteCollectionService;

    @GetMapping
    public Iterable<WasteCollection> getAllWasteCollections() {
        return wasteCollectionService.findAll();
    }

    @GetMapping("/{id}")
    public WasteCollection getWasteCollectionById(@PathVariable Long id) {
        return wasteCollectionService.getById(id);
    }

    @PostMapping
    public WasteCollection addWasteCollection(@RequestBody WasteCollectionDTO wasteCollection) {
        return wasteCollectionService.createWasteCollection(wasteCollection);
    }

    @PutMapping("/{id}")
    public WasteCollection updateWasteCollection(@PathVariable Long id, @RequestBody WasteCollectionDTO wasteCollection) {
        return wasteCollectionService.update(id,wasteCollection);
    }

    @DeleteMapping("/{id}")
    public void deleteWasteCollection(@PathVariable Long id) {
        wasteCollectionService.delete(id);
    }
}

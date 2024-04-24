package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.model.Truck;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.DepotRepository;
import com.nwt.wastecollectionmanagement.repository.TruckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TuckService {

    @Autowired
    private TruckRepository truckRepository;
    @Autowired
    private DepotRepository depotService;
    @Autowired
    private Validator validator;

    public Iterable<Truck> getAllTrucks() {
        return truckRepository.findAll();
    }

    public Truck getTruckById(Long id) {
        return truckRepository.findById(id).orElse(null);
    }

    public ResponseEntity<String> addTruck(Truck truck) {
        Errors errors = new BeanPropertyBindingResult(truck, "truck");
        validator.validate(truck,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        truckRepository.save(truck);
        return ResponseEntity.ok("Truck created successfully");
    }

    public Truck updateTruck(Long id, Truck truck) {
        if (!truckRepository.existsById(id)) {
            return null;
        }
        truck.setId(id);
        return truckRepository.save(truck);
    }

    public void deleteTruck(Long id) {
        truckRepository.deleteById(id);
    }

    public ResponseEntity<String> emptyTruck(Long truckId, Long depotId){
        if (!truckRepository.existsById(truckId)) {
            return ResponseEntity.badRequest().body("Truck with id "+truckId+" does not exist");
        }
        if (!depotService.existsById(depotId)) {
            return ResponseEntity.badRequest().body("Depot with id "+depotId+" does not exist");
        }
        Optional<Depot> depot = depotService.findById(depotId);
        List<WasteCollection> depotWasteCollections = depot.get().getWasteCollections();
        Optional<Truck> truck = truckRepository.findById(truckId);
        List<WasteCollection> truckWasteCollections = truck.get().getWasteCollections();
        depotWasteCollections.addAll(truckWasteCollections);
        truck.get().setWasteCollections(new ArrayList<WasteCollection>());
        truckRepository.save(truck.get());
        return ResponseEntity.ok("Truck is empty");
    }
}

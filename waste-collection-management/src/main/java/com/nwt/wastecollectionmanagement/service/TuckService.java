package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.dto.TruckDTO;
import com.nwt.wastecollectionmanagement.dto.WasteCollectionDTO;
import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.model.Truck;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.DepotRepository;
import com.nwt.wastecollectionmanagement.repository.TruckRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Date;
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
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    WasteCollectionService wasteCollectionService;

    public Iterable<Truck> getAllTrucks() {
        return truckRepository.findAll();
    }

    public Truck getTruckById(Long id) {
        return truckRepository.findById(id).orElse(null);
    }

    public ResponseEntity<String> addTruck(TruckDTO truckDTO) {
        Errors errors = new BeanPropertyBindingResult(truckDTO, "container");
        validator.validate(truckDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        Truck truck = modelMapper.map(truckDTO, Truck.class);
        truckRepository.save(truck);
        return ResponseEntity.ok("Truck created successfully");
    }

    public Truck updateTruck(Long id, TruckDTO truckDTO) {
        if (!truckRepository.existsById(id)) {
            return null; // Handle case where product with given ID doesn't exist
        }
        truckDTO.setId(id);
        Truck container = modelMapper.map(truckDTO, Truck.class);
        return truckRepository.save(container);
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

    public ResponseEntity<String> collectWasteFromContainer(Long truckId, Long containerId) {
        Truck truck = truckRepository.findById(truckId).orElse(null);
        if(truck==null){
            return ResponseEntity.badRequest().body("Truck with id "+truckId+" does not exist");
        }
        String containerServiceUrl = "http://CONTAINER-MANAGEMENT/containers/" + containerId + "/empty";
        ResponseEntity<Float> response = restTemplate.getForEntity(containerServiceUrl, Float.class);
        if(response.hasBody() && response.getBody()==0.F){
            return ResponseEntity.badRequest().body("Container with id "+containerId+" does not exist");
        }
        WasteCollection wasteCollection = new WasteCollection(new Date(),null,truck,response.getBody());

        List<WasteCollection> truckCollections = truck.getWasteCollections();
        if(truckCollections!=null)
            truckCollections.add(wasteCollection);
        else{
            truckCollections = new ArrayList<WasteCollection>();
            truckCollections.add(wasteCollection);
        }
        wasteCollectionService.createWasteCollection(new WasteCollectionDTO(wasteCollection.getId(),new Date(),null,truckId,wasteCollection.getCollectionMass()));
        return ResponseEntity.ok("Waste collected");
    }

    public ResponseEntity<String> getTruckandContainerAddress(Long truckId, Long containerId){
        Truck truck = truckRepository.findById(truckId).orElse(null);
        String containerServiceUrl = "http://CONTAINER-MANAGEMENT/containers/" + containerId + "/address";
        ResponseEntity<String> address = restTemplate.getForEntity(containerServiceUrl, String.class);
        return ResponseEntity.ok("Truck: "+truck.getLicensePlate()+" container's address: "+address.getBody());
    }
}

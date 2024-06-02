package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.dto.WasteCollectionDTO;
import com.nwt.wastecollectionmanagement.model.WasteCollection;
import com.nwt.wastecollectionmanagement.repository.WasteCollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class WasteCollectionService {

    @Autowired
    private WasteCollectionRepository wasteCollectionRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    Validator validator;

    public ResponseEntity<String> createWasteCollection(WasteCollectionDTO wasteCollectionDTO) {
        Errors errors = new BeanPropertyBindingResult(wasteCollectionDTO, "WasteCollection");
        validator.validate(wasteCollectionDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        // Convert WasteCollectionDTO to WasteCollection entity
        WasteCollection wasteCollection = modelMapper.map(wasteCollectionDTO, WasteCollection.class);

        // Save the WasteCollection entity
        wasteCollectionRepository.save(wasteCollection);
        return ResponseEntity.ok("Wast collection created successfully");
    }

    public Iterable<WasteCollection> findAll(){
        return wasteCollectionRepository.findAll();
    }

    public WasteCollection getById(Long id){
        return wasteCollectionRepository.findById(id).orElse(null);
    }

    public WasteCollection update(Long id, WasteCollectionDTO wasteCollection){
        if (!wasteCollectionRepository.existsById(id)) {
            return null; // Handle case where waste collection with given ID doesn't exist
        }
        wasteCollection.setId(id);
        WasteCollection wc = modelMapper.map(wasteCollection, WasteCollection.class);
        return wasteCollectionRepository.save(wc);
    }

    public WasteCollection changeWasteColelctionStatus(Long id, int status){
        if (!wasteCollectionRepository.existsById(id)) {
            return null; // Handle case where waste collection with given ID doesn't exist
        }
        WasteCollection wasteCollection = wasteCollectionRepository.findById(id).orElse(null);
        wasteCollection.setStatus(status);
        return wasteCollectionRepository.save(wasteCollection);
    }

    public void delete(Long id){
        wasteCollectionRepository.deleteById(id);
    }

    public Iterable<WasteCollection> findForTruck(Long truckId){
        List<WasteCollection> wasteCollectionList = new ArrayList<WasteCollection>();
        wasteCollectionRepository.findAll().forEach((wasteCollection -> {
            if(wasteCollection.getTruckId().getId()==truckId){
                wasteCollectionList.add(wasteCollection);
            }
        }));
        return wasteCollectionList;
    }

    public WasteCollectionDTO findActiveForTruck(Long truckId){
        List<WasteCollection> wasteCollectionList = new ArrayList<WasteCollection>();
        wasteCollectionRepository.findAll().forEach((wasteCollection -> {
            if(wasteCollection.getTruckId().getId()==truckId && wasteCollection.getStatus()==1){
                wasteCollectionList.add(wasteCollection);
            }
        }));
        if(wasteCollectionList.size() > 0){
            WasteCollection first = wasteCollectionList.get(0);
            return new WasteCollectionDTO(first.getId(),first.getDate(),null,truckId,first.getCollectionMass(),1);
        }
        WasteCollectionDTO newActive = new WasteCollectionDTO(null,new Date(),null,truckId,0F,1);
        WasteCollection wasteCollection = modelMapper.map(newActive, WasteCollection.class);
        wasteCollectionRepository.save(wasteCollection);
        return newActive;
    }
}
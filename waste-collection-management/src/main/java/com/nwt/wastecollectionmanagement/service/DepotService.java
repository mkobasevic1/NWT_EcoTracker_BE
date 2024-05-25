package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.repository.DepotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.Optional;

@Service
public class DepotService {
    @Autowired
    private DepotRepository depotRepository;
    @Autowired
    private Validator validator;

    public Iterable<Depot> getAll() {
        return depotRepository.findAll();
    }

    public Depot getById(Long id) {
        Optional<Depot> container = depotRepository.findById(id);
        return container.orElse(null);
    }

    public ResponseEntity<String> addDepot(Depot depot) {
        Errors errors = new BeanPropertyBindingResult(depot, "depot");
        validator.validate(depot,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        depotRepository.save(depot);
        return ResponseEntity.ok("Depot created successfully");
    }

    public Depot updateDepot(Long id, Depot depot) {
        if (!depotRepository.existsById(id)) {
            return null; // Handle case where container with given ID doesn't exist
        }
        depot.setId(id); // Ensure the ID from path variable is set to the entity
        return depotRepository.save(depot);
    }

    public void deleteDepot(Long id) {
        depotRepository.deleteById(id);
    }

    public boolean existsById(Long id){
        return depotRepository.existsById(id);
    }
}

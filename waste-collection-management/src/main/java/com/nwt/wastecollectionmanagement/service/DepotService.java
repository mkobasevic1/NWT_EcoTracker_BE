package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.model.Depot;
import com.nwt.wastecollectionmanagement.repository.DepotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Service
public class DepotService {
    @Autowired
    private DepotRepository depotRepository;

    public Iterable<Depot> getAll() {
        return depotRepository.findAll();
    }

    public Depot getById(Long id) {
        Optional<Depot> container = depotRepository.findById(id);
        return container.orElse(null);
    }

    public Depot addDepot(Depot depot) {
        return depotRepository.save(depot);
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
}

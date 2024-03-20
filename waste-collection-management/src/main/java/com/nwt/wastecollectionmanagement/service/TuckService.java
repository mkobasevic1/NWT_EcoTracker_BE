package com.nwt.wastecollectionmanagement.service;

import com.nwt.wastecollectionmanagement.model.Truck;
import com.nwt.wastecollectionmanagement.repository.TruckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
public class TuckService {

    @Autowired
    private TruckRepository truckRepository;

    public Iterable<Truck> getAllTrucks() {
        return truckRepository.findAll();
    }

    public Truck getTruckById(Long id) {
        return truckRepository.findById(id).orElse(null);
    }

    public Truck addTruck(Truck truck) {
        return truckRepository.save(truck);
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
}

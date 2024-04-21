package com.nwt.usermanagement.service;

import com.nwt.usermanagement.dto.CarrierDTO;
import com.nwt.usermanagement.model.Carrier;
import com.nwt.usermanagement.repository.CarrierRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CarrierService {
    @Autowired
    private CarrierRepository carrierRepository;
    @Autowired
    private ModelMapper modelMapper;

    public Carrier createCarrier(CarrierDTO carrierDTO) {
        Carrier carrier = modelMapper.map(carrierDTO, Carrier.class);

        return carrierRepository.save(carrier);
    }

    public Iterable<Carrier> getAllCarriers() {
        return carrierRepository.findAll();
    }

    public  Carrier getCarrier( Long id) {
        Optional<Carrier> carrier = carrierRepository.findById(id);
        return carrier.orElse(null);
    }

    public Carrier updateCarrier(Long id, CarrierDTO carrierDTO) {
        if (!carrierRepository.existsById(id)) {
            return null; // Handle case where Carrier with given ID doesn't exist
        }
        carrierDTO.setId(id);
        Carrier carrier = modelMapper.map(carrierDTO, Carrier.class);
        return carrierRepository.save(carrier);
    }

    public void deleteCarrier(Long id) {
        carrierRepository.deleteById(id);
    }
}

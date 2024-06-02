package com.nwt.usermanagement.service;

import com.nwt.usermanagement.dto.CarrierDTO;
import com.nwt.usermanagement.model.Carrier;
import com.nwt.usermanagement.repository.CarrierRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.Optional;

@Service
public class CarrierService {
    @Autowired
    private CarrierRepository carrierRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Validator validator;

    public ResponseEntity<String> createCarrier(CarrierDTO carrierDTO) {
        Errors errors = new BeanPropertyBindingResult(carrierDTO, "carrier");
        validator.validate(carrierDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        Carrier carrier = modelMapper.map(carrierDTO, Carrier.class);
        carrierRepository.save(carrier);
        return ResponseEntity.ok("Carrier created successfully");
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

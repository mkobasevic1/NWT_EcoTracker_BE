package com.nwt.usermanagement.controller;

import com.nwt.usermanagement.dto.CarrierDTO;
import com.nwt.usermanagement.model.Carrier;
import com.nwt.usermanagement.service.CarrierService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@OpenAPIDefinition(
        info = @Info(
                title = "API for user-management app for EcoTracker app",
                version = "1.0.0",
                description = "This API is used as one of the microservices of EcoTracker app"
        )
)
@Tag(name = "Carriers", description = "Endpoints related to carrier management")
@RestController
@RequestMapping(path="/carriers")
@Validated
public class CarrierController {
    @Autowired
    private CarrierService carrierService;

    @Operation(summary = "Get all carriers", description = "Get a list of all carriers")
    @GetMapping
    public Iterable<Carrier> getCarriers() {
        return carrierService.getAllCarriers();
    }

    @Operation(summary = "Get carrier by id", description = "Get a specific carrier searched by id")
    @GetMapping("/{id}")
    public Carrier getCarrierById(@PathVariable Long id) {
        return carrierService.getCarrier(id);
    }

    @Operation(summary = "Add a carrier", description = "Add new carrier")
    @PostMapping
    public ResponseEntity<String> addCarrier(@RequestBody CarrierDTO carrierDTO) {
        return carrierService.createCarrier(carrierDTO);
    }

    @Operation(summary = "Update carrier", description = "Update already existing carrier with id")
    @PutMapping("/{id}")
    public Carrier updateCarrier(@PathVariable Long id, @RequestBody CarrierDTO carrierDTO) {
       return carrierService.updateCarrier(id, carrierDTO);
    }

    @Operation(summary = "Delete carrier", description = "Delete carrier")
    @DeleteMapping("/{id}")
    public void deleteCarrier(@PathVariable Long id) {
        carrierService.deleteCarrier(id);
    }

}


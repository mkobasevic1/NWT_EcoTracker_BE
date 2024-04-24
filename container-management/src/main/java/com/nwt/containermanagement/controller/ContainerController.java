package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.dto.ContainerDTO;
import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Container;
import com.nwt.containermanagement.service.ContainerService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@OpenAPIDefinition(
        info = @Info(
                title = "API for container-management microservice for EcoTracker app",
                version = "1.0.0",
                description = "This API is used as one of the microservices of EcoTracker app"
        )
)

@Tag(name = "Containers", description = "Endpoints related to container management")
@RestController
@RequestMapping("/containers")
public class ContainerController {
    @Autowired
    private ContainerService containerService;

    @Operation(summary = "Get all containers", description = "Get a list of all containers")
    @GetMapping
    public Iterable<Container> getAllContainers() {
        return containerService.getAllContainers();
    }

    @Operation(summary = "Get container by id", description = "Get a specific container seached by id")
    @GetMapping("/{id}")
    public Container getContainerById(@PathVariable Long id) {
        return containerService.getContainer(id);
    }

    @Operation(summary = "Add a container", description = "Add new container")
    @PostMapping
    public ResponseEntity<String> addContainer(@RequestBody ContainerDTO containerDTO) {
        return containerService.createContainer(containerDTO);
    }

    @Operation(summary = "Update container", description = "Update already existing container with id")
    @PutMapping("/{id}")
    public Container updateContainer(@PathVariable Long id, @RequestBody ContainerDTO containerDTO) {
        return containerService.updateContainer(id,containerDTO);
    }

    @Operation(summary = "Delete container", description = "Delete container")
    @DeleteMapping("/{id}")
    public void deleteContainer(@PathVariable Long id) {
        containerService.deleteContainer(id);
    }

    @Operation(summary = "Add product", description = "Add a new product to the container")
    @PostMapping("/{containerId}/products")
    public ContainerDTO addProductToContainer(@PathVariable Long containerId, @RequestBody ProductDTO productDTO) {
        return containerService.addProductToContainer(containerId, productDTO);
    }
    @Operation(summary = "Empty container", description = "Empty container with id")
    @PostMapping("/{containerId}/empty")
    public ResponseEntity<String> emptyContainer(@PathVariable Long containerId) {
        return containerService.emptyContainer(containerId);
    }
}

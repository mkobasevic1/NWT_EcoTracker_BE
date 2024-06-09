package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.dto.ContainerDTO;
import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Container;
import com.nwt.containermanagement.model.Product;
import com.nwt.containermanagement.service.ContainerService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @Operation(summary = "Get waiting containers", description = "Get containters ready for pick up")
    @GetMapping("/full")
    public Iterable<Container> getFullContainers() {
        return containerService.getFullContainers();
    }

    @Operation(summary = "Get containers for company", description = "Get containters for one company")
    @GetMapping("/company/{companyId}")
    public Iterable<Container> getCompanyContainers(@PathVariable String companyId) {
        return containerService.getCompanyContainers(companyId);
    }

    @Operation(summary = "Add a container", description = "Add new container")
    @PostMapping
    public Container addContainer(@RequestBody ContainerDTO containerDTO) {
        return containerService.createContainer(containerDTO);
    }

    @Operation(summary = "Update container", description = "Update already existing container with id")
    @PutMapping("/{id}")
    public Container updateContainer(@PathVariable Long id, @RequestBody ContainerDTO containerDTO) {
        return containerService.updateContainer(id,containerDTO);
    }

    @Operation(summary = "Change container's status", description = "Change container's status")
    @PutMapping("/{id}/status")
    public Container updateContainerStauts(@PathVariable Long id,@RequestBody int status) {
        return containerService.changeStatus(id,status);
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

    @GetMapping("/{containerId}/empty")
    public Float emptyContainer(@PathVariable Long containerId) {
        return containerService.emptyContainer(containerId);
    }

    @Operation(summary = "Get products", description = "Get all products from the container")
    @GetMapping("/{containerId}/products")
    public List<Product> getProducts(@PathVariable Long containerId) {
        return containerService.getProductsFromContainer(containerId);
    }

    @Operation(summary = "Get container's address by id", description = "Get a container name seached by id")
    @GetMapping("/{id}/address")
    public ResponseEntity<String> getContainerAddressById(@PathVariable Long id) {
        return ResponseEntity.ok(containerService.getContainer(id).getAddress());
    }
}

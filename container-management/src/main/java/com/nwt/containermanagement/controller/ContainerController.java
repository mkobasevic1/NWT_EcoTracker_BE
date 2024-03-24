package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.dto.ContainerDTO;
import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Container;
import com.nwt.containermanagement.service.ContainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/containers")
public class ContainerController {
    @Autowired
    private ContainerService containerService;

    @GetMapping
    public Iterable<Container> getAllContainers() {
        return containerService.getAllContainers();
    }

    @GetMapping("/{id}")
    public Container getContainerById(@PathVariable Long id) {
        return containerService.getContainer(id);
    }

    @PostMapping
    public Container addContainer(@RequestBody ContainerDTO containerDTO) {
        return containerService.createContainer(containerDTO);
    }

    @PutMapping("/{id}")
    public Container updateContainer(@PathVariable Long id, @RequestBody ContainerDTO containerDTO) {
        return containerService.updateContainer(id,containerDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteContainer(@PathVariable Long id) {
        containerService.deleteContainer(id);
    }

    @PostMapping("/{containerId}/products")
    public ContainerDTO addProductToContainer(@PathVariable Long containerId, @RequestBody ProductDTO productDTO) {
        return containerService.addProductToContainer(containerId, productDTO);
    }
}

package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.model.Container;
import com.nwt.containermanagement.repository.ContainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/containers")
public class ContainerController {
    @Autowired
    private ContainerRepository containerRepository;

    @GetMapping
    public Iterable<Container> getAllContainers() {
        return containerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Container getContainerById(@PathVariable Long id) {
        Optional<Container> container = containerRepository.findById(id);
        return container.orElse(null);
    }

    @PostMapping
    public Container addContainer(@RequestBody Container container) {
        return containerRepository.save(container);
    }

    @PutMapping("/{id}")
    public Container updateContainer(@PathVariable Long id, @RequestBody Container container) {
        if (!containerRepository.existsById(id)) {
            return null; // Handle case where container with given ID doesn't exist
        }
        container.setId(id); // Ensure the ID from path variable is set to the entity
        return containerRepository.save(container);
    }

    @DeleteMapping("/{id}")
    public void deleteContainer(@PathVariable Long id) {
        containerRepository.deleteById(id);
    }
}

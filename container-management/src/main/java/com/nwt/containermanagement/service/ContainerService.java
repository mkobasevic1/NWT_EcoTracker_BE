package com.nwt.containermanagement.service;

import com.nwt.containermanagement.dto.ContainerDTO;
import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Container;
import com.nwt.containermanagement.model.Product;
import com.nwt.containermanagement.repository.ContainerRepository;
import com.nwt.containermanagement.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ContainerService {
    @Autowired
    private ContainerRepository containerRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Validator validator;

    public ResponseEntity<String> createContainer(ContainerDTO containerDTO) {
        Errors errors = new BeanPropertyBindingResult(containerDTO, "container");
        validator.validate(containerDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        Container container = modelMapper.map(containerDTO, Container.class);
        containerRepository.save(container);
        return ResponseEntity.ok("Container created successfully");
    }

    public Iterable<Container> getAllContainers() {
        return containerRepository.findAll();
    }

    public Container getContainer( Long id) {
        Optional<Container> container = containerRepository.findById(id);
        return container.orElse(null);
    }

    public Container updateContainer(Long id, ContainerDTO containerDTO) {
        if (!containerRepository.existsById(id)) {
            return null; // Handle case where product with given ID doesn't exist
        }
        containerDTO.setId(id);
        Container container = modelMapper.map(containerDTO, Container.class);
        return containerRepository.save(container);
    }

    public void deleteContainer(Long id) {
        containerRepository.deleteById(id);
    }

    public ContainerDTO addProductToContainer(Long containerId, ProductDTO productDTO) {
        Container container = containerRepository.findById(containerId).orElse(null);
        if (container == null) {
            // Handle case where container with given ID doesn't exist
            return null;
        }

        // Convert ProductDTO to Product entity
        Product product = modelMapper.map(productDTO, Product.class);

        product.setContainer(container);
        productRepository.save(product);

        // Add product to container
        List<Product> products = container.getProducts();
        products.add(product);
        container.setProducts(products);
        containerRepository.save(container);

        // Convert Container entity back to ContainerDTO and return
        return modelMapper.map(container, ContainerDTO.class);
    }

    public Float emptyContainer(Long containerId){
        Container container = containerRepository.findById(containerId).orElse(null);
        if (container == null) {
            return 0.F;
        }

        List<Product> products = container.getProducts();
        Float mass = 0.F;
        for(Product p : products){
            p.setContainer(null);
            mass+=p.getMass();
        };

        container.setProducts(new ArrayList<>());
        containerRepository.save(container);
        return mass;
    }

    public List<Product> getProductsFromContainer(Long containerId){
        Container container = containerRepository.findById(containerId).orElse(null);
        return container.getProducts();
    }
}

package com.nwt.containermanagement.service;

import com.nwt.containermanagement.controller.ProductController;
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
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import static java.lang.Integer.parseInt;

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

    public Container createContainer(ContainerDTO containerDTO) {
        Errors errors = new BeanPropertyBindingResult(containerDTO, "container");
        validator.validate(containerDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            throw new RuntimeException(String.valueOf(ResponseEntity.badRequest().body(body)));
        }
        Container container = modelMapper.map(containerDTO, Container.class);
        return containerRepository.save(container);
    }

    public Iterable<Container> getAllContainers() {
        return containerRepository.findAll();
    }

    public Iterable<Container> getFullContainers() {
        Collection<Container> fullContainers = new ArrayList<Container>();
        containerRepository.findAll().forEach((c ->{
            if(c.getStatus()==1){
                fullContainers.add(c);
            }
        }));
        return fullContainers;
    }

    public Iterable<Container> getCompanyContainers(String companyId) {
        Collection<Container> companyContainers = new ArrayList<Container>();
        containerRepository.findAll().forEach((c ->{
            if(c.getStatus()==0 && c.getCompanyId() == companyId){
                companyContainers.add(c);
            }
        }));
        return companyContainers;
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

    public Container changeStatus(Long id, int status) {
        if (!containerRepository.existsById(id)) {
            return null; // Handle case where product with given ID doesn't exist
        }
        Optional<Container> container = containerRepository.findById(id);
        container.get().setStatus(status);
        return containerRepository.save(container.get());
    }

    public void deleteContainer(Long id) {
        containerRepository.deleteById(id);
    }

    public ContainerDTO addProductToContainer(Long containerId, ProductDTO productDTO) {
        Container container = containerRepository.findById(containerId).orElse(null);
        if(container == null){
            return null;
        }

        productDTO.setContainerId(containerId);
        Product product = modelMapper.map(productDTO, Product.class);
        productRepository.save(product);

        List<Product> products = container.getProducts();
        products.add(product);
        container.setProducts(products);
        container.setOccupancy((int)(container.getOccupancy() + (product.getMass() / container.getCapacity()) * 100));
        containerRepository.save(container);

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
            productRepository.save(p);
        };

        container.setProducts(new ArrayList<>());
        container.setStatus(0);
        container.setOccupancy(0);
        containerRepository.save(container);
        return mass;
    }

    public List<Product> getProductsFromContainer(Long containerId){
        Container container = containerRepository.findById(containerId).orElse(null);
        return container.getProducts();
    }
}

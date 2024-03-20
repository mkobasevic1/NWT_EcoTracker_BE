package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.model.ProductType;
import com.nwt.containermanagement.repository.ProductTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/product-types")
public class ProductTypeController {

    @Autowired
    private ProductTypeRepository productTypeRepository;

    @GetMapping
    public Iterable<ProductType> getAllProductTypes() {
        return productTypeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ProductType getProductTypeById(@PathVariable Long id) {
        return productTypeRepository.findById(id).orElse(null);
    }

    @PostMapping
    public ProductType addProductType(@RequestBody ProductType productType) {
        return productTypeRepository.save(productType);
    }

    @PutMapping("/{id}")
    public ProductType updateProductType(@PathVariable Long id, @RequestBody ProductType productType) {
        if (!productTypeRepository.existsById(id)) {
            return null; // Handle case where product type with given ID doesn't exist
        }
        productType.setId(id); // Ensure the ID from path variable is set to the entity
        return productTypeRepository.save(productType);
    }

    @DeleteMapping("/{id}")
    public void deleteProductType(@PathVariable Long id) {
        productTypeRepository.deleteById(id);
    }
}

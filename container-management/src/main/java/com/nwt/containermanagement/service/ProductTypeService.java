package com.nwt.containermanagement.service;

import com.nwt.containermanagement.model.ProductType;
import com.nwt.containermanagement.repository.ProductTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
public class ProductTypeService {
    @Autowired
    private ProductTypeRepository productTypeRepository;

    public Iterable<ProductType> getProductTypes() {
        return productTypeRepository.findAll();
    }

    public ProductType getProductTypeById(Long id) {
        return productTypeRepository.findById(id).orElse(null);
    }

    public ProductType addProductType(ProductType productType) {
        return productTypeRepository.save(productType);
    }

    public ProductType updateProductType(Long id, ProductType productType) {
        if (!productTypeRepository.existsById(id)) {
            return null; // Handle case where product type with given ID doesn't exist
        }
        productType.setId(id); // Ensure the ID from path variable is set to the entity
        return productTypeRepository.save(productType);
    }

    public void deleteProductType(Long id) {
        productTypeRepository.deleteById(id);
    }
}

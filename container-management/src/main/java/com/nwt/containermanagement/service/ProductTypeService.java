package com.nwt.containermanagement.service;

import com.nwt.containermanagement.model.ProductType;
import com.nwt.containermanagement.repository.ProductTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

@Service
public class ProductTypeService {
    @Autowired
    private ProductTypeRepository productTypeRepository;
    @Autowired
    private Validator validator;

    public Iterable<ProductType> getProductTypes() {
        return productTypeRepository.findAll();
    }

    public ProductType getProductTypeById(Long id) {
        return productTypeRepository.findById(id).orElse(null);
    }

    public ResponseEntity<String> addProductType(ProductType productType) {
        Errors errors = new BeanPropertyBindingResult(productType, "productType");
        validator.validate(productType,errors);
        if (errors.hasErrors()) {
            FieldError fieldError = errors.getFieldError("name");
            String body = "Validation failed: ";
            if(fieldError != null){
                body += fieldError.getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }

        productTypeRepository.save(productType);
        return ResponseEntity.ok("Product type created successfully");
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

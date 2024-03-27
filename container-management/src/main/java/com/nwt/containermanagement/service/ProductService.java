package com.nwt.containermanagement.service;

import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Product;
import com.nwt.containermanagement.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private Validator validator;

    public ResponseEntity<String> createProduct(ProductDTO productDTO) {
        Errors errors = new BeanPropertyBindingResult(productDTO, "productType");
        validator.validate(productDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        Product product = modelMapper.map(productDTO, Product.class);
        productRepository.save(product);
        return ResponseEntity.ok("Product created successfully");
    }

    public Iterable<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProduct( Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElse(null);
    }

    public Product updateProduct(Long id, ProductDTO productDTO) {
        if (!productRepository.existsById(id)) {
            return null; // Handle case where product with given ID doesn't exist
        }
        productDTO.setId(id);
        Product product = modelMapper.map(productDTO, Product.class);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}

package com.nwt.containermanagement.service;

import com.nwt.containermanagement.dto.ProductDTO;
import com.nwt.containermanagement.model.Product;
import com.nwt.containermanagement.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Product createProduct(ProductDTO productDTO) {
        Product product = modelMapper.map(productDTO, Product.class);

        return productRepository.save(product);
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

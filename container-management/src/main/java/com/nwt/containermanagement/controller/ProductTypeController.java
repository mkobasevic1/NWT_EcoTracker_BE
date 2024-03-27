package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.model.ProductType;
import com.nwt.containermanagement.service.ProductTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@Tag(name="Product Types", description="Endpoints for types of products")
@RestController
@RequestMapping(path="/product-types")
public class ProductTypeController {

    @Autowired
    private ProductTypeService productTypeService;

    @Operation(summary = "Get all product types", description = "Get array of all product types")
    @GetMapping
    public Iterable<ProductType> getAllProductTypes() {
        return productTypeService.getProductTypes();
    }

    @Operation(summary = "Get product type by id", description = "Get a specific product type by id")
    @GetMapping("/{id}")
    public ProductType getProductTypeById(@PathVariable Long id) {
        return productTypeService.getProductTypeById(id);
    }

    @Operation(summary = "Add product type", description = "Add new product type")
    @PostMapping
    public ResponseEntity<String> addProductType(@RequestBody ProductType productType) {
        return productTypeService.addProductType(productType);
    }

    @Operation(summary = "Update product type", description = "Update already existing product type")
    @PutMapping("/{id}")
    public ProductType updateProductType(@PathVariable Long id, @Valid @RequestBody ProductType productType) {
        return productTypeService.updateProductType(id,productType);
    }

    @Operation(summary = "Delete product type", description = "Delete product type by id")
    @DeleteMapping("/{id}")
    public void deleteProductType(@PathVariable Long id) {
        productTypeService.deleteProductType(id);
    }
}

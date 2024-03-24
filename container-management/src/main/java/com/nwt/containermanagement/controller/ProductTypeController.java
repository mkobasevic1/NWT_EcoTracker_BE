package com.nwt.containermanagement.controller;

import com.nwt.containermanagement.model.ProductType;
import com.nwt.containermanagement.service.ProductTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/product-types")
public class ProductTypeController {

    @Autowired
    private ProductTypeService productTypeService;

    @GetMapping
    public Iterable<ProductType> getAllProductTypes() {
        return productTypeService.getProductTypes();
    }

    @GetMapping("/{id}")
    public ProductType getProductTypeById(@PathVariable Long id) {
        return productTypeService.getProductTypeById(id);
    }

    @PostMapping
    public ProductType addProductType(@RequestBody ProductType productType) {
        return productTypeService.addProductType(productType);
    }

    @PutMapping("/{id}")
    public ProductType updateProductType(@PathVariable Long id, @RequestBody ProductType productType) {
        return productTypeService.updateProductType(id,productType);
    }

    @DeleteMapping("/{id}")
    public void deleteProductType(@PathVariable Long id) {
        productTypeService.deleteProductType(id);
    }
}

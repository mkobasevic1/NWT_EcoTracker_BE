package com.nwt.containermanagement.repository;

import com.nwt.containermanagement.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {

    Product findById(long id);
}

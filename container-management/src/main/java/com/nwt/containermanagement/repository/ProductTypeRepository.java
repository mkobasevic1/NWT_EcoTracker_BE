package com.nwt.containermanagement.repository;

import com.nwt.containermanagement.model.ProductType;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductTypeRepository extends CrudRepository<ProductType, Long> {

}

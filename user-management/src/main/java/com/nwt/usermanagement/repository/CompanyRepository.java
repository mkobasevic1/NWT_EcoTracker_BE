package com.nwt.usermanagement.repository;


import com.nwt.usermanagement.model.Company;
import org.springframework.data.repository.CrudRepository;

public interface CompanyRepository extends CrudRepository<Company, Long> {
Company findById(long id);
}

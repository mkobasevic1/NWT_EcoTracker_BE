package com.nwt.usermanagement.service;

import com.nwt.usermanagement.dto.CompanyDTO;
import com.nwt.usermanagement.model.Company;
import com.nwt.usermanagement.repository.CompanyRepository;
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
public class CompanyService {
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Validator validator;

    public ResponseEntity<String> createCompany(CompanyDTO companyDTO) {
        Errors errors = new BeanPropertyBindingResult(companyDTO, "company");
        validator.validate(companyDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        Company company = modelMapper.map(companyDTO, Company.class);
        companyRepository.save(company);
        return ResponseEntity.ok("company created successfully");
    }
    public Iterable<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompany( Long id) {
        Optional<Company> company = companyRepository.findById(id);
        return company.orElse(null);
    }
    public Company updateCompany(Long id, CompanyDTO companyDTO) {
        if (!companyRepository.existsById(id)) {
            return null; // Handle case where product with given ID doesn't exist
        }
        companyDTO.setId(id);
        Company company = modelMapper.map(companyDTO, Company.class);
        return companyRepository.save(company);
    }
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }
}

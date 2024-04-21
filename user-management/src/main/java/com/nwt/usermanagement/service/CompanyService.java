package com.nwt.usermanagement.service;

import com.nwt.usermanagement.dto.CompanyDTO;
import com.nwt.usermanagement.model.Company;
import com.nwt.usermanagement.repository.CompanyRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Company createCompany(CompanyDTO companyDTO) {
        Company company = modelMapper.map(companyDTO, Company.class);

        return companyRepository.save(company);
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

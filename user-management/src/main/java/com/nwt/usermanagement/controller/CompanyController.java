package com.nwt.usermanagement.controller;

import com.nwt.usermanagement.dto.CompanyDTO;
import com.nwt.usermanagement.model.Company;
import com.nwt.usermanagement.service.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Companies", description = "Endpoints related to companies")
@RestController
@RequestMapping(path="/companies")
@Validated
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @Operation(summary = "Get all companies", description = "Get a list of all companies")
    @GetMapping
    public Iterable<Company> getCompanies() {
        return companyService.getAllCompanies();
    }

    @Operation(summary = "Get company by id", description = "Get a specific company by id")
    @GetMapping("/{id}")
    public Company getCompanyById(@PathVariable Long id) {
        return companyService.getCompany(id);
    }

    @Operation(summary = "Add company", description = "Add a new company")
    @PostMapping
    public Company addCompany(@Valid @RequestBody CompanyDTO companyDTO) {
        System.out.println("Hello, world!");
        return companyService.createCompany(companyDTO);
    }

    @Operation(summary = "Update company", description = "Update already existing company")
    @PutMapping("/{id}")
    public Company updateCompany(@PathVariable Long id, @RequestBody CompanyDTO companyDTO) {
       return companyService.updateCompany(id, companyDTO);
    }

    @Operation(summary = "Delete company", description = "Delete company with provided id")
    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
    }

}

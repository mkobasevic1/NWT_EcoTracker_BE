package com.nwt.usermanagement.service;


import com.nwt.usermanagement.model.Role;
import com.nwt.usermanagement.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.Validator;

@Service
public class RoleService {
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private Validator validator;

    public Iterable<Role> getRoles() {
        return roleRepository.findAll();
    }

    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public ResponseEntity<String> addRole(Role role) {
        Errors errors = new BeanPropertyBindingResult(role, "role");
        validator.validate(role,errors);
        if (errors.hasErrors()) {
            FieldError fieldError = errors.getFieldError("name");
            String body = "Validation failed: ";
            if(fieldError != null){
                body += fieldError.getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }

        roleRepository.save(role);
        return ResponseEntity.ok("Role created successfully");
    }

    public Role updateRole(Long id, Role role) {
        if (!roleRepository.existsById(id)) {
            return null; // Handle case where role with given ID doesn't exist
        }
        role.setId(id); // Ensure the ID from path variable is set to the entity
        return roleRepository.save(role);
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}

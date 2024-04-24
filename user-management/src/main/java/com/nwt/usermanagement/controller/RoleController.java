package com.nwt.usermanagement.controller;

import com.nwt.usermanagement.model.Role;
import com.nwt.usermanagement.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name="Roles", description="Endpoints for roles of users")
@RestController
@RequestMapping(path="/roles")
@Validated
public class RoleController {
    @Autowired
    private RoleService roleService;

    @Operation(summary = "Get all roles", description = "Get a list of all roles")
    @GetMapping
    public Iterable<Role> getRoles() {
        return roleService.getRoles();
    }

    @Operation(summary = "Get role by id", description = "Get a specific role by id")
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id);
    }

    @Operation(summary = "Add role", description = "Add new role")
    @PostMapping

    public ResponseEntity<String> addProductType(@RequestBody @Valid Role role, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body("Validation failed");
        }
        roleService.addRole(role);
        return ResponseEntity.ok("Role created successfully");
    }

       /*public Role addRole(@RequestBody Role role) {
        return roleService.addRole(role);
    }*/

    @Operation(summary = "Update role", description = "Update already existing role")
    @PutMapping("/{id}")
    public Role updateRole(@PathVariable Long id,  @Valid @RequestBody Role role) {
      return roleService.updateRole(id, role);
    }

    @Operation(summary = "Delete role", description = "Delete role by id")
    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
    }

}

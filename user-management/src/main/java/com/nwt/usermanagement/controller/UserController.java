package com.nwt.usermanagement.controller;

import com.nwt.usermanagement.dto.UserDTO;
import com.nwt.usermanagement.dto.UsernamePasswordDTO;
import com.nwt.usermanagement.model.User;
import com.nwt.usermanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name="Users", description="Endpoints related to users")
@RestController
@RequestMapping(path="/users")

public class UserController {
    @Autowired
    private UserService userService;

    @Operation(summary = "Get all users", description = "Get a list of all users")
    @GetMapping
    public Iterable<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @Operation(summary = "Get user by id", description = "Get a specific user by id")
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @Operation(summary = "Get user by username and password", description = "Get user by username and password")
    @PostMapping("/login")
    public User getUserByUsernameAndPassword(@RequestBody UsernamePasswordDTO usernamePasswordDTO) {
        return userService.getUserByUsernameAndPassword(usernamePasswordDTO);
    }

    @Operation(summary = "Add user", description = "Add a new user")
    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserDTO userDTO) {
        return userService.createUser(userDTO);
    }

    @Operation(summary = "Update user", description = "Update already existing user")
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
      return userService.updateUser(id, userDTO);
    }

    @Operation(summary = "Check if username exist", description = "Check if username exist")
    @PutMapping("/username")
    public Boolean checkUsername(@RequestBody String username) {
        return userService.checkUsernameExist(username);
    }

    @Operation(summary = "Delete user", description = "Delete user with provided id")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

}


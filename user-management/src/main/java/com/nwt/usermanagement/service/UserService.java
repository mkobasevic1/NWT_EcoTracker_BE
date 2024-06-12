package com.nwt.usermanagement.service;

import com.nwt.usermanagement.dto.UserDTO;
import com.nwt.usermanagement.dto.UsernamePasswordDTO;
import com.nwt.usermanagement.model.User;
import com.nwt.usermanagement.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.Validator;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;

import java.util.*;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Validator validator;
    public ResponseEntity<String> createUser(UserDTO userDTO) {
        Errors errors = new BeanPropertyBindingResult(userDTO, "user");
        validator.validate(userDTO,errors);
        if (errors.hasErrors()) {
            Optional<FieldError> fieldError = errors.getFieldErrors().stream().findFirst();
            String body = "Validation failed: ";
            if(fieldError.isPresent()){
                body += fieldError.get().getDefaultMessage();
            }
            return ResponseEntity.badRequest().body(body);
        }
        User user = modelMapper.map(userDTO, User.class);
        userRepository.save(user);
        return ResponseEntity.ok("User created successfully");
    }

    public Iterable<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUser( Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }

    public User getUserByUsernameAndPassword(UsernamePasswordDTO usernamePasswordDTO) {
        Iterable<User> users = userRepository.findAll();
        boolean found = false;
        Optional<User> foundUser = null;
        for (User user : users) {
            if (usernamePasswordDTO.getUsername().equals(user.getUsername()) && usernamePasswordDTO.getPassword().equals(user.getPassword())) {
                found = true;
                foundUser = Optional.of(user);
                break;
            }
        }

        return foundUser.orElse(null);
    }

    public User updateUser(Long id, UserDTO userDTO) {
        if (!userRepository.existsById(id)) {
            return null;
        }
        userDTO.setId(id);
        User user = modelMapper.map(userDTO, User.class);
        return userRepository.save(user);
    }

    public Boolean checkUsernameExist(String username) {
        List<User> all = ((Collection<User>) userRepository.findAll()).stream().filter((user -> {
            return Objects.equals(user.getUsername(), username);
        })).toList();
        return !all.isEmpty();
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}

package com.nwt.usermanagement.repository;

import com.nwt.usermanagement.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
User findById(long id);
}
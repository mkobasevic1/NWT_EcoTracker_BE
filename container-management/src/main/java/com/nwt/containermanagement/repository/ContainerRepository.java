package com.nwt.containermanagement.repository;

import com.nwt.containermanagement.model.Container;
import org.springframework.data.repository.CrudRepository;

public interface ContainerRepository extends CrudRepository<Container, Long> {

    Container findById(long id);
}
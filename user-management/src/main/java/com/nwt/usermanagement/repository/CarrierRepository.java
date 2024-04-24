package com.nwt.usermanagement.repository;


import com.nwt.usermanagement.model.Carrier;
import org.springframework.data.repository.CrudRepository;

public interface CarrierRepository extends CrudRepository<Carrier, Long> {
Carrier findById(long id);
}

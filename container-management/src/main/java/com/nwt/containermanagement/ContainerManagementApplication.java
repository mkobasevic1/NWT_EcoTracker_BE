package com.nwt.containermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.validation.annotation.Validated;

@SpringBootApplication
@Validated
public class ContainerManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContainerManagementApplication.class, args);
	}

}

package com.coding.vehicle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@Configuration
@SpringBootApplication
@EntityScan(basePackages = "com.coding.vehicle.entity")
public class VehicleRentalSystemApplication {

	public static void main(String[] args) {

		SpringApplication.run(VehicleRentalSystemApplication.class, args);
	}

}

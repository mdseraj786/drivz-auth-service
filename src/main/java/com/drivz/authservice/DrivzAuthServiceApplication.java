package com.drivz.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class DrivzAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DrivzAuthServiceApplication.class, args);
	}

}

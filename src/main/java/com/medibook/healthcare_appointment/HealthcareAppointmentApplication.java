package com.medibook.healthcare_appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class HealthcareAppointmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthcareAppointmentApplication.class, args);
	}

}

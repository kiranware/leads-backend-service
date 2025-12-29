package com.kiran.leadsbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class LeadsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(LeadsBackendApplication.class, args);

		//System.out.println(new BCryptPasswordEncoder().encode("admin123"));
		//System.out.println(new BCryptPasswordEncoder().encode("agent123"));

	}

}

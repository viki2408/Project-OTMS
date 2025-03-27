package com.example.OTMS_Backend;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class OtmsBackendApplication extends SpringBootServletInitializer {

	private static final Logger logger = LoggerFactory.getLogger(OtmsBackendApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(OtmsBackendApplication.class, args);
		logger.info("Application Started Successfully!!");
	}
}

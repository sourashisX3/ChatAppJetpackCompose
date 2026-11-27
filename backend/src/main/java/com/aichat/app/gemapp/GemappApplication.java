package com.aichat.app.gemapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GemappApplication {

	public static void main(String[] args) {
		SpringApplication.run(GemappApplication.class, args);
	}

}

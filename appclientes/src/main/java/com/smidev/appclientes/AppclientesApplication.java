package com.smidev.appclientes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AppclientesApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppclientesApplication.class, args);
	}

}

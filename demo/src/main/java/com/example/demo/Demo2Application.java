package com.example.demo;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Demo2Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo2Application.class, args);
		System.out.println("Hello SpringBoot");
	}

	@Bean
	public OpenAPI getOpenAPI(){
		return new OpenAPI();
	}
}

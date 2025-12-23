package com.example.jdbc_swagger_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JdbcSwaggerSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(JdbcSwaggerSpringApplication.class, args);
		System.out.println("server started at port 8080");
	}

}

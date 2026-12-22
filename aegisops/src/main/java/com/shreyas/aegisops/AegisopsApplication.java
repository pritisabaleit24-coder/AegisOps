package com.shreyas.aegisops;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
public class AegisopsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AegisopsApplication.class, args);
	}

	@Bean
	CommandLineRunner checkDatabase(MongoTemplate mongoTemplate) {
		return args -> {
			System.out.println("=================================");
			System.out.println("DATABASE = " + mongoTemplate.getDb().getName());
			System.out.println("=================================");
		};
	}
}
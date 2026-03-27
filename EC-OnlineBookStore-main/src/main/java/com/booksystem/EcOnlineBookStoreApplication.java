package com.booksystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
@OpenAPIDefinition(
        info = @Info(
        title = "Ecommerc Book Store Management",
        version = "1.0",
        description = "Digital Book Store platform for managing books, users, and orders efficiently.",
        contact = @Contact(name ="Pramod Bhandare",email = "pramodbhandare94@gmail.com")))

@SpringBootApplication
@EnableCaching
public class EcOnlineBookStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcOnlineBookStoreApplication.class, args);
	}

}

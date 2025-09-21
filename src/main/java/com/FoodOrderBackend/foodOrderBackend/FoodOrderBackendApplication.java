package com.FoodOrderBackend.foodOrderBackend;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Food Order Backend API", 
        version = "1.0.0",
        description = "A scalable backend service for processing food delivery orders",
        contact = @Contact(
            name = "Food Order Backend Team",
            email = "support@foodorderbackend.com"
        )
    )
)
public class FoodOrderBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodOrderBackendApplication.class, args);
	}

}

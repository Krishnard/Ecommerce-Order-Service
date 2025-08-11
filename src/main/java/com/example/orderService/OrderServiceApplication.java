package com.example.orderService;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableDiscoveryClient // used to register the service with Eureka server
public class OrderServiceApplication {

	public static void main(String[] args) {
		
		Dotenv dotenv = Dotenv.configure().load();
		
		dotenv.entries().forEach( (DotenvEntry entry ) -> System.setProperty(entry.getKey() , entry.getValue()) );
		
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}

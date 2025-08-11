package com.example.orderService.Config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
    @LoadBalanced
    // Annotation to mark a RestTemplate, RestClient.Builder or WebClient.Builder bean to be configured to use a LoadBalancerClient.
    // In simple words it enables the client side load balancing
    // It intercepts the local service names and resolves them to the actual service instances registered in Eureka or any other service discovery mechanism.
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}



/*

Eureka Client > > Product_service

product_service = {10.0.0.12:8080, 10.0.0.13:8080, 10.0.0.14:8080, 10.0.0.15:8080, . . }

restTemplate.getForObject("http://product_service/api/products/1", ProductDTO.class);

product_service > Not a DNS name

@LoadBalanced --> this annotation will contact the Eureka server and get the list of instances of the product_service and pick one of them randomly or based on the load balancing strategy configured.

restTemplate.getForObject("http://10.0.0.13/api/products/1", ProductDTO.class);


 */

package com.example.orderService.Clients;

import com.example.orderService.DTO.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplate restTemplate;
    
    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    public ProductDTO getProductById(Long productId){
    
        /* RestTemplate restTemplate = restTemplateBuilder.build(); */
        // Should not hard code the url
        /* String url = "http://localhost:3000/api/products/" + productId; */
        // not recommended to hard code the url, use configuration properties instead > instead use eureka or service discovery
        
        String url = "http://ECOMMERCESPRING/api/products/" + productId;
        // ECOMMERCESPRING is the name of the service registered in Eureka
    
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url,ProductDTO.class);
        return response.getBody();
    }
    
    // do we need API gateway ??
    // here we don't need it,
    // It is used for 3rd party services or microservices communication
    
    
}

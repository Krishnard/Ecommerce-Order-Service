package com.example.orderService.Clients;

import com.example.orderService.DTO.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplateBuilder restTemplateBuilder;
    
    public ProductServiceClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplateBuilder = restTemplateBuilder;
    }
    
    public ProductDTO getProductById(Long productId){
    
        RestTemplate restTemplate = restTemplateBuilder.build();
        // Should not hard code the url
        String url = "http://localhost:3000/api/products/" + productId;
    
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url,ProductDTO.class);
        return response.getBody();
    }
    
    // do we need API gateway ??
    // here we don't need it,
    // It is used for 3rd party services or microservices communication
    
    
}

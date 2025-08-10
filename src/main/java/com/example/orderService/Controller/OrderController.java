package com.example.orderService.Controller;

import com.example.orderService.DTO.CreateOrderResponseDTO;
import com.example.orderService.DTO.OrderRequestDTO;
import com.example.orderService.Service.IOrderService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    
    private final IOrderService iOrderService;
    
    public OrderController(IOrderService iOrderService) {
        this.iOrderService = iOrderService;
    }
    
    
    @PostMapping
    public ResponseEntity<CreateOrderResponseDTO> createOrder (@RequestBody OrderRequestDTO orderRequestDTO){
        CreateOrderResponseDTO orderResponseDTO = iOrderService.createOrder(orderRequestDTO);
        
        return ResponseEntity.ok(orderResponseDTO);
    }
}

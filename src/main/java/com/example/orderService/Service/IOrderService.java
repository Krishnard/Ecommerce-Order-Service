package com.example.orderService.Service;

import com.example.orderService.DTO.CreateOrderResponseDTO;
import com.example.orderService.DTO.OrderRequestDTO;

public interface IOrderService {
    
    
    CreateOrderResponseDTO createOrder(OrderRequestDTO requestDTO);
}

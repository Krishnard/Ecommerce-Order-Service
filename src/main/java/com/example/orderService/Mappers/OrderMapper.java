package com.example.orderService.Mappers;

import com.example.orderService.DTO.CreateOrderResponseDTO;
import com.example.orderService.DTO.OrderRequestDTO;
import com.example.orderService.Entity.Order;
import com.example.orderService.Enums.OrderStatus;

public class OrderMapper {

    public static Order toEntity(OrderRequestDTO requestDTO){
    
        return Order.builder()
                .userId(requestDTO.getUserId())
                .orderStatus(OrderStatus.PENDING) // by default keep the order status as PENDING
                .build();
    
    }
    
    public static CreateOrderResponseDTO toCreateOrderResponseDTO(Order order){
        
        return CreateOrderResponseDTO.builder()
                .orderId(order.getUserId())
                .orderStatus(order.getOrderStatus())
                .build();
    }
}

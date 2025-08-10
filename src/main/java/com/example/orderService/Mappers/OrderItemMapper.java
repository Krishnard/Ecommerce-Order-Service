package com.example.orderService.Mappers;

import com.example.orderService.DTO.OrderItemRequestDTO;
import com.example.orderService.DTO.OrderRequestDTO;
import com.example.orderService.Entity.Order;
import com.example.orderService.Entity.OrderItems;

public class OrderItemMapper {
    public static OrderItems orderItemRequestToOrderItemEntity(OrderItemRequestDTO itemDto,Order order, double pricePerUnit, double finalPrice) {
    
        return OrderItems.builder()
                .productId(itemDto.getProductId())
                .order(order)
                .pricePerUnit(pricePerUnit)
                .totalPrice(finalPrice)
                .quantity(itemDto.getQuantity())
                .build();
    }
}

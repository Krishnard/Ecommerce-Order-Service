package com.example.orderService.DTO;

import com.example.orderService.Enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Getter
@Service
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderResponseDTO {

    private Long orderId;
    private OrderStatus orderStatus;

}

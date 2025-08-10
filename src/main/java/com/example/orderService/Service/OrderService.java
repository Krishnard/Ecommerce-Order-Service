package com.example.orderService.Service;

import com.example.orderService.Clients.ProductServiceClient;
import com.example.orderService.DTO.CreateOrderResponseDTO;
import com.example.orderService.DTO.OrderItemRequestDTO;
import com.example.orderService.DTO.OrderRequestDTO;
import com.example.orderService.DTO.ProductDTO;
import com.example.orderService.Entity.Order;
import com.example.orderService.Entity.OrderItems;
import com.example.orderService.Mappers.OrderItemMapper;
import com.example.orderService.Mappers.OrderMapper;
import com.example.orderService.Repository.IOrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService {
    
    private final IOrderRepository iOrderRepository;
    
    private final ProductServiceClient productServiceClient;
    
    public OrderService(IOrderRepository iOrderRepository, ProductServiceClient productServiceClient) {
        this.iOrderRepository = iOrderRepository;
        this.productServiceClient=productServiceClient;
    }
    
    @Override
    public CreateOrderResponseDTO createOrder(OrderRequestDTO requestDTO){
        
        // persist the order in the table > > orderRequestDto > > Order Entity
        Order order = OrderMapper.toEntity(requestDTO);
        
    
        List<OrderItems> itemsList = new ArrayList<>();
        
        for (OrderItemRequestDTO itemDTO: requestDTO.getItemDTOList()){
            
            // fetch product details for every item
            ProductDTO product = productServiceClient.getProductById(itemDTO.getProductId());
            double pricePerUnit = product.getPrice();
            double totalPrice = pricePerUnit * itemDTO.getQuantity();
            
            OrderItems orderItems = OrderItemMapper.orderItemRequestToOrderItemEntity(itemDTO,order,pricePerUnit,totalPrice);
            
            itemsList.add(orderItems);
            
        }
        
        order.setItemsList(itemsList);
        
        Order createdOrder = iOrderRepository.save(order);
        
        return OrderMapper.toCreateOrderResponseDTO(createdOrder);
        
    }
    
    // here we are making call to product service to get the product details every time we create an order
    // this is not a good practice, as it can lead to performance issues
    // later we will use concept of transactionality
    
   
}

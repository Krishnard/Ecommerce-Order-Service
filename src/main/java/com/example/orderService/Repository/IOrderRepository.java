package com.example.orderService.Repository;

import com.example.orderService.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IOrderRepository extends JpaRepository<Order, Long> {



}

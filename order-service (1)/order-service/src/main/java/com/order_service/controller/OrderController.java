package com.order_service.controller;

import com.order_service.constant.OrderStatus;
import com.order_service.entity.Order;
import com.order_service.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping()
    public Order createOrder(@RequestBody Order order){
        order.setStatus(OrderStatus.CREATED);
        return  orderRepository.save(order);
    }


    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ){
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(status);
        return orderRepository.save(order);
    }




}

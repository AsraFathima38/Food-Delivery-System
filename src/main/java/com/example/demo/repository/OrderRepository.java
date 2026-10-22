
package com.example.demo.repository;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Order;

@Repository
public class OrderRepository {

    private final IOrderRepository orderRepository;

    public OrderRepository(IOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order searchOrder(long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public void deleteOrder(long id) {
        orderRepository.deleteById(id);
    }
}

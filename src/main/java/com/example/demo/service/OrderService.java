
package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order addOrder(Order order) {
        return orderRepository.addOrder(order);
    }

    @Override
    public Order updateOrder(Order order) {
        return orderRepository.updateOrder(order);
    }

    @Override
    public Order searchOrder(long id) {
        return orderRepository.searchOrder(id);
    }

    @Override
    public void deleteOrder(long id) {
        orderRepository.deleteOrder(id);
    }
}

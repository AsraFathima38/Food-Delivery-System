
package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Order;
import com.example.demo.service.IOrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final IOrderService orderService;

    public OrderController(IOrderService orderService) {
        this.orderService = orderService;
    }

@PostMapping
public ResponseEntity<Order> addOrder(@RequestBody Order order) {
    Order savedOrder = orderService.addOrder(order);
    return ResponseEntity.ok(savedOrder);
}

    @PutMapping
    public ResponseEntity<String> updateOrder(@RequestBody Order order) {
        orderService.updateOrder(order);
        return ResponseEntity.ok("Order updated successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> searchOrder(@PathVariable long id) {
        Order order = orderService.searchOrder(id);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable long id) {
        Order order = orderService.searchOrder(id);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteOrder(id);
        return ResponseEntity.ok("Order deleted successfully");
    }
}

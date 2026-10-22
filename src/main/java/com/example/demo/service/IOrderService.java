
package com.example.demo.service;

import com.example.demo.model.Order;

public interface IOrderService {

    Order addOrder(Order order);

    Order updateOrder(Order order);

    Order searchOrder(long id);

    void deleteOrder(long id);
}

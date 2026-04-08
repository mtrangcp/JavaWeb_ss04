package com.restaurant.btvn.service;

import com.restaurant.btvn.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }

    public String createOrder(String orderInfo) {
        if (orderInfo == null || orderInfo.trim().isEmpty()) {
            return "Khong the tao don hang vi thong tin trong";
        }
        return orderRepository.saveOrder(orderInfo);
    }

    public String cancelOrder(Long id) {
        if (id <= 0) {
            return "ID don hang khong hop le";
        }
        return orderRepository.deleteOrderById(id);
    }

    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }
}

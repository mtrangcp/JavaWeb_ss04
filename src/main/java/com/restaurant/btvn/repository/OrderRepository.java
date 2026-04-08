package com.restaurant.btvn.repository;

import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {
    private final ConcurrentHashMap<Long, String> orders = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderRepository() {
        orders.put(1L, "Don hang so 1");
        orders.put(2L, "Don hang so 2");
        orders.put(3L, "Don hang so 3");
        idGenerator.set(4);
    }

    public String getOrderById(Long id) {
        if (orders.containsKey(id)) {
            return orders.get(id);
        }
        return "Khong tim thay don hang voi ID: " + id;
    }

    public String saveOrder(String orderInfo) {
        Long newId = idGenerator.getAndIncrement();
        orders.put(newId, orderInfo);
        return "Da tao don hang moi voi ID: " + newId + " - Noi dung: " + orderInfo;
    }

    public String deleteOrderById(Long id) {
        if (orders.containsKey(id)) {
            orders.remove(id);
            return "Da huy don hang co ID: " + id;
        }
        return "Khong tim thay don hang de huy voi ID: " + id;
    }

    public String getAllOrders() {
        if (orders.isEmpty()) {
            return "Chua co don hang nao";
        }
        return "Danh sach don hang: " + orders.toString();
    }
}

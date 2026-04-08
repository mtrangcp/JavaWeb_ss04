package com.restaurant.btvn.controller;

import com.restaurant.btvn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Controller
@RequestMapping("/bai5/orders")
public class LegacyController {
    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrderById(@PathVariable Long id) {
        String result = orderService.getOrderById(id);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestParam("info") String orderInfo) {
        String result = orderService.createOrder(orderInfo);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelOrder(@PathVariable Long id) {
        String result = orderService.cancelOrder(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<String> getAllOrders() {
        String result = orderService.getAllOrders();
        return ResponseEntity.ok(result);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        if (ex.getName().equals("id")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Loi: ID don hang phai la mot so nguyen. Ban da nhap: " + ex.getValue());
        }
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Loi dinh dang du lieu");
    }
}

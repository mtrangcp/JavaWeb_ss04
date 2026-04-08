package com.restaurant.btvn3;

import com.restaurant.btvn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// Trong cách A, số 5 nằm ở thành phần đường dẫn (URI Path), là một phần của URL trước dấu hỏi chấm.
// Trong cách B, số 5 nằm ở thành phần chuỗi truy vấn (Query String), sau dấu hỏi chấm dưới dạng key=value.
// Để lấy thông tin chi tiết của một đơn hàng cụ thể theo ID, cách A sử dụng @PathVariable là phù hợp hơn
// vì nó tuân theo chuẩn RESTful, thể hiện rõ ràng rằng ID là một phần định danh của tài nguyên.
// Cách B với @RequestParam thường dùng cho các tham số lọc, phân trang hoặc tùy chọn không bắt buộc,
// không phải để xác định duy nhất một đối tượng. Vì vậy, chọn cách A.


@Controller
public class LegacyController3 {
    private final OrderService orderService;

    @Autowired
    public LegacyController3(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/bai1/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(
                    name = "category",
                    required = false,
                    defaultValue = "chay"
            ) String category
    ) {
        return "Hien thi thuc don cho loai: " + category;
    }

    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return "Chi tiet don hang so " + id;
    }

}

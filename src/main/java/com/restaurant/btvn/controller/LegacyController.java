package com.restaurant.btvn.controller;

// Dữ liệu vào từ URL bao gồm hai tham số: category (chuỗi) và limit (số nguyên). Khi người dùng gửi yêu cầu GET
// đến /bai4/products, các tham số này được gửi qua query string. Controller nhận chúng bằng @RequestParam, sau đó
// sử dụng ModelMap để đẩy dữ liệu ra view. Category được đẩy ra với key là "category", limit được đẩy ra
// với key là "limit", và một message tự tạo với nội dung "Tìm kiếm thành công" được đẩy ra với key là "message".
// File view tương ứng là productList.jsp nằm trong thư mục /WEB-INF/views/. Tại đây, JSP sẽ sử dụng
// biểu thức EL ${...} để hiển thị giá trị của các key này lên trình duyệt.



import com.restaurant.btvn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LegacyController {
    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/bai4/orders")
    public String getAllOrders() {
        return "orderList";
    }

    @GetMapping("/bai4/orders/{id}")
    public String getOrderById(@PathVariable Long id) {
        return "orderDetail";
    }

    @GetMapping("/bai4/menu")
    public String getMenu(@RequestParam(name = "category", required = false, defaultValue = "chay") String category) {
        return "menuList";
    }

    // b4
    @GetMapping("/bai4/products")
    public String getProducts(
            @RequestParam("category") String category,
            @RequestParam("limit") int limit,
            ModelMap modelMap
    ) {
        modelMap.addAttribute("category", category)
                .addAttribute("limit", limit)
                .addAttribute("message", "Tìm kiếm thành công");
        return "productList";
    }

    //Khi người dùng cố tình gõ URL sai thành http://localhost:8080/bai4/products?category=chay&limit=abc
    // (limit là chữ thay vì số), hệ thống Tomcat sẽ ném ra lỗi: HTTP Status 400 – Bad Request
    // Spring không thể chuyển đổi chuỗi "abc" thành kiểu int, do đó ném ra ngoại lệ TypeMismatch.
    // Đây là lỗi yêu cầu từ client không hợp lệ.
}

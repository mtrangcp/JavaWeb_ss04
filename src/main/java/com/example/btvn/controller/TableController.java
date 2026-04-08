package com.example.btvn.controller;

import com.example.btvn.model.RestaurantTable;
import com.example.btvn.service.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/tables")
public class TableController {
    private final TableService tableService;
    @Autowired
    public TableController(TableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping("/list")
    public String filterTables(
            @RequestParam(name = "cap", required = false, defaultValue = "0") int capacity,
            ModelMap modelMap
    ) {
        try {
            List<RestaurantTable> tables = tableService.filterByCapacity(capacity);
            modelMap.addAttribute("tables", tables);
            modelMap.addAttribute("currentCapacity", capacity);
            modelMap.addAttribute("message", "Tìm thấy " + tables.size() + " bàn phù hợp");
        } catch (IllegalArgumentException e) {
            modelMap.addAttribute("error", e.getMessage());
            modelMap.addAttribute("tables", tableService.getAllTables());
            modelMap.addAttribute("currentCapacity", 0);
        }
        return "tableList";
    }

    @GetMapping("/view/{id}")
    public ModelAndView viewTableDetail(@PathVariable Long id) {
        ModelAndView mav = new ModelAndView("tableDetail");
        try {
            RestaurantTable table = tableService.getTableById(id);
            mav.addObject("table", table);
        } catch (RuntimeException e) {
            mav.addObject("error", e.getMessage());
        }
        return mav;
    }

    // 3. Cập nhật trạng thái bàn - @PostMapping (Form POST)
    @PostMapping("/update-status")
    public String updateStatus(
            @RequestParam("id") Long id,
            @RequestParam("status") String status,
            ModelMap modelMap
    ) {
        try {
            String result = tableService.updateTableStatus(id, status);
            modelMap.addAttribute("message", result);
        } catch (RuntimeException e) {
            modelMap.addAttribute("error", e.getMessage());
        }
        // Sau khi update, quay lại danh sách
        modelMap.addAttribute("tables", tableService.getAllTables());
        modelMap.addAttribute("currentCapacity", 0);
        return "tableList";
    }

    @PostMapping("/delete/{id}")
    public String deleteTable(@PathVariable Long id, ModelMap modelMap) {
        try {
            String result = tableService.deleteTable(id);
            modelMap.addAttribute("message", result);
        } catch (RuntimeException e) {
            modelMap.addAttribute("error", e.getMessage());
        }
        modelMap.addAttribute("tables", tableService.getAllTables());
        modelMap.addAttribute("currentCapacity", 0);
        return "tableList";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleTypeMismatch(MethodArgumentTypeMismatchException ex, ModelMap modelMap) {
        if (ex.getName().equals("id")) {
            modelMap.addAttribute("error", "ID bàn phải là một số nguyên. Bạn đã nhập: " + ex.getValue());
        } else {
            modelMap.addAttribute("error", "Định dạng dữ liệu không hợp lệ");
        }
        modelMap.addAttribute("tables", tableService.getAllTables());
        modelMap.addAttribute("currentCapacity", 0);
        return "tableList";
    }

}

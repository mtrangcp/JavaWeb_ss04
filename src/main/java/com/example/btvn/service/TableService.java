package com.example.btvn.service;

import com.example.btvn.model.RestaurantTable;
import com.example.btvn.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TableService {
    private TableRepository tableRepository;
    @Autowired
    public TableService(TableRepository tableRepository) {
        this.tableRepository = tableRepository;
    }

    public List<RestaurantTable> filterByCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Sức chứa không thể là số âm");
        }
        if (capacity == 0) {
            return tableRepository.findAll();
        }
        return tableRepository.findAll().stream()
                .filter(table -> table.getCapacity() >= capacity)
                .collect(Collectors.toList());
    }

    public RestaurantTable getTableById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn với ID: " + id));
    }

    public String updateTableStatus(Long id, String newStatus) {
        RestaurantTable table = getTableById(id);
        String oldStatus = table.getStatus();

        if (oldStatus.equals(newStatus)) {
            return "Bàn đã ở trạng thái " + newStatus + " rồi";
        }

        table.setStatus(newStatus);
        tableRepository.update(table);
        return "Đã chuyển bàn " + table.getTableName() + " từ " + oldStatus + " sang " + newStatus;
    }

    public String deleteTable(Long id) {
        RestaurantTable table = getTableById(id);

        if ("Đang sử dụng".equals(table.getStatus())) {
            throw new IllegalStateException("Không thể xóa bàn đang có khách. Vui lòng chuyển trạng thái thành 'Trống' trước.");
        }

        tableRepository.deleteById(id);
        return "Đã xóa bàn " + table.getTableName() + " thành công";
    }

    public List<RestaurantTable> getAllTables() {
        return tableRepository.findAll();
    }

}

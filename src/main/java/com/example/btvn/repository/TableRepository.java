package com.example.btvn.repository;

import com.example.btvn.model.RestaurantTable;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TableRepository {
    private final List<RestaurantTable> tables = new ArrayList<>();
    private final AtomicLong tableId = new AtomicLong(5);

    public TableRepository() {
        tables.add(new RestaurantTable(1L, "Bàn 01", 2, "Trống"));
        tables.add(new RestaurantTable(2L, "Bàn 02", 4, "Đang sử dụng"));
        tables.add(new RestaurantTable(3L, "Bàn 03", 6, "Trống"));
        tables.add(new RestaurantTable(4L, "Bàn VIP 01", 8, "Trống"));
        tables.add(new RestaurantTable(5L, "Bàn 04", 4, "Đang sử dụng"));
    }

    public List<RestaurantTable> findAll() {
        return tables;
    }

    public RestaurantTable findById(Long id) {
        return tables.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean update(RestaurantTable restaurantTable) {
        for (int i = 0; i < tables.size(); i++) {
            if ( tables.get(i).getId().equals(restaurantTable.getId())) {
                tables.set(i, restaurantTable);
                return true;
            }
        }
        return false;
    }

    public boolean deleteById(Long id) {
        return tables.removeIf(t -> t.getId().equals(id));
    }

    public RestaurantTable addTable(RestaurantTable table) {
        table.setId(tableId.incrementAndGet());
        tables.add(table);
        return table;
    }
}

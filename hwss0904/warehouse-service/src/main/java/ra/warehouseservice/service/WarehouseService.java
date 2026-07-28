package ra.warehouseservice.service;

import ra.warehouseservice.dto.response.WarehouseResponse;

public interface WarehouseService {
    WarehouseResponse getStockById(Long id);
    void updateStockById(Long id, Integer stockQuantity);
}

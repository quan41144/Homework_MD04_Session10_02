package ra.pharmacyservice.service.Impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.pharmacyservice.client.Warehouse;

@Service
@RequiredArgsConstructor
public class PharmacyManagementServiceImpl {
    private final Warehouse warehouse;
    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkWarehouseFallback")
    public Object callWarehouseService(Long id) {
        return warehouse.getWarehouseStockById(id);
    }
    public void sellWarehouse(Long id, Integer quantity) {
        warehouse.sellWarehouseStock(id, quantity);
    }
    public String checkWarehouseFallback(Long id, Exception e) {
        return "Không thể kết nối kho tổng. Hệ thống sẽ sử dụng dữ liệu tồn kho cục bộ để tiếp tục giao dịch";
    }
}

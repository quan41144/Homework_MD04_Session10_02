package ra.pharmacyservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "warehouseService", url = "http://localhost:8082")
public interface Warehouse {
    @GetMapping("/api/v1/warehouses/stock/{id}")
    String getWarehouseStockById(@PathVariable Long id);
    @PutMapping("/api/v1/warehouses/sell/{id}/{stock}")
    void sellWarehouseStock(@PathVariable Long id, @PathVariable Integer stock);
}

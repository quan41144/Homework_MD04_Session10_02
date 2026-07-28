package ra.warehouseservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.warehouseservice.dto.response.ApiResponse;
import ra.warehouseservice.service.WarehouseService;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/warehouses")
@RequiredArgsConstructor
public class WarehouseController {
    private final WarehouseService warehouseService;
    @GetMapping("/stock/{id}")
    public ResponseEntity<ApiResponse<?>> getWarehouseStock(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy thông tin tồn kho thành công!",
                warehouseService.getStockById(id),
                null,
                LocalDateTime.now()
        ), HttpStatus.OK);
    }
    @PutMapping("/sell/{id}/{stock}")
    public ResponseEntity<ApiResponse<?>> sellStock(@PathVariable Long id, @PathVariable("stock") Integer stockQuantity) {
        warehouseService.updateStockById(id, stockQuantity);
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Cập nhật tồn kho thành công!",
                null,
                null,
                LocalDateTime.now()
        ), HttpStatus.OK);
    }

}

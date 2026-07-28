package ra.warehouseservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderEvent {
    private Long orderId;
    private Long medicineId;
    private Integer quantity;
    private LocalDateTime timestamp;
}

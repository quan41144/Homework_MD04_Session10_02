package ra.warehouseservice.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ra.warehouseservice.dto.request.OrderEvent;

@Component
@Slf4j
public class OrderConsumer {
    @KafkaListener(topics = "medicine-stock-events", groupId = "warehouse-group")
    public void handleOrderEvent(OrderEvent orderEvent) {
        log.info("Nhận sự kiện từ kafka thành công!");
        log.info("OrderId: " + orderEvent.getOrderId());
        log.info("Medicine Id: " + orderEvent.getMedicineId());
        log.info("Quantity: " + orderEvent.getQuantity());
        log.info("Timestamp: " + orderEvent.getTimestamp());
    }
}

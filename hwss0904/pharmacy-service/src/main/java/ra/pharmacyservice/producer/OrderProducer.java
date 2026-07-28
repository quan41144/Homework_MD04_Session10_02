package ra.pharmacyservice.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ra.pharmacyservice.dto.request.OrderEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<Long, OrderEvent> kafkaTemplate;
    public void sendOrderEvent(OrderEvent orderEvent) {
        kafkaTemplate.send("medicine-stock-events", orderEvent.getOrderId(), orderEvent);
        log.info("OrderEvent sent to medicine-stock-events: OrderId = {} - medicineId = {}", orderEvent.getOrderId(), orderEvent.getMedicineId());
    }
}

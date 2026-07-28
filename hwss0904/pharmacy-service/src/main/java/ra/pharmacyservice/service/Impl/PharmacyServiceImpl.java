package ra.pharmacyservice.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ra.pharmacyservice.dto.request.OrderEvent;
import ra.pharmacyservice.dto.response.BillResponse;
import ra.pharmacyservice.entity.Pharmacy;
import ra.pharmacyservice.producer.OrderProducer;
import ra.pharmacyservice.repository.PharmacyRepository;
import ra.pharmacyservice.service.PharmacyService;

import java.time.LocalDateTime;
import java.util.UUID;

import static java.lang.System.currentTimeMillis;

@Service
@RequiredArgsConstructor
public class PharmacyServiceImpl implements PharmacyService {
    @Value("${app.branch-name}")
    private String branchName;
    @Value("${app.hotline}")
    private String hotline;
    @Value("${pharmacy.vat-rate}")
    private Double vatRate;
    private final PharmacyRepository pharmacyRepository;
    private final PharmacyManagementServiceImpl pharmacyManagementServiceImpl;
    private final OrderProducer orderProducer;

    @Override
    public void savePharmacy() {
        if (!pharmacyRepository.existsPharmacyByHotline(hotline)) {
            Pharmacy pharmacy = Pharmacy.builder()
                    .name(branchName)
                    .hotline(hotline)
                    .build();
            pharmacyRepository.save(pharmacy);
        }
    }

    @Override
    public BillResponse getBill(Double totalPrice) {
        Double vatAmount = vatRate * totalPrice;
        Double finalAmount = vatAmount + totalPrice;
        return BillResponse.builder()
                .totalPrice(totalPrice)
                .vatRate(vatRate)
                .vatAmount(vatAmount)
                .finalAmount(finalAmount)
                .build();
    }

    @Override
    public Object checkWarehouseStock(Long productId) {
        return pharmacyManagementServiceImpl.callWarehouseService(productId);
    }

    @Override
    public void sellWarehouseStock(Long id, Integer quantity) {
        pharmacyManagementServiceImpl.sellWarehouse(id, quantity);
        Long orderId = UUID.randomUUID().getMostSignificantBits();
        OrderEvent event = OrderEvent.builder()
                .orderId(orderId)
                .medicineId(id)
                .quantity(quantity)
                .timestamp(LocalDateTime.now())
                .build();
        orderProducer.sendOrderEvent(event);
    }

}

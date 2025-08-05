package deliveryProject.web;

import deliveryProject.DTO.CourierDto;
import deliveryProject.DTO.CourierRequestDTO;
import deliveryProject.DTO.CreateDeliveryRequest;
import deliveryProject.DTO.DeliveryDTO;
import deliveryProject.domain.DeliveryStatus;
import deliveryProject.feign.CourierServiceClient;
import deliveryProject.service.DeliveryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {
    private final DeliveryService deliveryService;
    private final CourierServiceClient courierServiceClient;

    @GetMapping("/test-feign/{id}")
    public String testFeign(@PathVariable Long id) {
        CourierDto courier = courierServiceClient.getCourierById(id);  // Динамический ID
        return "Ответ: " + courier.name();
    }

    @GetMapping("/couriers/{id}")
    public ResponseEntity<CourierDto> getCourier(@PathVariable Long id) {
        CourierDto courier = courierServiceClient.getCourierById(id);
        return ResponseEntity.ok(courier);
    }

    @PostMapping("/couriers/get")
    public ResponseEntity<CourierDto> getCourierPost(@RequestBody CourierRequestDTO request) {
        //валидация токена
        //courierServiceClient.validateToken();
        CourierDto courier = courierServiceClient.getCourierByIdPost(request);
        return ResponseEntity.ok(courier);
    }

    @PostMapping
    public ResponseEntity<DeliveryDTO> createDelivery(@Valid @RequestBody CreateDeliveryRequest request) {
        DeliveryDTO delivery = deliveryService.createDelivery(request);
        return new ResponseEntity<>(delivery, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryDTO> getDeliveryById(@PathVariable Long id) {
        DeliveryDTO delivery = deliveryService.getDeliveryById(id);
        return ResponseEntity.ok(delivery);
    }

    @GetMapping
    public ResponseEntity<List<DeliveryDTO>> getAllDeliveries() {
        List<DeliveryDTO> deliveries = deliveryService.getAllDeliveries();
        return ResponseEntity.ok(deliveries);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DeliveryDTO> updateDeliveryStatus(
            @PathVariable Long id,
            @RequestParam DeliveryStatus status) {
        DeliveryDTO delivery = deliveryService.updateDeliveryStatus(id, status);
        return ResponseEntity.ok(delivery);
    }
}
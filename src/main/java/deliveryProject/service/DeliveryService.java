package deliveryProject.service;

import deliveryProject.DTO.CreateDeliveryRequest;
import deliveryProject.DTO.DeliveryDTO;
import deliveryProject.domain.Delivery;
import deliveryProject.domain.DeliveryMapper;
import deliveryProject.domain.DeliveryStatus;
import deliveryProject.exception.ResourceNotFoundException;
import deliveryProject.feign.CourierServiceClient;
import deliveryProject.feign.OrderServiceClient;
import deliveryProject.repository.DeliveryRepository;
import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.naming.ServiceUnavailableException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryService {
    private final DeliveryRepository deliveryRepository;
    private final OrderServiceClient orderServiceClient;
    private final CourierServiceClient courierServiceClient;
    private final DeliveryMapper deliveryMapper;
    private Long id;
    private DeliveryStatus status;

    @Transactional
    public DeliveryDTO createDelivery(CreateDeliveryRequest request) {
        // Проверяем существование заказа и курьера
        validateOrderAndCourier(request.getOrderId(), request.getCourierId());

        Delivery delivery = Delivery.builder()
                .orderId(request.getOrderId())
                .courierId(request.getCourierId())
                .deliveryAddress(request.getDeliveryAddress())
                .deliveryStatus(DeliveryStatus.CREATED)
                .build();

        delivery = deliveryRepository.save(delivery);
        return deliveryMapper.toDTO(delivery);
    }

    public DeliveryDTO getDeliveryById(Long id) {
        return deliveryRepository.findById(id)
                .map(deliveryMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found with id: " + id));
    }

    public List<DeliveryDTO> getAllDeliveries() {
        return deliveryRepository.findAll().stream()
                .map(deliveryMapper::toDTO)
                .toList();
    }

    @Transactional
    public DeliveryDTO updateDeliveryStatus(Long id, DeliveryStatus status) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found with id: " + id));

        delivery.setDeliveryStatus(status);
        delivery = deliveryRepository.save(delivery);
        return deliveryMapper.toDTO(delivery);
    }

    private void validateOrderAndCourier(Long orderId, Long courierId)  {
        try {
            orderServiceClient.getOrderById(orderId);
            courierServiceClient.getCourierById(courierId);
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException(e.contentUTF8());
        }
        }
    }


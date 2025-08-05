package deliveryProject.DTO;

import lombok.Data;

@Data
public class CreateDeliveryRequest {
    private Long orderId;
    private Long courierId;
    private String deliveryAddress;
}

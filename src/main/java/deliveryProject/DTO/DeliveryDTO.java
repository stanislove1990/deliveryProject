package deliveryProject.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryDTO {
    private Long id;
    private Long orderId;
    private Long courierId;
    private String deliveryAddress;
    private String deliveryStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

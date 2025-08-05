package deliveryProject.DTO;

import deliveryProject.domain.TransportType;

public record CourierDto(
        Long id,
        String name,
        TransportType vehicleType,  // Тип транспорта (велосипед, авто и т.д.)
        boolean isAvailable  // Нужно ли проверять доступность для доставки
) {}

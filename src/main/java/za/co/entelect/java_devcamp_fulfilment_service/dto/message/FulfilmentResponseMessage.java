package za.co.entelect.java_devcamp_fulfilment_service.dto.message;

import za.co.entelect.java_devcamp_fulfilment_service.enums.OrderStatus;

public record FulfilmentResponseMessage(
        Long orderId,
        Long customerId,
        Long productId,
        String fulfilmentType,
        boolean checksPassed,
        OrderStatus status,
        String reason
) {
}
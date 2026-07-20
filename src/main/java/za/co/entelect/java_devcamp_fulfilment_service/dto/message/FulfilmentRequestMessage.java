package za.co.entelect.java_devcamp_fulfilment_service.dto.message;

public record FulfilmentRequestMessage(
        Long orderId,
        Long customerId,
        Long productId,
        String idNumber,
        String fulfilmentType
) {
}
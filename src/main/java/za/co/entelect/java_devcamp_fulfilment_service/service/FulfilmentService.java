package za.co.entelect.java_devcamp_fulfilment_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentResponseMessage;
import za.co.entelect.java_devcamp_fulfilment_service.enums.FulfilmentType;
import za.co.entelect.java_devcamp_fulfilment_service.enums.OrderStatus;
import za.co.entelect.java_devcamp_fulfilment_service.messaging.publisher.FulfilmentResponsePublisher;
import za.co.entelect.java_devcamp_fulfilment_service.service.checks.CustomerCheckChainFactory;
import za.co.entelect.java_devcamp_fulfilment_service.service.checks.CustomerCheckHandler;
import za.co.entelect.java_devcamp_fulfilment_service.service.checks.CustomerCheckResult;

@Service
@RequiredArgsConstructor
@Slf4j
public class FulfilmentService {

    private final CustomerCheckChainFactory customerCheckChainFactory;
    private final FulfilmentResponsePublisher responsePublisher;

    public void processFulfilmentRequest(FulfilmentRequestMessage message) {
        FulfilmentType fulfilmentType;

        try {
            fulfilmentType = FulfilmentType.from(message.fulfilmentType());
        } catch (IllegalArgumentException ex) {
            log.error("Unsupported fulfilment type. orderId={}, fulfilmentType={}", message.orderId(), message.fulfilmentType());

            publishFailedResponse(message, message.fulfilmentType(), "Unsupported fulfilment type");
            return;
        }

        log.info("Processing fulfilment request. orderId={}, customerId={}, fulfilmentType={}", message.orderId(),
                message.customerId(), fulfilmentType);

        CustomerCheckHandler chain = customerCheckChainFactory.createChain(fulfilmentType);
        CustomerCheckResult result = chain.handle(message);

        if (!result.passed()) {
            publishFailedResponse(message, fulfilmentType.name(), result.getDetailedReason());
            return;
        }

        publishPassedResponse(message, fulfilmentType.name(), result.reason());
    }





    private void publishPassedResponse(FulfilmentRequestMessage message, String fulfilmentType, String reason) {

        FulfilmentResponseMessage response =
                new FulfilmentResponseMessage(
                        message.orderId(),
                        message.customerId(),
                        message.productId(),
                        fulfilmentType,
                        true,
                        OrderStatus.CHECKS_PASSED,
                        reason
                );

        responsePublisher.publishFulfilmentResponse(response);
    }

    private void publishFailedResponse(FulfilmentRequestMessage message, String fulfilmentType, String reason) {

        FulfilmentResponseMessage response =
                new FulfilmentResponseMessage(
                        message.orderId(),
                        message.customerId(),
                        message.productId(),
                        fulfilmentType,
                        false,
                        OrderStatus.CHECKS_FAILED,
                        reason
                );

        responsePublisher.publishFulfilmentResponse(response);
    }
}
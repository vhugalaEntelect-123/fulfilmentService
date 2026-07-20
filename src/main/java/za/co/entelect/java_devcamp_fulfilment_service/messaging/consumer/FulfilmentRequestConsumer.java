package za.co.entelect.java_devcamp_fulfilment_service.messaging.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.service.FulfilmentService;

@Slf4j
@RequiredArgsConstructor
@Service
public class FulfilmentRequestConsumer {


    private final FulfilmentService fulfilmentService;

    @RabbitListener(queues = "fulfilment.request.queue")
    public void consumeFulfilmentRequest(FulfilmentRequestMessage message) {

        log.info("Received fulfilment request. orderId={}, customerId={}, productId={}",
                message.orderId(), message.customerId(), message.productId()
        );

        fulfilmentService.processFulfilmentRequest(message);
    }
}
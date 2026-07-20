package za.co.entelect.java_devcamp_fulfilment_service.messaging.publisher;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentResponseMessage;

@RequiredArgsConstructor
@Slf4j
@Service
public class FulfilmentResponsePublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publishFulfilmentResponse(FulfilmentResponseMessage response) {

        log.info(
                "Publishing fulfilment response. orderId={}, status={}, checksPassed={}",
                response.orderId(), response.status(), response.checksPassed()
        );

        rabbitTemplate.convertAndSend(
                "fulfilment.exchange",
                "fulfilment.response",
                response
        );
    }
}

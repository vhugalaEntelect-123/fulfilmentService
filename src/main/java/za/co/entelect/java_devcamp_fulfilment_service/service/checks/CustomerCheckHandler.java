package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;

@FunctionalInterface
public interface CustomerCheckHandler {

    CustomerCheckResult handle(FulfilmentRequestMessage message);
}

package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import za.co.entelect.java_devcamp_fulfilment_service.client.DhaClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.exception.DhaIdNumberNotFoundException;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.LivingStatus;

public class DhaLivingStatusCheckHandler extends BaseCustomerCheckHandler {

    private final DhaClient dhaClient;

    public DhaLivingStatusCheckHandler(
            DhaClient dhaClient,
            CustomerCheckHandler next
    ) {
        super(next);
        this.dhaClient = dhaClient;
    }

    @Override
    protected CustomerCheckResult evaluate(FulfilmentRequestMessage message) {
        try {
            LivingStatus livingStatus = dhaClient.getLivingStatus(message.idNumber());
            boolean passed = LivingStatus.LivingStatusEnum.ALIVE == livingStatus.getLivingStatus();

            if (!passed) {
                return CustomerCheckResult.failed(CheckFailureReason.DHA_LIVING_STATUS_FAILED);
            }

            return CustomerCheckResult.passed("Living status check passed");
        } catch (DhaIdNumberNotFoundException ex) {
            return CustomerCheckResult.failed(CheckFailureReason.DHA_ID_NUMBER_NOT_FOUND, ex.getMessage());
        }
    }
}

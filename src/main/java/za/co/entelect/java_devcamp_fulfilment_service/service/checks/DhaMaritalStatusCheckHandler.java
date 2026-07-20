package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import za.co.entelect.java_devcamp_fulfilment_service.client.DhaClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.exception.DhaIdNumberNotFoundException;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.MaritalStatusEnum;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.MaritalStatusResponse;

public class DhaMaritalStatusCheckHandler extends BaseCustomerCheckHandler {

    private final DhaClient dhaClient;

    public DhaMaritalStatusCheckHandler(
            DhaClient dhaClient,
            CustomerCheckHandler next
    ) {
        super(next);
        this.dhaClient = dhaClient;
    }

    @Override
    protected CustomerCheckResult evaluate(FulfilmentRequestMessage message) {
        try {
            MaritalStatusResponse maritalStatus = dhaClient.getMaritalStatus(message.idNumber());

            boolean passed = maritalStatus.getCurrentStatus() != null
                    && maritalStatus.getCurrentStatus().getStatus() == MaritalStatusEnum.MARRIED;

            if (!passed) {
                return CustomerCheckResult.failed(CheckFailureReason.DHA_MARITAL_STATUS_FAILED);
            }

            return CustomerCheckResult.passed("Marital status check passed");
        } catch (DhaIdNumberNotFoundException ex) {
            return CustomerCheckResult.failed(CheckFailureReason.DHA_ID_NUMBER_NOT_FOUND, ex.getMessage());
        }
    }
}

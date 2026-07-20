package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import za.co.entelect.java_devcamp_fulfilment_service.client.DhaClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.exception.DhaIdNumberNotFoundException;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.DuplicateIDDocumentCheck;

public class DhaDuplicateIdCheckHandler extends BaseCustomerCheckHandler {

    private final DhaClient dhaClient;

    public DhaDuplicateIdCheckHandler(
            DhaClient dhaClient,
            CustomerCheckHandler next
    ) {
        super(next);
        this.dhaClient = dhaClient;
    }

    @Override
    protected CustomerCheckResult evaluate(FulfilmentRequestMessage message) {
        try {
            DuplicateIDDocumentCheck duplicateId = dhaClient.getDuplicateIdStatus(message.idNumber());
            boolean passed = !duplicateId.getHasDuplicateId();

            if (!passed) {
                return CustomerCheckResult.failed(CheckFailureReason.DHA_DUPLICATE_ID_FAILED);
            }

            return CustomerCheckResult.passed("Duplicate ID check passed");
        } catch (DhaIdNumberNotFoundException ex) {
            return CustomerCheckResult.failed(CheckFailureReason.DHA_ID_NUMBER_NOT_FOUND, ex.getMessage());
        }
    }
}

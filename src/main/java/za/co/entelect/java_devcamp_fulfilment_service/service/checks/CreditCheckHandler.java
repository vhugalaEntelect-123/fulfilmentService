package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import lombok.extern.slf4j.Slf4j;
import za.co.entelect.java_devcamp_fulfilment_service.client.CreditCheckClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.enums.CreditStatus;

@Slf4j
public class CreditCheckHandler extends BaseCustomerCheckHandler {

    private final CreditCheckClient creditCheckClient;

    public CreditCheckHandler(
            CreditCheckClient creditCheckClient,
            CustomerCheckHandler next
    ) {
        super(next);
        this.creditCheckClient = creditCheckClient;
    }

    @Override
    protected CustomerCheckResult evaluate(FulfilmentRequestMessage message) {
        CreditStatus creditStatus = creditCheckClient.getCreditStatus(
                message.customerId()
        );

        boolean passed = creditStatus != CreditStatus.RED;

        if (!passed) {
            return CustomerCheckResult.failed(CheckFailureReason.CREDIT_CHECK_FAILED);
        }

        return CustomerCheckResult.passed("Credit check passed");
    }
}

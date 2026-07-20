package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import org.springframework.web.client.HttpClientErrorException;
import za.co.entelect.java_devcamp_fulfilment_service.client.KycClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.kyc.KycResponseDTO;
import za.co.entelect.java_devcamp_fulfilment_service.enums.TaxCompliance;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;

public class KycCheckHandler extends BaseCustomerCheckHandler {

    private final KycClient kycClient;

    public KycCheckHandler(
            KycClient kycClient,
            CustomerCheckHandler next
    ) {
        super(next);
        this.kycClient = kycClient;
    }

    @Override
    protected CustomerCheckResult evaluate(FulfilmentRequestMessage message) {
        try {
            KycResponseDTO kycResponse = kycClient.getKycStatus(message.customerId());

            boolean kycPassed = kycResponse.primaryIndicator()
                    && (kycResponse.taxCompliance() == TaxCompliance.GREEN
                    || kycResponse.taxCompliance() == TaxCompliance.AMBER);

            if (!kycPassed) {
                return CustomerCheckResult.failed(CheckFailureReason.KYC_CHECK_FAILED);
            }

            return CustomerCheckResult.passed("KYC check passed");
        } catch (HttpClientErrorException.NotFound ex) {
            return CustomerCheckResult.failed(
                    CheckFailureReason.KYC_STATUS_NOT_FOUND,
                    "KYC status not found for customerId=" + message.customerId()
            );
        }
    }
}

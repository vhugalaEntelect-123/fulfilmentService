package za.co.entelect.java_devcamp_fulfilment_service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import za.co.entelect.java_devcamp_fulfilment_service.enums.CreditStatus;
import za.co.entelect.java_devcamp_fulfilment_service.generated.creditcheck.CreditCheck;
import za.co.entelect.java_devcamp_fulfilment_service.generated.creditcheck.CreditCheckResponse;

import java.util.Locale;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreditCheckClient {

    private static final String CREDIT_CHECK_SOAP_ACTION =
            "entelect:devcamp:creditcheckservice/ICreditCheckService/CreditCheck";

    private final WebServiceTemplate creditCheckWebServiceTemplate;

    public CreditStatus getCreditStatus(Long customerId) {

        log.info("Calling Credit Check service. customerId={}", customerId);

        CreditCheck request = new CreditCheck();

        request.setCustomerId(Math.toIntExact(customerId));

        Object response = creditCheckWebServiceTemplate
                        .marshalSendAndReceive(
                                request,
                                new SoapActionCallback(
                                        CREDIT_CHECK_SOAP_ACTION
                                )
                        );

        if (!(response instanceof CreditCheckResponse creditCheckResponse)) {

            throw new IllegalStateException(
                    "Unexpected response received from Credit Check service"
            );
        }

        String creditCheckResult = creditCheckResponse.getCreditCheckResult();

        if (creditCheckResult == null || creditCheckResult.isBlank()) {

            throw new IllegalStateException(
                    "Credit Check service returned an empty credit status"
            );
        }

        CreditStatus creditStatus = CreditStatus.valueOf(
                        creditCheckResult
                                .trim()
                                .toUpperCase(Locale.ROOT)
                );

        log.info("Credit Check completed. customerId={}, creditStatus={}", customerId, creditStatus);

        return creditStatus;
    }
}
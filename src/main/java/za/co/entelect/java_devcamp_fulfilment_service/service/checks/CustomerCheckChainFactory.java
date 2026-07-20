package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import za.co.entelect.java_devcamp_fulfilment_service.client.CreditCheckClient;
import za.co.entelect.java_devcamp_fulfilment_service.client.DhaClient;
import za.co.entelect.java_devcamp_fulfilment_service.client.KycClient;
import za.co.entelect.java_devcamp_fulfilment_service.enums.FulfilmentType;

@Service
@RequiredArgsConstructor
public class CustomerCheckChainFactory {

    private final KycClient kycClient;
    private final DhaClient dhaClient;
    private final CreditCheckClient creditCheckClient;

    public CustomerCheckHandler createChain(FulfilmentType fulfilmentType) {
        CustomerCheckHandler terminal = message -> CustomerCheckResult.passed("All required checks passed");

        return switch (fulfilmentType) {
            case A -> new KycCheckHandler(
                    kycClient,
                    terminal
            );
            case B -> new KycCheckHandler(
                    kycClient,
                        new DhaLivingStatusCheckHandler(
                                dhaClient,
                                new DhaDuplicateIdCheckHandler(
                                        dhaClient,
                                        terminal
                                )
                        )

            );
            case C -> new KycCheckHandler(
                    kycClient,
                        new DhaLivingStatusCheckHandler(
                                dhaClient,
                                new DhaDuplicateIdCheckHandler(
                                        dhaClient,
                                        new DhaMaritalStatusCheckHandler(
                                                dhaClient,
                                                new CreditCheckHandler(
                                                        creditCheckClient,
                                                        terminal
                                                )
                                        )
                                )
                        )

            );
        };
    }
}

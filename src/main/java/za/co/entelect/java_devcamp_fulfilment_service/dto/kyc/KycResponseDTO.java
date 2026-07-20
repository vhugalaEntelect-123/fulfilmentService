package za.co.entelect.java_devcamp_fulfilment_service.dto.kyc;

import za.co.entelect.java_devcamp_fulfilment_service.enums.TaxCompliance;

public record KycResponseDTO(
        boolean primaryIndicator,
        boolean secondaryIndicator,
        TaxCompliance taxCompliance
) {
}

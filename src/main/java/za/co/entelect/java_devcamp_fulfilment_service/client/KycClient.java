package za.co.entelect.java_devcamp_fulfilment_service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.kyc.KycResponseDTO;
import za.co.entelect.java_devcamp_fulfilment_service.service.SystemTokenService;

@Slf4j
@RequiredArgsConstructor
@Service
public class KycClient {

    private final RestClient kycRestClient;
    private final SystemTokenService systemTokenService;

    public KycResponseDTO getKycStatus(Long customerId) {

        String token = systemTokenService.getSystemToken();

        log.info("Calling KYC service. customerId={}", customerId);

        return kycRestClient.get()
                .uri("/kyc/{customerId}", customerId)
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(KycResponseDTO.class);
    }
}

package za.co.entelect.java_devcamp_fulfilment_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Slf4j
@RequiredArgsConstructor
@Service
public class SystemTokenService {

    @Qualifier("authRestClient")
    private final RestClient authRestClient;

    @Value("${auth.service.username}")
    private String username;

    @Value("${auth.service.password}")
    private String password;



    public String getSystemToken() {

        log.info("Fetching system-to-system token from Authentication Service");

        try {
            return authRestClient.post()
                    .uri("/token")
                    .headers(headers -> headers.setBasicAuth(username, password))
                    .retrieve()
                    .body(String.class);

        } catch (RestClientResponseException ex) {
            log.error("Authentication service returned an error: {} - {}",
                    ex.getStatusCode(), ex.getResponseBodyAsString());
            throw new RuntimeException("Failed to fetch system token", ex);

        } catch (RestClientException ex) {
            log.error("Failed to connect to Authentication service", ex);
            throw new RuntimeException("Authentication service unavailable", ex);
        }
    }
}
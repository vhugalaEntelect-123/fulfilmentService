package za.co.entelect.java_devcamp_fulfilment_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.api.DhaApi;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.client.ApiClient;
import za.co.entelect.java_devcamp_fulfilment_service.service.SystemTokenService;

@Configuration
public class DhaClientConfig {

    @Bean
    public ApiClient dhaApiClient(
            @Value("${dha.service.url}") String dhaServiceUrl,
            SystemTokenService systemTokenService
    ) {
        ApiClient apiClient = new ApiClient();

        apiClient.setBasePath(dhaServiceUrl);

        apiClient.setBearerToken(
                systemTokenService::getSystemToken
        );

        return apiClient;
    }

    @Bean
    public DhaApi dhaApi(ApiClient dhaApiClient) {
        return new DhaApi(dhaApiClient);
    }
}

package za.co.entelect.java_devcamp_fulfilment_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${auth.service.url}")
    private String authServiceUrl;

    @Value("${kyc.service.url}")
    private String kycServiceUrl;

    @Bean
    public RestClient authRestClient() {
        return RestClient.builder()
                .baseUrl(authServiceUrl)
                .build();
    }

    @Bean
    public RestClient kycRestClient() {
        return RestClient.builder()
                .baseUrl(kycServiceUrl)
                .build();
    }
}

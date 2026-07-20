package za.co.entelect.java_devcamp_fulfilment_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webservices.client.WebServiceTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
import za.co.entelect.java_devcamp_fulfilment_service.generated.creditcheck.CreditCheck;
import za.co.entelect.java_devcamp_fulfilment_service.generated.creditcheck.CreditCheckResponse;

@Configuration
public class CreditCheckSoapConfig {

    @Bean
    public Jaxb2Marshaller creditCheckMarshaller() {

        Jaxb2Marshaller marshaller =
                new Jaxb2Marshaller();

        marshaller.setClassesToBeBound(
                CreditCheck.class,
                CreditCheckResponse.class
        );

        return marshaller;
    }

    @Bean
    public WebServiceTemplate creditCheckWebServiceTemplate(
            WebServiceTemplateBuilder builder,
            Jaxb2Marshaller creditCheckMarshaller,
            @Value("${credit.service.url}") String creditServiceUrl
    ) {

        return builder
                .setDefaultUri(creditServiceUrl)
                .setMarshaller(creditCheckMarshaller)
                .setUnmarshaller(creditCheckMarshaller)
                .build();
    }
}
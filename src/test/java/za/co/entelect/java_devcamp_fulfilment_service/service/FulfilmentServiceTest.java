package za.co.entelect.java_devcamp_fulfilment_service.service;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import za.co.entelect.java_devcamp_fulfilment_service.client.DhaClient;
import za.co.entelect.java_devcamp_fulfilment_service.client.KycClient;
import za.co.entelect.java_devcamp_fulfilment_service.dto.kyc.KycResponseDTO;
import za.co.entelect.java_devcamp_fulfilment_service.enums.TaxCompliance;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;
import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentResponseMessage;
import za.co.entelect.java_devcamp_fulfilment_service.enums.CreditStatus;
import za.co.entelect.java_devcamp_fulfilment_service.enums.OrderStatus;
import za.co.entelect.java_devcamp_fulfilment_service.exception.DhaIdNumberNotFoundException;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.DuplicateIDDocumentCheck;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.LivingStatus;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.MaritalStatusResponse;
import za.co.entelect.java_devcamp_fulfilment_service.messaging.publisher.FulfilmentResponsePublisher;
import za.co.entelect.java_devcamp_fulfilment_service.service.checks.CustomerCheckChainFactory;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FulfilmentServiceTest {

    @Test
    void processFulfilmentRequestUsesOrderStatusEnumForPassedChecks() {
        CapturingPublisher responsePublisher = new CapturingPublisher();
        FulfilmentService fulfilmentService = new FulfilmentService(
                new CustomerCheckChainFactory(
                        new StubKycClient(new KycResponseDTO(true, false, TaxCompliance.GREEN)),
                        new StubDhaClient(),
                        new StubCreditCheckClient()
                ),
                responsePublisher
        );

        fulfilmentService.processFulfilmentRequest(new FulfilmentRequestMessage(
                100L,
                42L,
                7L,
                "1234567890123",
                "A"
        ));

        assertNotNull(responsePublisher.response);
        assertEquals(OrderStatus.CHECKS_PASSED, responsePublisher.response.status());
        assertTrue(responsePublisher.response.checksPassed());
    }

    @Test
    void processFulfilmentRequestUsesOrderStatusEnumForFailedChecks() {
        CapturingPublisher responsePublisher = new CapturingPublisher();
        FulfilmentService fulfilmentService = new FulfilmentService(
                new CustomerCheckChainFactory(
                        new StubKycClient(new KycResponseDTO(false, false, TaxCompliance.RED)),
                        new StubDhaClient(),
                        new StubCreditCheckClient()
                ),
                responsePublisher
        );

        fulfilmentService.processFulfilmentRequest(new FulfilmentRequestMessage(
                101L,
                42L,
                8L,
                "1234567890123",
                "A"
        ));

        assertNotNull(responsePublisher.response);
        assertEquals(OrderStatus.CHECKS_FAILED, responsePublisher.response.status());
        assertFalse(responsePublisher.response.checksPassed());
    }

    @Test
    void processFulfilmentRequestFailsForUnsupportedFulfilmentType() {
        CapturingPublisher responsePublisher = new CapturingPublisher();
        FulfilmentService fulfilmentService = new FulfilmentService(
                new CustomerCheckChainFactory(
                        new StubKycClient(new KycResponseDTO(true, false, TaxCompliance.GREEN)),
                        new StubDhaClient(),
                        new StubCreditCheckClient()
                ),
                responsePublisher
        );

        fulfilmentService.processFulfilmentRequest(new FulfilmentRequestMessage(
                102L,
                42L,
                9L,
                "1234567890123",
                "X"
        ));

        assertNotNull(responsePublisher.response);
        assertEquals(OrderStatus.CHECKS_FAILED, responsePublisher.response.status());
        assertFalse(responsePublisher.response.checksPassed());
    }

    @Test
    void processFulfilmentRequestConvertsDhaNotFoundExceptionsToFailedChecks() {
        CapturingPublisher responsePublisher = new CapturingPublisher();
        FulfilmentService fulfilmentService = new FulfilmentService(
                new CustomerCheckChainFactory(
                        new StubKycClient(new KycResponseDTO(true, false, TaxCompliance.GREEN)),
                        new StubDhaClient("DHA record not found"),
                        new StubCreditCheckClient()
                ),
                responsePublisher
        );

        assertDoesNotThrow(() -> fulfilmentService.processFulfilmentRequest(new FulfilmentRequestMessage(
                103L,
                42L,
                10L,
                "1234567890123",
                "C"
        )));

        assertNotNull(responsePublisher.response);
        assertEquals(OrderStatus.CHECKS_FAILED, responsePublisher.response.status());
        assertFalse(responsePublisher.response.checksPassed());
        assertTrue(responsePublisher.response.reason().contains("DHA record not found"));
    }

    @Test
    void processFulfilmentRequestConvertsKycNotFoundToFailedCheck() {
        CapturingPublisher responsePublisher = new CapturingPublisher();
        FulfilmentService fulfilmentService = new FulfilmentService(
                new CustomerCheckChainFactory(
                        new StubKycClient(HttpClientErrorException.create(
                                HttpStatus.NOT_FOUND,
                                "Not Found",
                                HttpHeaders.EMPTY,
                                "{\"code\":404}".getBytes(StandardCharsets.UTF_8),
                                StandardCharsets.UTF_8
                        )),
                        new StubDhaClient(),
                        new StubCreditCheckClient()
                ),
                responsePublisher
        );

        assertDoesNotThrow(() -> fulfilmentService.processFulfilmentRequest(new FulfilmentRequestMessage(
                104L,
                99L,
                11L,
                "1234567890123",
                "A"
        )));

        assertNotNull(responsePublisher.response);
        assertEquals(OrderStatus.CHECKS_FAILED, responsePublisher.response.status());
        assertFalse(responsePublisher.response.checksPassed());
        assertEquals("KYC status not found for customerId=99", responsePublisher.response.reason());
    }

    private static final class StubKycClient extends KycClient {
        private final KycResponseDTO response;
        private final RuntimeException exception;

        private StubKycClient(KycResponseDTO response) {
            super((RestClient) null, null);
            this.response = response;
            this.exception = null;
        }

        private StubKycClient(RuntimeException exception) {
            super((RestClient) null, null);
            this.response = null;
            this.exception = exception;
        }

        @Override
        public KycResponseDTO getKycStatus(Long customerId) {
            if (exception != null) {
                throw exception;
            }
            return response;
        }
    }

    private static final class StubDhaClient extends DhaClient {
        private final String notFoundMessage;

        private StubDhaClient() {
            super(null);
            this.notFoundMessage = null;
        }

        private static final class StubCreditCheckClient extends za.co.entelect.java_devcamp_fulfilment_service.client.CreditCheckClient {

            private StubCreditCheckClient() {
                super(null);
            }

            @Override
            public CreditStatus getCreditStatus(Long customerId) {
                return CreditStatus.GREEN;
            }
        }

        private StubDhaClient(String notFoundMessage) {
            super(null);
            this.notFoundMessage = notFoundMessage;
        }

        @Override
        public LivingStatus getLivingStatus(String idNumber) {
            if (notFoundMessage != null) {
                throw new DhaIdNumberNotFoundException(idNumber, notFoundMessage);
            }
            throw new UnsupportedOperationException("Living status stub not configured");
        }

        @Override
        public DuplicateIDDocumentCheck getDuplicateIdStatus(String idNumber) {
            if (notFoundMessage != null) {
                throw new DhaIdNumberNotFoundException(idNumber, notFoundMessage);
            }
            throw new UnsupportedOperationException("Duplicate ID stub not configured");
        }

        @Override
        public MaritalStatusResponse getMaritalStatus(String idNumber) {
            if (notFoundMessage != null) {
                throw new DhaIdNumberNotFoundException(idNumber, notFoundMessage);
            }
            throw new UnsupportedOperationException("Marital status stub not configured");
        }
    }

    private static final class StubCreditCheckClient extends za.co.entelect.java_devcamp_fulfilment_service.client.CreditCheckClient {

        private StubCreditCheckClient() {
            super(null);
        }

        @Override
        public CreditStatus getCreditStatus(Long customerId) {
            return CreditStatus.GREEN;
        }
    }

    private static final class CapturingPublisher extends FulfilmentResponsePublisher {
        private FulfilmentResponseMessage response;

        private CapturingPublisher() {
            super((RabbitTemplate) null);
        }

        @Override
        public void publishFulfilmentResponse(FulfilmentResponseMessage response) {
            this.response = response;
        }
    }
}

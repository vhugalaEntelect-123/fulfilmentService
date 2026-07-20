package za.co.entelect.java_devcamp_fulfilment_service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import za.co.entelect.java_devcamp_fulfilment_service.exception.DhaIdNumberNotFoundException;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.api.DhaApi;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.DuplicateIDDocumentCheck;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.LivingStatus;
import za.co.entelect.java_devcamp_fulfilment_service.generated.dha.model.MaritalStatusResponse;

@RequiredArgsConstructor
@Service
@Slf4j
public class DhaClient {

    private final DhaApi dhaApi;

    public LivingStatus getLivingStatus(String idNumber) {

        log.info("Calling DHA living status check. idNumber={}", maskIdNumber(idNumber));
        try {
            return dhaApi.getLivingStatusById(idNumber);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("DHA living status not found for idNumber={}", maskIdNumber(idNumber));
            throw new DhaIdNumberNotFoundException(idNumber, 
                    "Living status not found for ID number: " + maskIdNumber(idNumber), e);
        }
    }

    public DuplicateIDDocumentCheck getDuplicateIdStatus(String idNumber) {

        log.info("Calling DHA duplicate ID check. idNumber={}", maskIdNumber(idNumber));
        try {
            return dhaApi.getDuplicateIdDocumentStatusById(idNumber);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("DHA duplicate ID status not found for idNumber={}", maskIdNumber(idNumber));
            throw new DhaIdNumberNotFoundException(idNumber, 
                    "Duplicate ID status not found for ID number: " + maskIdNumber(idNumber), e);
        }
    }

    public MaritalStatusResponse getMaritalStatus(String idNumber) {

        log.info("Calling DHA marital status check. idNumber={}", maskIdNumber(idNumber));
        try {
            return dhaApi.getMaritalStatusById(idNumber);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("DHA marital status not found for idNumber={}", maskIdNumber(idNumber));
            throw new DhaIdNumberNotFoundException(idNumber, 
                    "Marital status not found for ID number: " + maskIdNumber(idNumber), e);
        }
    }

    private String maskIdNumber(String idNumber) {

        if (idNumber == null || idNumber.length() < 4) {
            return "****";
        }

        return "*".repeat(idNumber.length() - 4)
                + idNumber.substring(idNumber.length() - 4);
    }
}

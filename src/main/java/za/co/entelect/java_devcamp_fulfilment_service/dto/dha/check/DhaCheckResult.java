package za.co.entelect.java_devcamp_fulfilment_service.dto.dha.check;

public record DhaCheckResult(
        boolean passed,
        Boolean livingStatusPassed,
        Boolean duplicateIdPassed,
        Boolean maritalStatusPassed,
        String reason
) {
}

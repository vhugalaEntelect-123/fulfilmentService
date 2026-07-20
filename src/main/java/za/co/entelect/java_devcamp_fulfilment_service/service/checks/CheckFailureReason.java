package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

public enum CheckFailureReason {
    KYC_CHECK_FAILED("KYC check failed"),
    KYC_STATUS_NOT_FOUND("KYC status not found"),
    DHA_LIVING_STATUS_FAILED("Customer failed living status check"),
    DHA_MARITAL_STATUS_FAILED("Customer failed marital status check"),
    DHA_DUPLICATE_ID_FAILED("Customer failed duplicate ID check"),
    DHA_ID_NUMBER_NOT_FOUND("DHA status not found for supplied id number"),
    CREDIT_CHECK_FAILED("Customer failed credit check");

    private final String message;

    CheckFailureReason(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}

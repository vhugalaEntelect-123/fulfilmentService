package za.co.entelect.java_devcamp_fulfilment_service.exception;

public class DhaIdNumberNotFoundException extends RuntimeException {

    private final String idNumber;

    public DhaIdNumberNotFoundException(String idNumber, String message) {
        super(message);
        this.idNumber = idNumber;
    }

    public DhaIdNumberNotFoundException(String idNumber, String message, Throwable cause) {
        super(message, cause);
        this.idNumber = idNumber;
    }

    public String getIdNumber() {
        return idNumber;
    }
}

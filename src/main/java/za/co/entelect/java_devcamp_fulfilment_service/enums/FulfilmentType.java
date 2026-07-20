package za.co.entelect.java_devcamp_fulfilment_service.enums;

public enum FulfilmentType {
    A,
    B,
    C;

    public static FulfilmentType from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Fulfilment type is required");
        }

        try {
            return FulfilmentType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Unsupported fulfilment type: " + value, ex);
        }
    }
}

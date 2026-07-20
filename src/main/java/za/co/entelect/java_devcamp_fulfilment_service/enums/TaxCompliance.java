package za.co.entelect.java_devcamp_fulfilment_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TaxCompliance {
    GREEN("GREEN"),
    AMBER("AMBER"),
    RED("RED");

    private final String value;

    TaxCompliance(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static TaxCompliance fromValue(String value) {
        for (TaxCompliance taxCompliance : values()) {
            if (taxCompliance.value.equalsIgnoreCase(value)) {
                return taxCompliance;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}

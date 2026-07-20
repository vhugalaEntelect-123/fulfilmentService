package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import java.util.ArrayList;
import java.util.List;

public record CustomerCheckResult(
        boolean passed,
        String reason,
        List<CheckFailureReason> failureReasons)
{
    public CustomerCheckResult(boolean passed, String reason, List<CheckFailureReason> failureReasons) {
        this.passed = passed;
        this.reason = reason;
        this.failureReasons = failureReasons != null ? failureReasons : new ArrayList<>();
    }

    public CustomerCheckResult(boolean passed, String reason) {
        this(passed, reason, new ArrayList<>());
    }

    public static CustomerCheckResult passed(String reason) {
        return new CustomerCheckResult(true, reason, new ArrayList<>());
    }

    public static CustomerCheckResult failed(CheckFailureReason failureReason) {
        return failed(failureReason, failureReason.message());
    }

    public static CustomerCheckResult failed(CheckFailureReason failureReason, String reason) {
        List<CheckFailureReason> failures = new ArrayList<>();
        failures.add(failureReason);
        return new CustomerCheckResult(false, reason, failures);
    }

    public CustomerCheckResult addFailure(CheckFailureReason failureReason) {
        this.failureReasons.add(failureReason);
        return new CustomerCheckResult(false, this.reason, this.failureReasons);
    }

    public String getDetailedReason() {
        if (this.passed) {
            return this.reason;
        }

        if (this.failureReasons.size() <= 1) {
            return this.reason;
        }

        List<String> detailedReasons = new ArrayList<>();

        if (this.reason != null && !this.reason.isBlank()) {
            detailedReasons.add(this.reason);
        }

        for (CheckFailureReason failureReason : this.failureReasons) {
            String message = failureReason.message();
            if (!detailedReasons.contains(message)) {
                detailedReasons.add(message);
            }
        }

        return String.join("; ", detailedReasons);
    }
}

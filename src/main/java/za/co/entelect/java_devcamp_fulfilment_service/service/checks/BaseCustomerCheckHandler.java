package za.co.entelect.java_devcamp_fulfilment_service.service.checks;

import za.co.entelect.java_devcamp_fulfilment_service.dto.message.FulfilmentRequestMessage;

public abstract class BaseCustomerCheckHandler implements CustomerCheckHandler {

    private final CustomerCheckHandler next;

    protected BaseCustomerCheckHandler(CustomerCheckHandler next) {
        this.next = next;
    }

    @Override
    public CustomerCheckResult handle(FulfilmentRequestMessage message) {
        CustomerCheckResult result = evaluate(message);

        if (next == null) {
            return result;
        }

        CustomerCheckResult nextResult = next.handle(message);

        if (!result.passed() && !nextResult.passed()) {
            result.failureReasons().addAll(nextResult.failureReasons());
            return new CustomerCheckResult(false, result.reason(), result.failureReasons());
        }

        if (!result.passed()) {
            return result;
        }

        return nextResult;
    }

    protected abstract CustomerCheckResult evaluate(FulfilmentRequestMessage message);
}

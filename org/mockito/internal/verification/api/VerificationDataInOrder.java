package org.mockito.internal.verification.api;

import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public interface VerificationDataInOrder {
    List<Invocation> getAllInvocations();

    InOrderContext getOrderingContext();

    InvocationMatcher getWanted();
}
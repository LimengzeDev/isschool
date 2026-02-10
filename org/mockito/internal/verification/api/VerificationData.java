package org.mockito.internal.verification.api;

import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public interface VerificationData {
    List<Invocation> getAllInvocations();

    InvocationMatcher getWanted();
}
package org.mockito.internal.verification.api;

import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public class VerificationDataInOrderImpl implements VerificationDataInOrder {
    private final List<Invocation> allInvocations;
    private final InOrderContext inOrder;
    private final InvocationMatcher wanted;

    public VerificationDataInOrderImpl(InOrderContext inOrderContext, List<Invocation> list, InvocationMatcher invocationMatcher) {
        this.inOrder = inOrderContext;
        this.allInvocations = list;
        this.wanted = invocationMatcher;
    }

    @Override // org.mockito.internal.verification.api.VerificationDataInOrder
    public List<Invocation> getAllInvocations() {
        return this.allInvocations;
    }

    @Override // org.mockito.internal.verification.api.VerificationDataInOrder
    public InOrderContext getOrderingContext() {
        return this.inOrder;
    }

    @Override // org.mockito.internal.verification.api.VerificationDataInOrder
    public InvocationMatcher getWanted() {
        return this.wanted;
    }
}
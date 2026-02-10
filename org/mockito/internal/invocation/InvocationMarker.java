package org.mockito.internal.invocation;

import java.util.List;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;

public class InvocationMarker {
    public void markVerified(List<Invocation> list, CapturesArgumensFromInvocation capturesArgumensFromInvocation) {
        for (Invocation invocation : list) {
            markVerified(invocation, capturesArgumensFromInvocation);
        }
    }

    public void markVerified(Invocation invocation, CapturesArgumensFromInvocation capturesArgumensFromInvocation) {
        invocation.markVerified();
        capturesArgumensFromInvocation.captureArgumentsFrom(invocation);
    }

    public void markVerifiedInOrder(List<Invocation> list, CapturesArgumensFromInvocation capturesArgumensFromInvocation, InOrderContext inOrderContext) {
        markVerified(list, capturesArgumensFromInvocation);
        for (Invocation invocation : list) {
            inOrderContext.markVerified(invocation);
        }
    }
}
package org.mockito.internal.invocation;

import org.mockito.invocation.Invocation;

public interface CapturesArgumensFromInvocation {
    void captureArgumentsFrom(Invocation invocation);
}
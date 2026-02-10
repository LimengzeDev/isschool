package org.mockito;

import org.mockito.invocation.InvocationOnMock;

@Deprecated
public interface ReturnValues {
    Object valueFor(InvocationOnMock invocationOnMock) throws Throwable;
}
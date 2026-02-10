package org.mockito.internal.creation;

import org.mockito.cglib.proxy.MethodProxy;

public interface MockitoMethodProxy {
    MethodProxy getMethodProxy();

    Object invokeSuper(Object obj, Object[] objArr) throws Throwable;
}
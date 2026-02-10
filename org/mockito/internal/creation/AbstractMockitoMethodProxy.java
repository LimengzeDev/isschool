package org.mockito.internal.creation;

public abstract class AbstractMockitoMethodProxy implements MockitoMethodProxy {
    @Override // org.mockito.internal.creation.MockitoMethodProxy
    public Object invokeSuper(Object obj, Object[] objArr) throws Throwable {
        return getMethodProxy().invokeSuper(obj, objArr);
    }
}
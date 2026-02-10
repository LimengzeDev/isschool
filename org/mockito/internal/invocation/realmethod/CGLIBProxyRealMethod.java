package org.mockito.internal.invocation.realmethod;

import java.io.Serializable;
import org.mockito.internal.creation.MockitoMethodProxy;

public class CGLIBProxyRealMethod implements RealMethod, HasCGLIBMethodProxy, Serializable {
    private static final long serialVersionUID = -4596470901191501582L;
    private final MockitoMethodProxy methodProxy;

    public CGLIBProxyRealMethod(MockitoMethodProxy mockitoMethodProxy) {
        this.methodProxy = mockitoMethodProxy;
    }

    @Override // org.mockito.internal.invocation.realmethod.RealMethod
    public Object invoke(Object obj, Object[] objArr) throws Throwable {
        return this.methodProxy.invokeSuper(obj, objArr);
    }

    @Override // org.mockito.internal.invocation.realmethod.HasCGLIBMethodProxy
    public MockitoMethodProxy getMethodProxy() {
        return this.methodProxy;
    }
}
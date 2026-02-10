package org.mockito.cglib.proxy;

import java.lang.reflect.Method;

public interface InvocationHandler extends Callback {
    Object invoke(Object obj, Method method, Object[] objArr) throws Throwable;
}
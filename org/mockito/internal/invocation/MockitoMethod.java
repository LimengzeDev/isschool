package org.mockito.internal.invocation;

import java.lang.reflect.Method;

public interface MockitoMethod {
    Class<?>[] getExceptionTypes();

    Method getJavaMethod();

    String getName();

    Class<?>[] getParameterTypes();

    Class<?> getReturnType();

    boolean isVarArgs();
}
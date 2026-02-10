package org.mockito.internal.stubbing.answers;

import java.lang.reflect.Method;
import org.mockito.internal.util.Primitives;
import org.mockito.invocation.Invocation;

public class MethodInfo {
    private Method method;

    public MethodInfo(Invocation invocation) {
        this.method = invocation.getMethod();
    }

    public boolean isValidException(Throwable th) {
        Class<?>[] exceptionTypes = this.method.getExceptionTypes();
        Class<?> cls = th.getClass();
        for (Class<?> cls2 : exceptionTypes) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean isValidReturnType(Class cls) {
        if (this.method.getReturnType().isPrimitive() || cls.isPrimitive()) {
            return Primitives.primitiveTypeOf(cls) == Primitives.primitiveTypeOf(this.method.getReturnType());
        }
        return this.method.getReturnType().isAssignableFrom(cls);
    }

    public boolean isVoid() {
        return this.method.getReturnType() == Void.TYPE;
    }

    public String printMethodReturnType() {
        return this.method.getReturnType().getSimpleName();
    }

    public String getMethodName() {
        return this.method.getName();
    }

    public boolean returnsPrimitive() {
        return this.method.getReturnType().isPrimitive();
    }

    public Method getMethod() {
        return this.method;
    }

    public boolean isDeclaredOnInterface() {
        return this.method.getDeclaringClass().isInterface();
    }
}
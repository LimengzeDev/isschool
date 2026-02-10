package org.mockito.cglib.reflect;

import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class FastMethod extends FastMember {
    /* JADX INFO: Access modifiers changed from: package-private */
    public FastMethod(FastClass fastClass, Method method) {
        super(fastClass, method, helper(fastClass, method));
    }

    private static int helper(FastClass fastClass, Method method) {
        int index = fastClass.getIndex(method.getName(), method.getParameterTypes());
        if (index < 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            PrintStream printStream = System.err;
            printStream.println("hash=" + method.getName().hashCode() + " size=" + parameterTypes.length);
            for (int i = 0; i < parameterTypes.length; i++) {
                PrintStream printStream2 = System.err;
                printStream2.println("  types[" + i + "]=" + parameterTypes[i].getName());
            }
            throw new IllegalArgumentException("Cannot find method " + method);
        }
        return index;
    }

    public Class getReturnType() {
        return ((Method) this.member).getReturnType();
    }

    @Override // org.mockito.cglib.reflect.FastMember
    public Class[] getParameterTypes() {
        return ((Method) this.member).getParameterTypes();
    }

    @Override // org.mockito.cglib.reflect.FastMember
    public Class[] getExceptionTypes() {
        return ((Method) this.member).getExceptionTypes();
    }

    public Object invoke(Object obj, Object[] objArr) throws InvocationTargetException {
        return this.fc.invoke(this.index, obj, objArr);
    }

    public Method getJavaMethod() {
        return (Method) this.member;
    }
}
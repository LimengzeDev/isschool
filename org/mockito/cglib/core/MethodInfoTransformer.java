package org.mockito.cglib.core;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class MethodInfoTransformer implements Transformer {
    private static final MethodInfoTransformer INSTANCE = new MethodInfoTransformer();

    public static MethodInfoTransformer getInstance() {
        return INSTANCE;
    }

    @Override // org.mockito.cglib.core.Transformer
    public Object transform(Object obj) {
        if (obj instanceof Method) {
            return ReflectUtils.getMethodInfo((Method) obj);
        }
        if (obj instanceof Constructor) {
            return ReflectUtils.getMethodInfo((Constructor) obj);
        }
        throw new IllegalArgumentException("cannot get method info for " + obj);
    }
}
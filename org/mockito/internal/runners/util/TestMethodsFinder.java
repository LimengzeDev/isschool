package org.mockito.internal.runners.util;

import java.lang.reflect.Method;
import org.junit.Test;

public class TestMethodsFinder {
    public boolean hasTestMethods(Class<?> cls) {
        for (Method method : cls.getMethods()) {
            if (method.isAnnotationPresent(Test.class)) {
                return true;
            }
        }
        return false;
    }
}
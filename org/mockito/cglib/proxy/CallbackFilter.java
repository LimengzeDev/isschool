package org.mockito.cglib.proxy;

import java.lang.reflect.Method;

public interface CallbackFilter {
    int accept(Method method);

    boolean equals(Object obj);
}
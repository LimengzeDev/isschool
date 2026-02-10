package org.mockito.runners;

import java.lang.reflect.InvocationTargetException;

@Deprecated
public class MockitoJUnit44Runner extends MockitoJUnitRunner {
    public MockitoJUnit44Runner(Class<?> cls) throws InvocationTargetException {
        super(cls);
    }
}
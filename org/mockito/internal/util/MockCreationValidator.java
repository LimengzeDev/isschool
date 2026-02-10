package org.mockito.internal.util;

import java.util.Collection;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.creation.jmock.ClassImposterizer;

public class MockCreationValidator {
    public boolean isTypeMockable(Class<?> cls) {
        return ClassImposterizer.INSTANCE.canImposterise(cls);
    }

    public void validateType(Class cls) {
        if (isTypeMockable(cls)) {
            return;
        }
        new Reporter().cannotMockFinalClass(cls);
    }

    public void validateExtraInterfaces(Class cls, Collection<Class> collection) {
        if (collection == null) {
            return;
        }
        for (Class cls2 : collection) {
            if (cls == cls2) {
                new Reporter().extraInterfacesCannotContainMockedType(cls);
            }
        }
    }

    public void validateMockedType(Class cls, Object obj) {
        if (cls == null || obj == null || cls.equals(obj.getClass())) {
            return;
        }
        new Reporter().mockedTypeIsInconsistentWithSpiedInstanceType(cls, obj);
    }

    public void validateDelegatedInstance(Class cls, Object obj) {
        if (cls == null || obj == null || !obj.getClass().isAssignableFrom(cls)) {
            return;
        }
        new Reporter().mockedTypeIsInconsistentWithDelegatedInstanceType(cls, obj);
    }
}
package org.mockito.internal.configuration.injection.scanner;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.exceptions.Reporter;

public class InjectMocksScanner {
    private final Class<?> clazz;

    public InjectMocksScanner(Class<?> cls) {
        this.clazz = cls;
    }

    public void addTo(Set<Field> set) {
        set.addAll(scan());
    }

    private Set<Field> scan() {
        Field[] declaredFields;
        HashSet hashSet = new HashSet();
        for (Field field : this.clazz.getDeclaredFields()) {
            if (field.getAnnotation(InjectMocks.class) != null) {
                assertNoAnnotations(field, Mock.class, MockitoAnnotations.Mock.class, Captor.class);
                hashSet.add(field);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void assertNoAnnotations(Field field, Class... clsArr) {
        for (Class cls : clsArr) {
            if (field.isAnnotationPresent(cls)) {
                new Reporter().unsupportedCombinationOfAnnotations(cls.getSimpleName(), "InjectMocks");
            }
        }
    }
}
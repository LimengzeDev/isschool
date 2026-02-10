package org.mockito.internal.configuration.injection.scanner;

import java.lang.reflect.Field;
import java.util.Set;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.collections.Sets;
import org.mockito.internal.util.reflection.FieldReader;

public class MockScanner {
    private final Class<?> clazz;
    private final Object instance;
    private MockUtil mockUtil = new MockUtil();

    public MockScanner(Object obj, Class<?> cls) {
        this.instance = obj;
        this.clazz = cls;
    }

    public void addPreparedMocks(Set<Object> set) {
        set.addAll(scan());
    }

    private Set<Object> scan() {
        Field[] declaredFields;
        Set<Object> newMockSafeHashSet = Sets.newMockSafeHashSet(new Object[0]);
        for (Field field : this.clazz.getDeclaredFields()) {
            Object preparedMock = preparedMock(new FieldReader(this.instance, field).read(), field);
            if (preparedMock != null) {
                newMockSafeHashSet.add(preparedMock);
            }
        }
        return newMockSafeHashSet;
    }

    private Object preparedMock(Object obj, Field field) {
        if (isAnnotatedByMockOrSpy(field)) {
            return obj;
        }
        if (isMockOrSpy(obj)) {
            this.mockUtil.maybeRedefineMockName(obj, field.getName());
            return obj;
        }
        return null;
    }

    private boolean isAnnotatedByMockOrSpy(Field field) {
        return (field.getAnnotation(Spy.class) == null && field.getAnnotation(Mock.class) == null && field.getAnnotation(MockitoAnnotations.Mock.class) == null) ? false : true;
    }

    private boolean isMockOrSpy(Object obj) {
        return this.mockUtil.isMock(obj) || this.mockUtil.isSpy(obj);
    }
}
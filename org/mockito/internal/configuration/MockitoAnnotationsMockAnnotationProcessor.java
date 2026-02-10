package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class MockitoAnnotationsMockAnnotationProcessor implements FieldAnnotationProcessor<MockitoAnnotations.Mock> {
    @Override // org.mockito.internal.configuration.FieldAnnotationProcessor
    public Object process(MockitoAnnotations.Mock mock, Field field) {
        return Mockito.mock(field.getType(), field.getName());
    }
}
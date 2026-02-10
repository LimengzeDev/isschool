package org.mockito.configuration;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public interface AnnotationEngine {
    @Deprecated
    Object createMockFor(Annotation annotation, Field field);

    void process(Class<?> cls, Object obj);
}
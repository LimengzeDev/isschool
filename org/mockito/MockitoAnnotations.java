package org.mockito;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import org.mockito.configuration.AnnotationEngine;
import org.mockito.configuration.DefaultMockitoConfiguration;
import org.mockito.exceptions.Reporter;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.GlobalConfiguration;
import org.mockito.internal.util.reflection.FieldSetter;

public class MockitoAnnotations {

    @Target({ElementType.FIELD})
    @Deprecated
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public @interface Mock {
    }

    public static void initMocks(Object obj) {
        if (obj == null) {
            throw new MockitoException("testClass cannot be null. For info how to use @Mock annotations see examples in javadoc for MockitoAnnotations class");
        }
        AnnotationEngine annotationEngine = new GlobalConfiguration().getAnnotationEngine();
        if (annotationEngine.getClass() != new DefaultMockitoConfiguration().getAnnotationEngine().getClass()) {
            for (Class<?> cls = obj.getClass(); cls != Object.class; cls = cls.getSuperclass()) {
                scanDeprecatedWay(annotationEngine, obj, cls);
            }
        }
        annotationEngine.process(obj.getClass(), obj);
    }

    static void scanDeprecatedWay(AnnotationEngine annotationEngine, Object obj, Class<?> cls) {
        for (Field field : cls.getDeclaredFields()) {
            processAnnotationDeprecatedWay(annotationEngine, obj, field);
        }
    }

    static void processAnnotationDeprecatedWay(AnnotationEngine annotationEngine, Object obj, Field field) {
        Annotation[] annotations;
        boolean z = false;
        for (Annotation annotation : field.getAnnotations()) {
            Object createMockFor = annotationEngine.createMockFor(annotation, field);
            if (createMockFor != null) {
                throwIfAlreadyAssigned(field, z);
                try {
                    new FieldSetter(obj, field).set(createMockFor);
                    z = true;
                } catch (Exception e) {
                    throw new MockitoException("Problems setting field " + field.getName() + " annotated with " + annotation, e);
                }
            }
        }
    }

    static void throwIfAlreadyAssigned(Field field, boolean z) {
        if (z) {
            new Reporter().moreThanOneAnnotationNotAllowed(field.getName());
        }
    }
}
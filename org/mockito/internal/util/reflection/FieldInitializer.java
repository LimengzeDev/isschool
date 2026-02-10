package org.mockito.internal.util.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.mockito.exceptions.base.MockitoException;

public class FieldInitializer {
    private Field field;
    private Object fieldOwner;
    private ConstructorInstantiator instantiator;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ConstructorArgumentResolver {
        Object[] resolveTypeInstances(Class<?>... clsArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ConstructorInstantiator {
        FieldInitializationReport instantiate();
    }

    public FieldInitializer(Object obj, Field field) {
        this(obj, field, new NoArgConstructorInstantiator(obj, field));
    }

    public FieldInitializer(Object obj, Field field, ConstructorArgumentResolver constructorArgumentResolver) {
        this(obj, field, new ParameterizedConstructorInstantiator(obj, field, constructorArgumentResolver));
    }

    private FieldInitializer(Object obj, Field field, ConstructorInstantiator constructorInstantiator) {
        if (new FieldReader(obj, field).isNull()) {
            checkNotLocal(field);
            checkNotInner(field);
            checkNotInterface(field);
            checkNotAbstract(field);
        }
        this.fieldOwner = obj;
        this.field = field;
        this.instantiator = constructorInstantiator;
    }

    public FieldInitializationReport initialize() {
        AccessibilityChanger accessibilityChanger = new AccessibilityChanger();
        accessibilityChanger.enableAccess(this.field);
        try {
            try {
                return acquireFieldInstance();
            } catch (IllegalAccessException e) {
                throw new MockitoException("Problems initializing field '" + this.field.getName() + "' of type '" + this.field.getType().getSimpleName() + "'", e);
            }
        } finally {
            accessibilityChanger.safelyDisableAccess(this.field);
        }
    }

    private void checkNotLocal(Field field) {
        if (field.getType().isLocalClass()) {
            throw new MockitoException("the type '" + field.getType().getSimpleName() + "' is a local class.");
        }
    }

    private void checkNotInner(Field field) {
        if (!field.getType().isMemberClass() || Modifier.isStatic(field.getType().getModifiers())) {
            return;
        }
        throw new MockitoException("the type '" + field.getType().getSimpleName() + "' is an inner class.");
    }

    private void checkNotInterface(Field field) {
        if (field.getType().isInterface()) {
            throw new MockitoException("the type '" + field.getType().getSimpleName() + "' is an interface.");
        }
    }

    private void checkNotAbstract(Field field) {
        if (Modifier.isAbstract(field.getType().getModifiers())) {
            throw new MockitoException("the type '" + field.getType().getSimpleName() + " is an abstract class.");
        }
    }

    private FieldInitializationReport acquireFieldInstance() throws IllegalAccessException {
        Object obj = this.field.get(this.fieldOwner);
        if (obj != null) {
            return new FieldInitializationReport(obj, false, false);
        }
        return this.instantiator.instantiate();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class NoArgConstructorInstantiator implements ConstructorInstantiator {
        private Field field;
        private Object testClass;

        NoArgConstructorInstantiator(Object obj, Field field) {
            this.testClass = obj;
            this.field = field;
        }

        @Override // org.mockito.internal.util.reflection.FieldInitializer.ConstructorInstantiator
        public FieldInitializationReport instantiate() {
            AccessibilityChanger accessibilityChanger = new AccessibilityChanger();
            Constructor<?> constructor = null;
            try {
                try {
                    try {
                        constructor = this.field.getType().getDeclaredConstructor(new Class[0]);
                        accessibilityChanger.enableAccess(constructor);
                        new FieldSetter(this.testClass, this.field).set(constructor.newInstance(new Object[0]));
                        return new FieldInitializationReport(this.field.get(this.testClass), true, false);
                    } catch (IllegalAccessException e) {
                        throw new MockitoException("IllegalAccessException (see the stack trace for cause): " + e.toString(), e);
                    } catch (NoSuchMethodException e2) {
                        throw new MockitoException("the type '" + this.field.getType().getSimpleName() + "' has no default constructor", e2);
                    }
                } catch (InstantiationException e3) {
                    throw new MockitoException("InstantiationException (see the stack trace for cause): " + e3.toString(), e3);
                } catch (InvocationTargetException e4) {
                    throw new MockitoException("the default constructor of type '" + this.field.getType().getSimpleName() + "' has raised an exception (see the stack trace for cause): " + e4.getTargetException().toString(), e4);
                }
            } finally {
                if (constructor != null) {
                    accessibilityChanger.safelyDisableAccess(constructor);
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class ParameterizedConstructorInstantiator implements ConstructorInstantiator {
        private ConstructorArgumentResolver argResolver;
        private Comparator<Constructor<?>> byParameterNumber = new Comparator<Constructor<?>>() { // from class: org.mockito.internal.util.reflection.FieldInitializer.ParameterizedConstructorInstantiator.1
            @Override // java.util.Comparator
            public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
                return constructor2.getParameterTypes().length - constructor.getParameterTypes().length;
            }
        };
        private Field field;
        private Object testClass;

        ParameterizedConstructorInstantiator(Object obj, Field field, ConstructorArgumentResolver constructorArgumentResolver) {
            this.testClass = obj;
            this.field = field;
            this.argResolver = constructorArgumentResolver;
        }

        @Override // org.mockito.internal.util.reflection.FieldInitializer.ConstructorInstantiator
        public FieldInitializationReport instantiate() {
            AccessibilityChanger accessibilityChanger = new AccessibilityChanger();
            Constructor<?> constructor = null;
            try {
                try {
                    try {
                        try {
                            try {
                                constructor = biggestConstructor(this.field.getType());
                                accessibilityChanger.enableAccess(constructor);
                                new FieldSetter(this.testClass, this.field).set(constructor.newInstance(this.argResolver.resolveTypeInstances(constructor.getParameterTypes())));
                                return new FieldInitializationReport(this.field.get(this.testClass), false, true);
                            } catch (IllegalAccessException e) {
                                throw new MockitoException("IllegalAccessException (see the stack trace for cause): " + e.toString(), e);
                            }
                        } catch (IllegalArgumentException e2) {
                            throw new MockitoException("internal error : argResolver provided incorrect types for constructor " + constructor + " of type " + this.field.getType().getSimpleName(), e2);
                        }
                    } catch (InstantiationException e3) {
                        throw new MockitoException("InstantiationException (see the stack trace for cause): " + e3.toString(), e3);
                    }
                } catch (InvocationTargetException e4) {
                    throw new MockitoException("the constructor of type '" + this.field.getType().getSimpleName() + "' has raised an exception (see the stack trace for cause): " + e4.getTargetException().toString(), e4);
                }
            } finally {
                if (constructor != null) {
                    accessibilityChanger.safelyDisableAccess(constructor);
                }
            }
        }

        private void checkParameterized(Constructor<?> constructor, Field field) {
            if (constructor.getParameterTypes().length != 0) {
                return;
            }
            throw new MockitoException("the field " + field.getName() + " of type " + field.getType() + " has no parameterized constructor");
        }

        private Constructor<?> biggestConstructor(Class<?> cls) {
            List asList = Arrays.asList(cls.getDeclaredConstructors());
            Collections.sort(asList, this.byParameterNumber);
            Constructor<?> constructor = (Constructor) asList.get(0);
            checkParameterized(constructor, this.field);
            return constructor;
        }
    }
}
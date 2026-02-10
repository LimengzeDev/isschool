package org.objenesis.instantiator.sun;

import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import sun.reflect.ReflectionFactory;

public class SunReflectionFactoryInstantiator implements ObjectInstantiator {
    static /* synthetic */ Class class$java$lang$Object;
    private final Constructor mungedConstructor;

    public SunReflectionFactoryInstantiator(Class cls) {
        ReflectionFactory reflectionFactory = ReflectionFactory.getReflectionFactory();
        try {
            Class cls2 = class$java$lang$Object;
            if (cls2 == null) {
                cls2 = class$("java.lang.Object");
                class$java$lang$Object = cls2;
            }
            Class[] clsArr = null;
            Constructor newConstructorForSerialization = reflectionFactory.newConstructorForSerialization(cls, cls2.getConstructor(null));
            this.mungedConstructor = newConstructorForSerialization;
            newConstructorForSerialization.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            throw new Error("Cannot find constructor for java.lang.Object!");
        }
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // org.objenesis.instantiator.ObjectInstantiator
    public Object newInstance() {
        try {
            Object[] objArr = null;
            return this.mungedConstructor.newInstance(null);
        } catch (Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
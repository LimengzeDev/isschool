package org.objenesis.instantiator.jrockit;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class JRockit131Instantiator implements ObjectInstantiator {
    static /* synthetic */ Class class$java$lang$Class;
    static /* synthetic */ Class class$java$lang$Object;
    static /* synthetic */ Class class$java$lang$reflect$Constructor;
    private static Method newConstructorForSerializationMethod;
    private Constructor mungedConstructor;

    private static void initialize() {
        if (newConstructorForSerializationMethod == null) {
            try {
                Class<?> cls = Class.forName("COM.jrockit.reflect.MemberAccess");
                Class<?>[] clsArr = new Class[2];
                Class<?> cls2 = class$java$lang$reflect$Constructor;
                if (cls2 == null) {
                    cls2 = class$("java.lang.reflect.Constructor");
                    class$java$lang$reflect$Constructor = cls2;
                }
                clsArr[0] = cls2;
                Class<?> cls3 = class$java$lang$Class;
                if (cls3 == null) {
                    cls3 = class$("java.lang.Class");
                    class$java$lang$Class = cls3;
                }
                clsArr[1] = cls3;
                Method declaredMethod = cls.getDeclaredMethod("newConstructorForSerialization", clsArr);
                newConstructorForSerializationMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                throw new ObjenesisException(e);
            }
        }
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public JRockit131Instantiator(Class cls) {
        initialize();
        if (newConstructorForSerializationMethod != null) {
            try {
                Class cls2 = class$java$lang$Object;
                if (cls2 == null) {
                    cls2 = class$("java.lang.Object");
                    class$java$lang$Object = cls2;
                }
                Class[] clsArr = null;
                try {
                    this.mungedConstructor = (Constructor) newConstructorForSerializationMethod.invoke(null, cls2.getConstructor(null), cls);
                } catch (Exception e) {
                    throw new ObjenesisException(e);
                }
            } catch (NoSuchMethodException unused) {
                throw new Error("Cannot find constructor for java.lang.Object!");
            }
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
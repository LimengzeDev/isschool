package org.objenesis.instantiator.jrockit;

import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class JRockitLegacyInstantiator implements ObjectInstantiator {
    static /* synthetic */ Class class$java$lang$Class;
    private static Method safeAllocObjectMethod;
    private Class type;

    private static void initialize() {
        if (safeAllocObjectMethod == null) {
            try {
                Class<?> cls = Class.forName("jrockit.vm.MemSystem");
                Class<?>[] clsArr = new Class[1];
                Class<?> cls2 = class$java$lang$Class;
                if (cls2 == null) {
                    cls2 = class$("java.lang.Class");
                    class$java$lang$Class = cls2;
                }
                clsArr[0] = cls2;
                Method declaredMethod = cls.getDeclaredMethod("safeAllocObject", clsArr);
                safeAllocObjectMethod = declaredMethod;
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

    public JRockitLegacyInstantiator(Class cls) {
        initialize();
        this.type = cls;
    }

    @Override // org.objenesis.instantiator.ObjectInstantiator
    public Object newInstance() {
        try {
            return safeAllocObjectMethod.invoke(null, this.type);
        } catch (Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
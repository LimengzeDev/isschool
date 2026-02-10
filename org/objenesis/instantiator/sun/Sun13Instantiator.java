package org.objenesis.instantiator.sun;

import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;

public class Sun13Instantiator extends Sun13InstantiatorBase {
    static /* synthetic */ Class class$java$lang$Object;

    public Sun13Instantiator(Class cls) {
        super(cls);
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // org.objenesis.instantiator.sun.Sun13InstantiatorBase, org.objenesis.instantiator.ObjectInstantiator
    public Object newInstance() {
        try {
            Method method = allocateNewObjectMethod;
            Object[] objArr = new Object[2];
            objArr[0] = this.type;
            Class cls = class$java$lang$Object;
            if (cls == null) {
                cls = class$("java.lang.Object");
                class$java$lang$Object = cls;
            }
            objArr[1] = cls;
            return method.invoke(null, objArr);
        } catch (Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
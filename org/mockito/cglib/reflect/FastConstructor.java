package org.mockito.cglib.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class FastConstructor extends FastMember {
    /* JADX INFO: Access modifiers changed from: package-private */
    public FastConstructor(FastClass fastClass, Constructor constructor) {
        super(fastClass, constructor, fastClass.getIndex(constructor.getParameterTypes()));
    }

    @Override // org.mockito.cglib.reflect.FastMember
    public Class[] getParameterTypes() {
        return ((Constructor) this.member).getParameterTypes();
    }

    @Override // org.mockito.cglib.reflect.FastMember
    public Class[] getExceptionTypes() {
        return ((Constructor) this.member).getExceptionTypes();
    }

    public Object newInstance() throws InvocationTargetException {
        return this.fc.newInstance(this.index, (Object[]) null);
    }

    public Object newInstance(Object[] objArr) throws InvocationTargetException {
        return this.fc.newInstance(this.index, objArr);
    }

    public Constructor getJavaConstructor() {
        return (Constructor) this.member;
    }
}
package org.mockito.cglib.proxy;

import java.lang.reflect.Method;
import org.mockito.asm.ClassVisitor;
import org.mockito.cglib.core.ReflectUtils;

class MixinBeanEmitter extends MixinEmitter {
    @Override // org.mockito.cglib.proxy.MixinEmitter
    protected Class[] getInterfaces(Class[] clsArr) {
        return null;
    }

    public MixinBeanEmitter(ClassVisitor classVisitor, String str, Class[] clsArr) {
        super(classVisitor, str, clsArr, null);
    }

    @Override // org.mockito.cglib.proxy.MixinEmitter
    protected Method[] getMethods(Class cls) {
        return ReflectUtils.getPropertyMethods(ReflectUtils.getBeanProperties(cls), true, true);
    }
}
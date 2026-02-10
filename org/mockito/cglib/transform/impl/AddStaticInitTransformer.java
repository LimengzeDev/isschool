package org.mockito.cglib.transform.impl;

import java.lang.reflect.Method;
import org.mockito.asm.Type;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.transform.ClassEmitterTransformer;

public class AddStaticInitTransformer extends ClassEmitterTransformer {
    private MethodInfo info;

    public AddStaticInitTransformer(Method method) {
        MethodInfo methodInfo = ReflectUtils.getMethodInfo(method);
        this.info = methodInfo;
        if (!TypeUtils.isStatic(methodInfo.getModifiers())) {
            throw new IllegalArgumentException(method + " is not static");
        }
        Type[] argumentTypes = this.info.getSignature().getArgumentTypes();
        if (argumentTypes.length == 1 && argumentTypes[0].equals(Constants.TYPE_CLASS) && this.info.getSignature().getReturnType().equals(Type.VOID_TYPE)) {
            return;
        }
        throw new IllegalArgumentException(method + " illegal signature");
    }

    @Override // org.mockito.cglib.core.ClassEmitter
    protected void init() {
        if (TypeUtils.isInterface(getAccess())) {
            return;
        }
        CodeEmitter staticHook = getStaticHook();
        EmitUtils.load_class_this(staticHook);
        staticHook.invoke(this.info);
    }
}
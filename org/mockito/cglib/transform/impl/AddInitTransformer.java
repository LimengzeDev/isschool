package org.mockito.cglib.transform.impl;

import java.lang.reflect.Method;
import org.mockito.asm.Type;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.transform.ClassEmitterTransformer;

public class AddInitTransformer extends ClassEmitterTransformer {
    private MethodInfo info;

    public AddInitTransformer(Method method) {
        MethodInfo methodInfo = ReflectUtils.getMethodInfo(method);
        this.info = methodInfo;
        Type[] argumentTypes = methodInfo.getSignature().getArgumentTypes();
        if (argumentTypes.length == 1 && argumentTypes[0].equals(Constants.TYPE_OBJECT) && this.info.getSignature().getReturnType().equals(Type.VOID_TYPE)) {
            return;
        }
        throw new IllegalArgumentException(method + " illegal signature");
    }

    @Override // org.mockito.cglib.core.ClassEmitter
    public CodeEmitter begin_method(int i, Signature signature, Type[] typeArr) {
        CodeEmitter begin_method = super.begin_method(i, signature, typeArr);
        return signature.getName().equals(Constants.CONSTRUCTOR_NAME) ? new CodeEmitter(begin_method) { // from class: org.mockito.cglib.transform.impl.AddInitTransformer.1
            @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
            public void visitInsn(int i2) {
                if (i2 == 177) {
                    load_this();
                    invoke(AddInitTransformer.this.info);
                }
                super.visitInsn(i2);
            }
        } : begin_method;
    }
}
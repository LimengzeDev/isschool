package org.mockito.cglib.proxy;

import java.util.Iterator;
import java.util.List;
import org.mockito.asm.Type;
import org.mockito.cglib.core.Block;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.proxy.CallbackGenerator;

class InvocationHandlerGenerator implements CallbackGenerator {
    public static final InvocationHandlerGenerator INSTANCE = new InvocationHandlerGenerator();
    private static final Type INVOCATION_HANDLER = TypeUtils.parseType("org.mockito.cglib.proxy.InvocationHandler");
    private static final Type UNDECLARED_THROWABLE_EXCEPTION = TypeUtils.parseType("org.mockito.cglib.proxy.UndeclaredThrowableException");
    private static final Type METHOD = TypeUtils.parseType("java.lang.reflect.Method");
    private static final Signature INVOKE = TypeUtils.parseSignature("Object invoke(Object, java.lang.reflect.Method, Object[])");

    InvocationHandlerGenerator() {
    }

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generate(ClassEmitter classEmitter, CallbackGenerator.Context context, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            Signature implSignature = context.getImplSignature(methodInfo);
            classEmitter.declare_field(26, implSignature.getName(), METHOD, null);
            CodeEmitter beginMethod = context.beginMethod(classEmitter, methodInfo);
            Block begin_block = beginMethod.begin_block();
            context.emitCallback(beginMethod, context.getIndex(methodInfo));
            beginMethod.load_this();
            beginMethod.getfield(implSignature.getName());
            beginMethod.create_arg_array();
            beginMethod.invoke_interface(INVOCATION_HANDLER, INVOKE);
            beginMethod.unbox(methodInfo.getSignature().getReturnType());
            beginMethod.return_value();
            begin_block.end();
            EmitUtils.wrap_undeclared_throwable(beginMethod, begin_block, methodInfo.getExceptionTypes(), UNDECLARED_THROWABLE_EXCEPTION);
            beginMethod.end_method();
        }
    }

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generateStatic(CodeEmitter codeEmitter, CallbackGenerator.Context context, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            EmitUtils.load_method(codeEmitter, methodInfo);
            codeEmitter.putfield(context.getImplSignature(methodInfo).getName());
        }
    }
}
package org.mockito.cglib.proxy;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.mockito.asm.Label;
import org.mockito.asm.Type;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.proxy.CallbackGenerator;

class LazyLoaderGenerator implements CallbackGenerator {
    public static final LazyLoaderGenerator INSTANCE = new LazyLoaderGenerator();
    private static final Signature LOAD_OBJECT = TypeUtils.parseSignature("Object loadObject()");
    private static final Type LAZY_LOADER = TypeUtils.parseType("org.mockito.cglib.proxy.LazyLoader");

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generateStatic(CodeEmitter codeEmitter, CallbackGenerator.Context context, List list) {
    }

    LazyLoaderGenerator() {
    }

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generate(ClassEmitter classEmitter, CallbackGenerator.Context context, List list) {
        HashSet<Integer> hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            if (!TypeUtils.isProtected(methodInfo.getModifiers())) {
                int index = context.getIndex(methodInfo);
                hashSet.add(new Integer(index));
                CodeEmitter beginMethod = context.beginMethod(classEmitter, methodInfo);
                beginMethod.load_this();
                beginMethod.dup();
                beginMethod.invoke_virtual_this(loadMethod(index));
                beginMethod.checkcast(methodInfo.getClassInfo().getType());
                beginMethod.load_args();
                beginMethod.invoke(methodInfo);
                beginMethod.return_value();
                beginMethod.end_method();
            }
        }
        for (Integer num : hashSet) {
            int intValue = num.intValue();
            String str = "CGLIB$LAZY_LOADER_" + intValue;
            classEmitter.declare_field(2, str, Constants.TYPE_OBJECT, null);
            CodeEmitter begin_method = classEmitter.begin_method(50, loadMethod(intValue), null);
            begin_method.load_this();
            begin_method.getfield(str);
            begin_method.dup();
            Label make_label = begin_method.make_label();
            begin_method.ifnonnull(make_label);
            begin_method.pop();
            begin_method.load_this();
            context.emitCallback(begin_method, intValue);
            begin_method.invoke_interface(LAZY_LOADER, LOAD_OBJECT);
            begin_method.dup_x1();
            begin_method.putfield(str);
            begin_method.mark(make_label);
            begin_method.return_value();
            begin_method.end_method();
        }
    }

    private Signature loadMethod(int i) {
        return new Signature("CGLIB$LOAD_PRIVATE_" + i, Constants.TYPE_OBJECT, Constants.TYPES_EMPTY);
    }
}
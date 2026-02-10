package org.mockito.cglib.proxy;

import java.lang.reflect.Method;
import java.util.HashSet;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.MethodWrapper;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

/* JADX INFO: Access modifiers changed from: package-private */
public class MixinEmitter extends ClassEmitter {
    private static final Signature CSTRUCT_OBJECT_ARRAY = TypeUtils.parseConstructor("Object[]");
    private static final String FIELD_NAME = "CGLIB$DELEGATES";
    private static final Type MIXIN;
    private static final Signature NEW_INSTANCE;

    protected Class[] getInterfaces(Class[] clsArr) {
        return clsArr;
    }

    static {
        Type parseType = TypeUtils.parseType("org.mockito.cglib.proxy.Mixin");
        MIXIN = parseType;
        NEW_INSTANCE = new Signature("newInstance", parseType, new Type[]{Constants.TYPE_OBJECT_ARRAY});
    }

    public MixinEmitter(ClassVisitor classVisitor, String str, Class[] clsArr, int[] iArr) {
        super(classVisitor);
        begin_class(46, 1, str, MIXIN, TypeUtils.getTypes(getInterfaces(clsArr)), Constants.SOURCE_FILE);
        EmitUtils.null_constructor(this);
        EmitUtils.factory_method(this, NEW_INSTANCE);
        declare_field(2, FIELD_NAME, Constants.TYPE_OBJECT_ARRAY, null);
        CodeEmitter begin_method = begin_method(1, CSTRUCT_OBJECT_ARRAY, null);
        begin_method.load_this();
        begin_method.super_invoke_constructor();
        begin_method.load_this();
        begin_method.load_arg(0);
        begin_method.putfield(FIELD_NAME);
        begin_method.return_value();
        begin_method.end_method();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < clsArr.length; i++) {
            Method[] methods = getMethods(clsArr[i]);
            for (int i2 = 0; i2 < methods.length; i2++) {
                if (hashSet.add(MethodWrapper.create(methods[i2]))) {
                    MethodInfo methodInfo = ReflectUtils.getMethodInfo(methods[i2]);
                    CodeEmitter begin_method2 = EmitUtils.begin_method(this, methodInfo, 1);
                    begin_method2.load_this();
                    begin_method2.getfield(FIELD_NAME);
                    begin_method2.aaload(iArr != null ? iArr[i] : i);
                    begin_method2.checkcast(methodInfo.getClassInfo().getType());
                    begin_method2.load_args();
                    begin_method2.invoke(methodInfo);
                    begin_method2.return_value();
                    begin_method2.end_method();
                }
            }
        }
        end_class();
    }

    protected Method[] getMethods(Class cls) {
        return cls.getMethods();
    }
}
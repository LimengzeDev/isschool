package org.mockito.cglib.proxy;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mockito.asm.Label;
import org.mockito.asm.Type;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.ClassInfo;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.CollectionUtils;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.Local;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ObjectSwitchCallback;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.Transformer;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.proxy.CallbackGenerator;

class MethodInterceptorGenerator implements CallbackGenerator {
    private static final Signature CSTRUCT_SIGNATURE;
    static final String EMPTY_ARGS_NAME = "CGLIB$emptyArgs";
    private static final Signature FIND_METHODS;
    private static final Signature FIND_PROXY;
    static final String FIND_PROXY_NAME = "CGLIB$findMethodProxy";
    private static final Signature GET_DECLARED_METHODS;
    private static final Signature GET_DECLARING_CLASS;
    private static final Signature INTERCEPT;
    private static final Signature MAKE_PROXY;
    private static final Type METHOD;
    private static final Type METHOD_INTERCEPTOR;
    private static final Type METHOD_PROXY;
    private static final Transformer METHOD_TO_CLASS;
    private static final Type REFLECT_UTILS;
    private static final Signature TO_STRING;
    public static final MethodInterceptorGenerator INSTANCE = new MethodInterceptorGenerator();
    static final Class[] FIND_PROXY_TYPES = {Signature.class};
    private static final Type ABSTRACT_METHOD_ERROR = TypeUtils.parseType("AbstractMethodError");

    MethodInterceptorGenerator() {
    }

    static {
        Type parseType = TypeUtils.parseType("java.lang.reflect.Method");
        METHOD = parseType;
        REFLECT_UTILS = TypeUtils.parseType("org.mockito.cglib.core.ReflectUtils");
        Type parseType2 = TypeUtils.parseType("org.mockito.cglib.proxy.MethodProxy");
        METHOD_PROXY = parseType2;
        METHOD_INTERCEPTOR = TypeUtils.parseType("org.mockito.cglib.proxy.MethodInterceptor");
        GET_DECLARED_METHODS = TypeUtils.parseSignature("java.lang.reflect.Method[] getDeclaredMethods()");
        GET_DECLARING_CLASS = TypeUtils.parseSignature("Class getDeclaringClass()");
        FIND_METHODS = TypeUtils.parseSignature("java.lang.reflect.Method[] findMethods(String[], java.lang.reflect.Method[])");
        MAKE_PROXY = new Signature("create", parseType2, new Type[]{Constants.TYPE_CLASS, Constants.TYPE_CLASS, Constants.TYPE_STRING, Constants.TYPE_STRING, Constants.TYPE_STRING});
        INTERCEPT = new Signature("intercept", Constants.TYPE_OBJECT, new Type[]{Constants.TYPE_OBJECT, parseType, Constants.TYPE_OBJECT_ARRAY, parseType2});
        FIND_PROXY = new Signature(FIND_PROXY_NAME, parseType2, new Type[]{Constants.TYPE_SIGNATURE});
        TO_STRING = TypeUtils.parseSignature("String toString()");
        METHOD_TO_CLASS = new Transformer() { // from class: org.mockito.cglib.proxy.MethodInterceptorGenerator.1
            @Override // org.mockito.cglib.core.Transformer
            public Object transform(Object obj) {
                return ((MethodInfo) obj).getClassInfo();
            }
        };
        CSTRUCT_SIGNATURE = TypeUtils.parseConstructor("String, String");
    }

    private String getMethodField(Signature signature) {
        return signature.getName() + "$Method";
    }

    private String getMethodProxyField(Signature signature) {
        return signature.getName() + "$Proxy";
    }

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generate(ClassEmitter classEmitter, CallbackGenerator.Context context, List list) {
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            Signature signature = methodInfo.getSignature();
            Signature implSignature = context.getImplSignature(methodInfo);
            String methodField = getMethodField(implSignature);
            String methodProxyField = getMethodProxyField(implSignature);
            hashMap.put(signature.toString(), methodProxyField);
            classEmitter.declare_field(26, methodField, METHOD, null);
            classEmitter.declare_field(26, methodProxyField, METHOD_PROXY, null);
            classEmitter.declare_field(26, EMPTY_ARGS_NAME, Constants.TYPE_OBJECT_ARRAY, null);
            CodeEmitter begin_method = classEmitter.begin_method(16, implSignature, methodInfo.getExceptionTypes());
            superHelper(begin_method, methodInfo);
            begin_method.return_value();
            begin_method.end_method();
            CodeEmitter beginMethod = context.beginMethod(classEmitter, methodInfo);
            Label make_label = beginMethod.make_label();
            context.emitCallback(beginMethod, context.getIndex(methodInfo));
            beginMethod.dup();
            beginMethod.ifnull(make_label);
            beginMethod.load_this();
            beginMethod.getfield(methodField);
            if (signature.getArgumentTypes().length == 0) {
                beginMethod.getfield(EMPTY_ARGS_NAME);
            } else {
                beginMethod.create_arg_array();
            }
            beginMethod.getfield(methodProxyField);
            beginMethod.invoke_interface(METHOD_INTERCEPTOR, INTERCEPT);
            beginMethod.unbox_or_zero(signature.getReturnType());
            beginMethod.return_value();
            beginMethod.mark(make_label);
            superHelper(beginMethod, methodInfo);
            beginMethod.return_value();
            beginMethod.end_method();
        }
        generateFindProxy(classEmitter, hashMap);
    }

    private static void superHelper(CodeEmitter codeEmitter, MethodInfo methodInfo) {
        if (TypeUtils.isAbstract(methodInfo.getModifiers())) {
            Type type = ABSTRACT_METHOD_ERROR;
            codeEmitter.throw_exception(type, methodInfo.toString() + " is abstract");
            return;
        }
        codeEmitter.load_this();
        codeEmitter.load_args();
        codeEmitter.super_invoke(methodInfo.getSignature());
    }

    @Override // org.mockito.cglib.proxy.CallbackGenerator
    public void generateStatic(CodeEmitter codeEmitter, CallbackGenerator.Context context, List list) throws Exception {
        codeEmitter.push(0);
        codeEmitter.newarray();
        codeEmitter.putfield(EMPTY_ARGS_NAME);
        Local make_local = codeEmitter.make_local();
        Local make_local2 = codeEmitter.make_local();
        EmitUtils.load_class_this(codeEmitter);
        codeEmitter.store_local(make_local);
        Map bucket = CollectionUtils.bucket(list, METHOD_TO_CLASS);
        for (ClassInfo classInfo : bucket.keySet()) {
            List list2 = (List) bucket.get(classInfo);
            codeEmitter.push(list2.size() * 2);
            codeEmitter.newarray(Constants.TYPE_STRING);
            for (int i = 0; i < list2.size(); i++) {
                Signature signature = ((MethodInfo) list2.get(i)).getSignature();
                codeEmitter.dup();
                int i2 = i * 2;
                codeEmitter.push(i2);
                codeEmitter.push(signature.getName());
                codeEmitter.aastore();
                codeEmitter.dup();
                codeEmitter.push(i2 + 1);
                codeEmitter.push(signature.getDescriptor());
                codeEmitter.aastore();
            }
            EmitUtils.load_class(codeEmitter, classInfo.getType());
            codeEmitter.dup();
            codeEmitter.store_local(make_local2);
            codeEmitter.invoke_virtual(Constants.TYPE_CLASS, GET_DECLARED_METHODS);
            codeEmitter.invoke_static(REFLECT_UTILS, FIND_METHODS);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                MethodInfo methodInfo = (MethodInfo) list2.get(i3);
                Signature signature2 = methodInfo.getSignature();
                Signature implSignature = context.getImplSignature(methodInfo);
                codeEmitter.dup();
                codeEmitter.push(i3);
                codeEmitter.array_load(METHOD);
                codeEmitter.putfield(getMethodField(implSignature));
                codeEmitter.load_local(make_local2);
                codeEmitter.load_local(make_local);
                codeEmitter.push(signature2.getDescriptor());
                codeEmitter.push(signature2.getName());
                codeEmitter.push(implSignature.getName());
                codeEmitter.invoke_static(METHOD_PROXY, MAKE_PROXY);
                codeEmitter.putfield(getMethodProxyField(implSignature));
            }
            codeEmitter.pop();
        }
    }

    public void generateFindProxy(ClassEmitter classEmitter, final Map map) {
        final CodeEmitter begin_method = classEmitter.begin_method(9, FIND_PROXY, null);
        begin_method.load_arg(0);
        begin_method.invoke_virtual(Constants.TYPE_OBJECT, TO_STRING);
        EmitUtils.string_switch(begin_method, (String[]) map.keySet().toArray(new String[0]), 1, new ObjectSwitchCallback() { // from class: org.mockito.cglib.proxy.MethodInterceptorGenerator.2
            @Override // org.mockito.cglib.core.ObjectSwitchCallback
            public void processCase(Object obj, Label label) {
                begin_method.getfield((String) map.get(obj));
                begin_method.return_value();
            }

            @Override // org.mockito.cglib.core.ObjectSwitchCallback
            public void processDefault() {
                begin_method.aconst_null();
                begin_method.return_value();
            }
        });
        begin_method.end_method();
    }
}
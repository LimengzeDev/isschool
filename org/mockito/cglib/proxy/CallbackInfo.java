package org.mockito.cglib.proxy;

import org.mockito.asm.Type;

/* JADX INFO: Access modifiers changed from: package-private */
public class CallbackInfo {
    private static final CallbackInfo[] CALLBACKS = {new CallbackInfo(NoOp.class, NoOpGenerator.INSTANCE), new CallbackInfo(MethodInterceptor.class, MethodInterceptorGenerator.INSTANCE), new CallbackInfo(InvocationHandler.class, InvocationHandlerGenerator.INSTANCE), new CallbackInfo(LazyLoader.class, LazyLoaderGenerator.INSTANCE), new CallbackInfo(Dispatcher.class, DispatcherGenerator.INSTANCE), new CallbackInfo(FixedValue.class, FixedValueGenerator.INSTANCE), new CallbackInfo(ProxyRefDispatcher.class, DispatcherGenerator.PROXY_REF_INSTANCE)};
    private Class cls;
    private CallbackGenerator generator;
    private Type type;

    public static Type[] determineTypes(Class[] clsArr) {
        int length = clsArr.length;
        Type[] typeArr = new Type[length];
        for (int i = 0; i < length; i++) {
            typeArr[i] = determineType(clsArr[i]);
        }
        return typeArr;
    }

    public static Type[] determineTypes(Callback[] callbackArr) {
        int length = callbackArr.length;
        Type[] typeArr = new Type[length];
        for (int i = 0; i < length; i++) {
            typeArr[i] = determineType(callbackArr[i]);
        }
        return typeArr;
    }

    public static CallbackGenerator[] getGenerators(Type[] typeArr) {
        int length = typeArr.length;
        CallbackGenerator[] callbackGeneratorArr = new CallbackGenerator[length];
        for (int i = 0; i < length; i++) {
            callbackGeneratorArr[i] = getGenerator(typeArr[i]);
        }
        return callbackGeneratorArr;
    }

    private CallbackInfo(Class cls, CallbackGenerator callbackGenerator) {
        this.cls = cls;
        this.generator = callbackGenerator;
        this.type = Type.getType(cls);
    }

    private static Type determineType(Callback callback) {
        if (callback == null) {
            throw new IllegalStateException("Callback is null");
        }
        return determineType(callback.getClass());
    }

    private static Type determineType(Class cls) {
        Class cls2 = null;
        int i = 0;
        while (true) {
            CallbackInfo[] callbackInfoArr = CALLBACKS;
            if (i >= callbackInfoArr.length) {
                if (cls2 == null) {
                    throw new IllegalStateException("Unknown callback type " + cls);
                }
                return Type.getType(cls2);
            }
            CallbackInfo callbackInfo = callbackInfoArr[i];
            if (callbackInfo.cls.isAssignableFrom(cls)) {
                if (cls2 != null) {
                    throw new IllegalStateException("Callback implements both " + cls2 + " and " + callbackInfo.cls);
                }
                cls2 = callbackInfo.cls;
            }
            i++;
        }
    }

    private static CallbackGenerator getGenerator(Type type) {
        int i = 0;
        while (true) {
            CallbackInfo[] callbackInfoArr = CALLBACKS;
            if (i < callbackInfoArr.length) {
                CallbackInfo callbackInfo = callbackInfoArr[i];
                if (callbackInfo.type.equals(type)) {
                    return callbackInfo.generator;
                }
                i++;
            } else {
                throw new IllegalStateException("Unknown callback type " + type);
            }
        }
    }
}
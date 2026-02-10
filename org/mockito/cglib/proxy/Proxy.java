package org.mockito.cglib.proxy;

import java.io.Serializable;
import java.lang.reflect.Method;
import org.mockito.cglib.core.CodeGenerationException;

public class Proxy implements Serializable {
    private static final CallbackFilter BAD_OBJECT_METHOD_FILTER = new CallbackFilter() { // from class: org.mockito.cglib.proxy.Proxy.1
        @Override // org.mockito.cglib.proxy.CallbackFilter
        public int accept(Method method) {
            if (method.getDeclaringClass().getName().equals("java.lang.Object")) {
                String name = method.getName();
                return (name.equals("hashCode") || name.equals("equals") || name.equals("toString")) ? 0 : 1;
            }
            return 0;
        }
    };
    protected InvocationHandler h;

    protected Proxy(InvocationHandler invocationHandler) {
        Enhancer.registerCallbacks(getClass(), new Callback[]{invocationHandler, null});
        this.h = invocationHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ProxyImpl extends Proxy {
        protected ProxyImpl(InvocationHandler invocationHandler) {
            super(invocationHandler);
        }
    }

    public static InvocationHandler getInvocationHandler(Object obj) {
        if (!(obj instanceof ProxyImpl)) {
            throw new IllegalArgumentException("Object is not a proxy");
        }
        return ((Proxy) obj).h;
    }

    public static Class getProxyClass(ClassLoader classLoader, Class[] clsArr) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(ProxyImpl.class);
        enhancer.setInterfaces(clsArr);
        enhancer.setCallbackTypes(new Class[]{InvocationHandler.class, NoOp.class});
        enhancer.setCallbackFilter(BAD_OBJECT_METHOD_FILTER);
        enhancer.setUseFactory(false);
        return enhancer.createClass();
    }

    public static boolean isProxyClass(Class cls) {
        return cls.getSuperclass().equals(ProxyImpl.class);
    }

    public static Object newProxyInstance(ClassLoader classLoader, Class[] clsArr, InvocationHandler invocationHandler) {
        try {
            return getProxyClass(classLoader, clsArr).getConstructor(InvocationHandler.class).newInstance(invocationHandler);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new CodeGenerationException(e2);
        }
    }
}
package org.mockito.cglib.proxy;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mockito.cglib.core.ReflectUtils;

public abstract class CallbackHelper implements CallbackFilter {
    private Map methodMap = new HashMap();
    private List callbacks = new ArrayList();

    protected abstract Object getCallback(Method method);

    public CallbackHelper(Class cls, Class[] clsArr) {
        ArrayList arrayList = new ArrayList();
        Enhancer.getMethods(cls, clsArr, arrayList);
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Method method = (Method) arrayList.get(i);
            Object callback = getCallback(method);
            if (callback == null) {
                throw new IllegalStateException("getCallback cannot return null");
            }
            boolean z = callback instanceof Callback;
            if (!z && !(callback instanceof Class)) {
                throw new IllegalStateException("getCallback must return a Callback or a Class");
            }
            if (i > 0 && (z ^ (this.callbacks.get(i - 1) instanceof Callback))) {
                throw new IllegalStateException("getCallback must return a Callback or a Class consistently for every Method");
            }
            Integer num = (Integer) hashMap.get(callback);
            if (num == null) {
                num = new Integer(this.callbacks.size());
                hashMap.put(callback, num);
            }
            this.methodMap.put(method, num);
            this.callbacks.add(callback);
        }
    }

    public Callback[] getCallbacks() {
        if (this.callbacks.size() == 0) {
            return new Callback[0];
        }
        if (this.callbacks.get(0) instanceof Callback) {
            List list = this.callbacks;
            return (Callback[]) list.toArray(new Callback[list.size()]);
        }
        throw new IllegalStateException("getCallback returned classes, not callbacks; call getCallbackTypes instead");
    }

    public Class[] getCallbackTypes() {
        if (this.callbacks.size() == 0) {
            return new Class[0];
        }
        if (this.callbacks.get(0) instanceof Callback) {
            return ReflectUtils.getClasses(getCallbacks());
        }
        List list = this.callbacks;
        return (Class[]) list.toArray(new Class[list.size()]);
    }

    @Override // org.mockito.cglib.proxy.CallbackFilter
    public int accept(Method method) {
        return ((Integer) this.methodMap.get(method)).intValue();
    }

    public int hashCode() {
        return this.methodMap.hashCode();
    }

    @Override // org.mockito.cglib.proxy.CallbackFilter
    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CallbackHelper)) {
            return this.methodMap.equals(((CallbackHelper) obj).methodMap);
        }
        return false;
    }
}
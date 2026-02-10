package org.mockito.cglib.proxy;

import java.lang.reflect.InvocationTargetException;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.CodeGenerationException;
import org.mockito.cglib.core.GeneratorStrategy;
import org.mockito.cglib.core.NamingPolicy;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.reflect.FastClass;

public class MethodProxy {
    private CreateInfo createInfo;
    private volatile FastClassInfo fastClassInfo;
    private final Object initLock = new Object();
    private Signature sig1;
    private Signature sig2;

    public static MethodProxy create(Class cls, Class cls2, String str, String str2, String str3) {
        MethodProxy methodProxy = new MethodProxy();
        methodProxy.sig1 = new Signature(str2, str);
        methodProxy.sig2 = new Signature(str3, str);
        methodProxy.createInfo = new CreateInfo(cls, cls2);
        return methodProxy;
    }

    private void init() {
        if (this.fastClassInfo == null) {
            synchronized (this.initLock) {
                if (this.fastClassInfo == null) {
                    CreateInfo createInfo = this.createInfo;
                    FastClassInfo fastClassInfo = new FastClassInfo();
                    fastClassInfo.f1 = helper(createInfo, createInfo.c1);
                    fastClassInfo.f2 = helper(createInfo, createInfo.c2);
                    fastClassInfo.i1 = fastClassInfo.f1.getIndex(this.sig1);
                    fastClassInfo.i2 = fastClassInfo.f2.getIndex(this.sig2);
                    this.fastClassInfo = fastClassInfo;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FastClassInfo {
        FastClass f1;
        FastClass f2;
        int i1;
        int i2;

        private FastClassInfo() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class CreateInfo {
        boolean attemptLoad;
        Class c1;
        Class c2;
        NamingPolicy namingPolicy;
        GeneratorStrategy strategy;

        public CreateInfo(Class cls, Class cls2) {
            this.c1 = cls;
            this.c2 = cls2;
            AbstractClassGenerator current = AbstractClassGenerator.getCurrent();
            if (current != null) {
                this.namingPolicy = current.getNamingPolicy();
                this.strategy = current.getStrategy();
                this.attemptLoad = current.getAttemptLoad();
            }
        }
    }

    private static FastClass helper(CreateInfo createInfo, Class cls) {
        FastClass.Generator generator = new FastClass.Generator();
        generator.setType(cls);
        generator.setClassLoader(createInfo.c2.getClassLoader());
        generator.setNamingPolicy(createInfo.namingPolicy);
        generator.setStrategy(createInfo.strategy);
        generator.setAttemptLoad(createInfo.attemptLoad);
        return generator.create();
    }

    private MethodProxy() {
    }

    public Signature getSignature() {
        return this.sig1;
    }

    public String getSuperName() {
        return this.sig2.getName();
    }

    public int getSuperIndex() {
        init();
        return this.fastClassInfo.i2;
    }

    public static MethodProxy find(Class cls, Signature signature) {
        try {
            return (MethodProxy) cls.getDeclaredMethod("CGLIB$findMethodProxy", MethodInterceptorGenerator.FIND_PROXY_TYPES).invoke(null, signature);
        } catch (IllegalAccessException e) {
            throw new CodeGenerationException(e);
        } catch (NoSuchMethodException unused) {
            throw new IllegalArgumentException("Class " + cls + " does not use a MethodInterceptor");
        } catch (InvocationTargetException e2) {
            throw new CodeGenerationException(e2);
        }
    }

    public Object invoke(Object obj, Object[] objArr) throws Throwable {
        try {
            init();
            FastClassInfo fastClassInfo = this.fastClassInfo;
            return fastClassInfo.f1.invoke(fastClassInfo.i1, obj, objArr);
        } catch (IllegalArgumentException e) {
            if (this.fastClassInfo.i1 < 0) {
                throw new IllegalArgumentException("Protected method: " + this.sig1);
            }
            throw e;
        } catch (InvocationTargetException e2) {
            throw e2.getTargetException();
        }
    }

    public Object invokeSuper(Object obj, Object[] objArr) throws Throwable {
        try {
            init();
            FastClassInfo fastClassInfo = this.fastClassInfo;
            return fastClassInfo.f2.invoke(fastClassInfo.i2, obj, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
}
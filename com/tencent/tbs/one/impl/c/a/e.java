package com.tencent.tbs.one.impl.c.a;

import dalvik.system.DexClassLoader;

public final class e extends DexClassLoader {
    private final String[] a;
    private final boolean b;

    public e(String str, String str2, String str3, ClassLoader classLoader, String[] strArr) {
        super(str, str2, str3, classLoader);
        this.a = strArr;
        this.b = strArr != null && strArr.length > 0;
    }

    private Class<?> a(String str) {
        ClassLoader parent;
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass == null) {
            try {
                findLoadedClass = findClass(str);
            } catch (ClassNotFoundException unused) {
            }
            return (findLoadedClass != null || (parent = getParent()) == null) ? findLoadedClass : parent.loadClass(str);
        }
        return findLoadedClass;
    }

    @Override // java.lang.ClassLoader
    protected final Class<?> loadClass(String str, boolean z) {
        if (this.b && str != null) {
            for (String str2 : this.a) {
                if (str.startsWith(str2)) {
                    return super.loadClass(str, z);
                }
            }
        }
        return a(str);
    }
}
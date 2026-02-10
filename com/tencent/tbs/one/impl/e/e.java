package com.tencent.tbs.one.impl.e;

public final class e<T> {
    public a a;
    public T b;
    public Object c;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum a {
        EXISTING,
        BUILTIN,
        BUILTIN_ASSETS,
        LOCAL,
        ONLINE,
        EXTENSION,
        LOCAL_FILE,
        LEGACY_LOCAL_FILE,
        SHARING,
        LEGACY_SHARING
    }

    public static <T> e<T> a(a aVar, T t) {
        e<T> eVar = new e<>();
        eVar.a = aVar;
        eVar.b = t;
        return eVar;
    }
}
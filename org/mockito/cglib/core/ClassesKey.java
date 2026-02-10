package org.mockito.cglib.core;

public class ClassesKey {
    private static final Key FACTORY = (Key) KeyFactory.create(Key.class, KeyFactory.OBJECT_BY_CLASS);

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    interface Key {
        Object newInstance(Object[] objArr);
    }

    private ClassesKey() {
    }

    public static Object create(Object[] objArr) {
        return FACTORY.newInstance(objArr);
    }
}
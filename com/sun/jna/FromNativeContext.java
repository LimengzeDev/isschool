package com.sun.jna;

public class FromNativeContext {
    private Class<?> type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FromNativeContext(Class<?> cls) {
        this.type = cls;
    }

    public Class<?> getTargetType() {
        return this.type;
    }
}
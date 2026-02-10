package org.mockito.cglib.core;

import org.mockito.asm.Type;

public abstract class MethodInfo {
    public abstract ClassInfo getClassInfo();

    public abstract Type[] getExceptionTypes();

    public abstract int getModifiers();

    public abstract Signature getSignature();

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof MethodInfo)) {
            return getSignature().equals(((MethodInfo) obj).getSignature());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode();
    }

    public String toString() {
        return getSignature().toString();
    }
}
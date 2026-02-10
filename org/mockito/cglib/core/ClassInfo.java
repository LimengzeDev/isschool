package org.mockito.cglib.core;

import org.mockito.asm.Type;

public abstract class ClassInfo {
    public abstract Type[] getInterfaces();

    public abstract int getModifiers();

    public abstract Type getSuperType();

    public abstract Type getType();

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ClassInfo)) {
            return getType().equals(((ClassInfo) obj).getType());
        }
        return false;
    }

    public int hashCode() {
        return getType().hashCode();
    }

    public String toString() {
        return getType().getClassName();
    }
}
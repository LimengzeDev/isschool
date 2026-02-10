package org.mockito.cglib.core;

import org.mockito.asm.Type;

public class Signature {
    private String desc;
    private String name;

    public Signature(String str, String str2) {
        if (str.indexOf(40) >= 0) {
            throw new IllegalArgumentException("Name '" + str + "' is invalid");
        }
        this.name = str;
        this.desc = str2;
    }

    public Signature(String str, Type type, Type[] typeArr) {
        this(str, Type.getMethodDescriptor(type, typeArr));
    }

    public String getName() {
        return this.name;
    }

    public String getDescriptor() {
        return this.desc;
    }

    public Type getReturnType() {
        return Type.getReturnType(this.desc);
    }

    public Type[] getArgumentTypes() {
        return Type.getArgumentTypes(this.desc);
    }

    public String toString() {
        return this.name + this.desc;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Signature)) {
            Signature signature = (Signature) obj;
            return this.name.equals(signature.name) && this.desc.equals(signature.desc);
        }
        return false;
    }

    public int hashCode() {
        return this.name.hashCode() ^ this.desc.hashCode();
    }
}
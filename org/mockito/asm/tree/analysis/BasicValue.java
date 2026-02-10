package org.mockito.asm.tree.analysis;

import org.mockito.asm.Type;

public class BasicValue implements Value {
    private final Type type;
    public static final Value UNINITIALIZED_VALUE = new BasicValue(null);
    public static final Value INT_VALUE = new BasicValue(Type.INT_TYPE);
    public static final Value FLOAT_VALUE = new BasicValue(Type.FLOAT_TYPE);
    public static final Value LONG_VALUE = new BasicValue(Type.LONG_TYPE);
    public static final Value DOUBLE_VALUE = new BasicValue(Type.DOUBLE_TYPE);
    public static final Value REFERENCE_VALUE = new BasicValue(Type.getObjectType("java/lang/Object"));
    public static final Value RETURNADDRESS_VALUE = new BasicValue(null);

    public BasicValue(Type type) {
        this.type = type;
    }

    public Type getType() {
        return this.type;
    }

    @Override // org.mockito.asm.tree.analysis.Value
    public int getSize() {
        return (this.type == Type.LONG_TYPE || this.type == Type.DOUBLE_TYPE) ? 2 : 1;
    }

    public boolean isReference() {
        Type type = this.type;
        return type != null && (type.getSort() == 10 || this.type.getSort() == 9);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BasicValue) {
            Type type = this.type;
            if (type == null) {
                return ((BasicValue) obj).type == null;
            }
            return type.equals(((BasicValue) obj).type);
        }
        return false;
    }

    public int hashCode() {
        Type type = this.type;
        if (type == null) {
            return 0;
        }
        return type.hashCode();
    }

    public String toString() {
        return this == UNINITIALIZED_VALUE ? "." : this == RETURNADDRESS_VALUE ? "A" : this == REFERENCE_VALUE ? "R" : this.type.getDescriptor();
    }
}
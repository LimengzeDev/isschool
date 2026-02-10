package com.sun.jna;

public abstract class PointerType implements NativeMapped {
    private Pointer pointer;

    /* JADX INFO: Access modifiers changed from: protected */
    public PointerType() {
        this.pointer = Pointer.NULL;
    }

    protected PointerType(Pointer pointer) {
        this.pointer = pointer;
    }

    @Override // com.sun.jna.NativeMapped
    public Class<?> nativeType() {
        return Pointer.class;
    }

    @Override // com.sun.jna.NativeMapped
    public Object toNative() {
        return getPointer();
    }

    public Pointer getPointer() {
        return this.pointer;
    }

    public void setPointer(Pointer pointer) {
        this.pointer = pointer;
    }

    @Override // com.sun.jna.NativeMapped
    public Object fromNative(Object obj, FromNativeContext fromNativeContext) {
        if (obj == null) {
            return null;
        }
        try {
            PointerType pointerType = (PointerType) getClass().newInstance();
            pointerType.pointer = (Pointer) obj;
            return pointerType;
        } catch (IllegalAccessException unused) {
            throw new IllegalArgumentException("Not allowed to instantiate " + getClass());
        } catch (InstantiationException unused2) {
            throw new IllegalArgumentException("Can't instantiate " + getClass());
        }
    }

    public int hashCode() {
        Pointer pointer = this.pointer;
        if (pointer != null) {
            return pointer.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PointerType) {
            Pointer pointer = ((PointerType) obj).getPointer();
            Pointer pointer2 = this.pointer;
            if (pointer2 == null) {
                return pointer == null;
            }
            return pointer2.equals(pointer);
        }
        return false;
    }

    public String toString() {
        Pointer pointer = this.pointer;
        if (pointer == null) {
            return "NULL";
        }
        return String.valueOf(pointer.toString()) + " (" + super.toString() + ")";
    }
}
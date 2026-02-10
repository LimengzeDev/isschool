package com.sun.jna.ptr;

import com.sun.jna.Pointer;

public class PointerByReference extends ByReference {
    public PointerByReference() {
        this(null);
    }

    public PointerByReference(Pointer pointer) {
        super(Pointer.SIZE);
        setValue(pointer);
    }

    public void setValue(Pointer pointer) {
        getPointer().setPointer(0L, pointer);
    }

    public Pointer getValue() {
        return getPointer().getPointer(0L);
    }
}
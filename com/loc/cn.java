package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: AbstractBuilder.java */
public abstract class cn {
    cp a;
    private ByteBuffer b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cn(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        this.b = allocate;
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        this.a = new cp(this.b);
    }

    public final cn a() {
        this.a.a(this.b);
        return this;
    }
}
package com.loc;

import java.nio.ByteBuffer;

/* compiled from: RobustFlatBufferBuilder.java */
public final class cp extends fs {
    /* JADX INFO: Access modifiers changed from: package-private */
    public cp(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    @Override // com.loc.fs
    public final int a(CharSequence charSequence) {
        try {
            return super.a(charSequence);
        } catch (Throwable th) {
            eb.a(th);
            return super.a("");
        }
    }
}
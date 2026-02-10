package com.xiaomi.push;

import java.nio.ByteBuffer;

public final class ey extends es {
    public ey() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.es
    public int c() {
        if (a().length == 0) {
            return 0;
        }
        return super.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.es
    /* renamed from: a */
    public ByteBuffer mo357a(ByteBuffer byteBuffer) {
        return a().length == 0 ? byteBuffer : super.mo357a(byteBuffer);
    }
}
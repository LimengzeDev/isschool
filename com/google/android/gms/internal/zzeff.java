package com.google.android.gms.internal;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

public final class zzeff {
    public static final byte[] EMPTY_BYTE_ARRAY;
    private static ByteBuffer zzncz;
    private static zzeel zznda;
    static final Charset UTF_8 = Charset.forName(C.UTF8_NAME);
    private static Charset ISO_8859_1 = Charset.forName(C.ISO88591_NAME);

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        zzncz = ByteBuffer.wrap(bArr);
        zznda = zzeel.zzat(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T zzu(T t) {
        Objects.requireNonNull(t);
        return t;
    }
}
package com.google.android.gms.internal;

import com.google.android.gms.internal.zzedx;
import com.google.android.gms.internal.zzedy;
import java.io.IOException;

public abstract class zzedx<MessageType extends zzedx<MessageType, BuilderType>, BuilderType extends zzedy<MessageType, BuilderType>> implements zzefq {
    private static boolean zznba = false;
    protected int zznaz = 0;

    @Override // com.google.android.gms.internal.zzefq
    public final byte[] toByteArray() {
        try {
            byte[] bArr = new byte[zzhi()];
            zzeeo zzau = zzeeo.zzau(bArr);
            zza(zzau);
            zzau.zzccm();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    @Override // com.google.android.gms.internal.zzefq
    public final zzeec zzcbp() {
        try {
            zzeeh zzgl = zzeec.zzgl(zzhi());
            zza(zzgl.zzcbx());
            return zzgl.zzcbw();
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }
}
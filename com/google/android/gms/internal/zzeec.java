package com.google.android.gms.internal;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;

public abstract class zzeec implements Serializable, Iterable<Byte> {
    public static final zzeec zznbd = new zzeej(zzeff.EMPTY_BYTE_ARRAY);
    private static final zzeeg zznbe;
    private int zzlfx = 0;

    static {
        boolean z;
        try {
            Class.forName("android.content.Context");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        zznbe = z ? new zzeek(null) : new zzeee(null);
    }

    public static zzeec zzar(byte[] bArr) {
        return zzc(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzeec zzas(byte[] bArr) {
        return new zzeej(bArr);
    }

    public static zzeec zzc(byte[] bArr, int i, int i2) {
        return new zzeej(zznbe.zzd(bArr, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Beginning index: ");
                sb.append(i);
                sb.append(" < 0");
                throw new IndexOutOfBoundsException(sb.toString());
            } else if (i2 < i) {
                StringBuilder sb2 = new StringBuilder(66);
                sb2.append("Beginning index larger than ending index: ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(i2);
                throw new IndexOutOfBoundsException(sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder(37);
                sb3.append("End index: ");
                sb3.append(i2);
                sb3.append(" >= ");
                sb3.append(i3);
                throw new IndexOutOfBoundsException(sb3.toString());
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzeeh zzgl(int i) {
        return new zzeeh(i, null);
    }

    public static zzeec zzri(String str) {
        return new zzeej(str.getBytes(zzeff.UTF_8));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.zzlfx;
        if (i == 0) {
            int size = size();
            i = zzf(size, 0, size);
            if (i == 0) {
                i = 1;
            }
            this.zzlfx = i;
        }
        return i;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzeed(this);
    }

    public abstract int size();

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return zzeff.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[size];
        zza(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(zzeeb zzeebVar) throws IOException;

    protected abstract void zza(byte[] bArr, int i, int i2, int i3);

    public abstract zzeel zzcbt();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int zzcbu() {
        return this.zzlfx;
    }

    protected abstract int zzf(int i, int i2, int i3);

    public abstract byte zzgk(int i);

    public abstract zzeec zzt(int i, int i2);
}
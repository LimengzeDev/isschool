package com.google.android.gms.internal;

final class zzeef extends zzeej {
    private final int zznbg;
    private final int zznbh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeef(byte[] bArr, int i, int i2) {
        super(bArr);
        zzg(i, i + i2, bArr.length);
        this.zznbg = i;
        this.zznbh = i2;
    }

    @Override // com.google.android.gms.internal.zzeej, com.google.android.gms.internal.zzeec
    public final int size() {
        return this.zznbh;
    }

    @Override // com.google.android.gms.internal.zzeej, com.google.android.gms.internal.zzeec
    protected final void zza(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzjaw, zzcbv(), bArr, 0, i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeej
    public final int zzcbv() {
        return this.zznbg;
    }

    @Override // com.google.android.gms.internal.zzeej, com.google.android.gms.internal.zzeec
    public final byte zzgk(int i) {
        int size = size();
        if (((size - (i + 1)) | i) < 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder(22);
                sb.append("Index < 0: ");
                sb.append(i);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Index > length: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(size);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        return this.zzjaw[this.zznbg + i];
    }
}
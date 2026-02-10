package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public class zzeej extends zzeei {
    protected final byte[] zzjaw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeej(byte[] bArr) {
        this.zzjaw = bArr;
    }

    @Override // com.google.android.gms.internal.zzeec
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzeec) && size() == ((zzeec) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (obj instanceof zzeej) {
                zzeej zzeejVar = (zzeej) obj;
                int zzcbu = zzcbu();
                int zzcbu2 = zzeejVar.zzcbu();
                if (zzcbu == 0 || zzcbu2 == 0 || zzcbu == zzcbu2) {
                    return zza(zzeejVar, 0, size());
                }
                return false;
            }
            return obj.equals(this);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzeec
    public int size() {
        return this.zzjaw.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzeec
    public final void zza(zzeeb zzeebVar) throws IOException {
        zzeebVar.zzb(this.zzjaw, zzcbv(), size());
    }

    @Override // com.google.android.gms.internal.zzeec
    protected void zza(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzjaw, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.zzeei
    final boolean zza(zzeec zzeecVar, int i, int i2) {
        if (i2 > zzeecVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        } else if (i2 > zzeecVar.size()) {
            int size2 = zzeecVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        } else if (zzeecVar instanceof zzeej) {
            zzeej zzeejVar = (zzeej) zzeecVar;
            byte[] bArr = this.zzjaw;
            byte[] bArr2 = zzeejVar.zzjaw;
            int zzcbv = zzcbv() + i2;
            int zzcbv2 = zzcbv();
            int zzcbv3 = zzeejVar.zzcbv();
            while (zzcbv2 < zzcbv) {
                if (bArr[zzcbv2] != bArr2[zzcbv3]) {
                    return false;
                }
                zzcbv2++;
                zzcbv3++;
            }
            return true;
        } else {
            return zzeecVar.zzt(0, i2).equals(zzt(0, i2));
        }
    }

    @Override // com.google.android.gms.internal.zzeec
    public final zzeel zzcbt() {
        return zzeel.zzb(this.zzjaw, zzcbv(), size(), true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int zzcbv() {
        return 0;
    }

    @Override // com.google.android.gms.internal.zzeec
    protected final int zzf(int i, int i2, int i3) {
        return zzeff.zza(i, this.zzjaw, zzcbv(), i3);
    }

    @Override // com.google.android.gms.internal.zzeec
    public byte zzgk(int i) {
        return this.zzjaw[i];
    }

    @Override // com.google.android.gms.internal.zzeec
    public final zzeec zzt(int i, int i2) {
        int zzg = zzg(0, i2, size());
        return zzg == 0 ? zzeec.zznbd : new zzeef(this.zzjaw, zzcbv(), zzg);
    }
}
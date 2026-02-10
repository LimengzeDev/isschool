package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

public final class zzegi {
    private static final zzegi zzndv = new zzegi(0, new int[0], new Object[0], false);
    private int count;
    private boolean zznbc;
    private int zzncf;
    private int[] zzndw;
    private Object[] zzndx;

    private zzegi() {
        this(0, new int[8], new Object[8], true);
    }

    private zzegi(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zzncf = -1;
        this.count = i;
        this.zzndw = iArr;
        this.zzndx = objArr;
        this.zznbc = z;
    }

    private final zzegi zza(zzeel zzeelVar) throws IOException {
        int zzcby;
        do {
            zzcby = zzeelVar.zzcby();
            if (zzcby == 0) {
                break;
            }
        } while (zzb(zzcby, zzeelVar));
        return this;
    }

    private void zza(int i, Object obj) {
        int i2 = this.count;
        int[] iArr = this.zzndw;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.zzndw = Arrays.copyOf(iArr, i3);
            this.zzndx = Arrays.copyOf(this.zzndx, i3);
        }
        int[] iArr2 = this.zzndw;
        int i4 = this.count;
        iArr2[i4] = i;
        this.zzndx[i4] = obj;
        this.count = i4 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzegi zzb(zzegi zzegiVar, zzegi zzegiVar2) {
        int i = zzegiVar.count + zzegiVar2.count;
        int[] copyOf = Arrays.copyOf(zzegiVar.zzndw, i);
        System.arraycopy(zzegiVar2.zzndw, 0, copyOf, zzegiVar.count, zzegiVar2.count);
        Object[] copyOf2 = Arrays.copyOf(zzegiVar.zzndx, i);
        System.arraycopy(zzegiVar2.zzndx, 0, copyOf2, zzegiVar.count, zzegiVar2.count);
        return new zzegi(i, copyOf, copyOf2, true);
    }

    public static zzegi zzcdq() {
        return zzndv;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzegi zzcdr() {
        return new zzegi();
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzegi)) {
            zzegi zzegiVar = (zzegi) obj;
            int i = this.count;
            if (i == zzegiVar.count) {
                int[] iArr = this.zzndw;
                int[] iArr2 = zzegiVar.zzndw;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        z = true;
                        break;
                    } else if (iArr[i2] != iArr2[i2]) {
                        z = false;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    Object[] objArr = this.zzndx;
                    Object[] objArr2 = zzegiVar.zzndx;
                    int i3 = this.count;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            z2 = true;
                            break;
                        } else if (!objArr[i4].equals(objArr2[i4])) {
                            z2 = false;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.count + 527) * 31) + Arrays.hashCode(this.zzndw)) * 31) + Arrays.deepHashCode(this.zzndx);
    }

    public final void zza(zzeeo zzeeoVar) throws IOException {
        for (int i = 0; i < this.count; i++) {
            int i2 = this.zzndw[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                zzeeoVar.zza(i3, ((Long) this.zzndx[i]).longValue());
            } else if (i4 == 1) {
                zzeeoVar.zzb(i3, ((Long) this.zzndx[i]).longValue());
            } else if (i4 == 2) {
                zzeeoVar.zza(i3, (zzeec) this.zzndx[i]);
            } else if (i4 == 3) {
                zzeeoVar.zzu(i3, 3);
                ((zzegi) this.zzndx[i]).zza(zzeeoVar);
                zzeeoVar.zzu(i3, 4);
            } else if (i4 != 5) {
                throw zzefj.zzcde();
            } else {
                zzeeoVar.zzx(i3, ((Integer) this.zzndx[i]).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzb(int i, zzeel zzeelVar) throws IOException {
        if (this.zznbc) {
            int i2 = i >>> 3;
            int i3 = i & 7;
            if (i3 == 0) {
                zza(i, Long.valueOf(zzeelVar.zzcbz()));
                return true;
            } else if (i3 == 1) {
                zza(i, Long.valueOf(zzeelVar.zzcca()));
                return true;
            } else if (i3 == 2) {
                zza(i, zzeelVar.zzccd());
                return true;
            } else if (i3 == 3) {
                zzegi zzegiVar = new zzegi();
                zzegiVar.zza(zzeelVar);
                zzeelVar.zzgm((i2 << 3) | 4);
                zza(i, zzegiVar);
                return true;
            } else if (i3 != 4) {
                if (i3 == 5) {
                    zza(i, Integer.valueOf(zzeelVar.zzccb()));
                    return true;
                }
                throw zzefj.zzcde();
            } else {
                return false;
            }
        }
        throw new UnsupportedOperationException();
    }

    public final void zzbht() {
        this.zznbc = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzd(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            zzeft.zzb(sb, i, String.valueOf(this.zzndw[i2] >>> 3), this.zzndx[i2]);
        }
    }

    public final int zzhi() {
        int zzc;
        int i = this.zzncf;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.zzndw[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                zzc = zzeeo.zzc(i5, ((Long) this.zzndx[i3]).longValue());
            } else if (i6 == 1) {
                zzc = zzeeo.zzd(i5, ((Long) this.zzndx[i3]).longValue());
            } else if (i6 == 2) {
                zzc = zzeeo.zzb(i5, (zzeec) this.zzndx[i3]);
            } else if (i6 == 3) {
                zzc = (zzeeo.zzgs(i5) << 1) + ((zzegi) this.zzndx[i3]).zzhi();
            } else if (i6 != 5) {
                throw new IllegalStateException(zzefj.zzcde());
            } else {
                zzc = zzeeo.zzz(i5, ((Integer) this.zzndx[i3]).intValue());
            }
            i2 += zzc;
        }
        this.zzncf = i2;
        return i2;
    }
}
package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class zzcmw extends zzbck {
    public static final Parcelable.Creator<zzcmw> CREATOR = new zzcnc();
    private static byte[][] zzfdq = new byte[0];
    private static zzcmw zzjij;
    private static final zzcnb zzjis;
    private static final zzcnb zzjit;
    private static final zzcnb zzjiu;
    private static final zzcnb zzjiv;
    private String zzjik;
    private byte[] zzjil;
    private byte[][] zzjim;
    private byte[][] zzjin;
    private byte[][] zzjio;
    private byte[][] zzjip;
    private int[] zzjiq;
    private byte[][] zzjir;

    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.zzcnb, com.google.android.gms.internal.zzcmx] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.zzcnb, com.google.android.gms.internal.zzcmy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.gms.internal.zzcnb, com.google.android.gms.internal.zzcmz] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.zzcnb, com.google.android.gms.internal.zzcna] */
    static {
        byte[][] bArr = zzfdq;
        zzjij = new zzcmw("", null, bArr, bArr, bArr, bArr, null, null);
        zzjis = new zzcmx();
        zzjit = new zzcmy();
        zzjiu = new zzcmz();
        zzjiv = new zzcna();
    }

    public zzcmw(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6) {
        this.zzjik = str;
        this.zzjil = bArr;
        this.zzjim = bArr2;
        this.zzjin = bArr3;
        this.zzjio = bArr4;
        this.zzjip = bArr5;
        this.zzjiq = iArr;
        this.zzjir = bArr6;
    }

    private static void zza(StringBuilder sb, String str, int[] iArr) {
        String str2;
        sb.append(str);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (iArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = iArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append(i2);
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    private static void zza(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (bArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = bArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    private static List<String> zzb(byte[][] bArr) {
        if (bArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static List<Integer> zze(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcmw) {
            zzcmw zzcmwVar = (zzcmw) obj;
            if (zzcnd.equals(this.zzjik, zzcmwVar.zzjik) && Arrays.equals(this.zzjil, zzcmwVar.zzjil) && zzcnd.equals(zzb(this.zzjim), zzb(zzcmwVar.zzjim)) && zzcnd.equals(zzb(this.zzjin), zzb(zzcmwVar.zzjin)) && zzcnd.equals(zzb(this.zzjio), zzb(zzcmwVar.zzjio)) && zzcnd.equals(zzb(this.zzjip), zzb(zzcmwVar.zzjip)) && zzcnd.equals(zze(this.zzjiq), zze(zzcmwVar.zzjiq)) && zzcnd.equals(zzb(this.zzjir), zzb(zzcmwVar.zzjir))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String sb;
        StringBuilder sb2 = new StringBuilder("ExperimentTokens");
        sb2.append("(");
        String str = this.zzjik;
        if (str == null) {
            sb = "null";
        } else {
            StringBuilder sb3 = new StringBuilder("'".length() + String.valueOf(str).length() + "'".length());
            sb3.append("'");
            sb3.append(str);
            sb3.append("'");
            sb = sb3.toString();
        }
        sb2.append(sb);
        sb2.append(", ");
        byte[] bArr = this.zzjil;
        sb2.append("direct");
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (bArr == null) {
            sb2.append("null");
        } else {
            sb2.append("'");
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append("'");
        }
        sb2.append(", ");
        zza(sb2, "GAIA", this.zzjim);
        sb2.append(", ");
        zza(sb2, "PSEUDO", this.zzjin);
        sb2.append(", ");
        zza(sb2, "ALWAYS", this.zzjio);
        sb2.append(", ");
        zza(sb2, "OTHER", this.zzjip);
        sb2.append(", ");
        zza(sb2, "weak", this.zzjiq);
        sb2.append(", ");
        zza(sb2, "directs", this.zzjir);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zze = zzbcn.zze(parcel);
        zzbcn.zza(parcel, 2, this.zzjik, false);
        zzbcn.zza(parcel, 3, this.zzjil, false);
        zzbcn.zza(parcel, 4, this.zzjim, false);
        zzbcn.zza(parcel, 5, this.zzjin, false);
        zzbcn.zza(parcel, 6, this.zzjio, false);
        zzbcn.zza(parcel, 7, this.zzjip, false);
        zzbcn.zza(parcel, 8, this.zzjiq, false);
        zzbcn.zza(parcel, 9, this.zzjir, false);
        zzbcn.zzai(parcel, zze);
    }
}
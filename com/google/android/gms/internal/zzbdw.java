package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.zzbp;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class zzbdw extends zzbdo {
    public static final Parcelable.Creator<zzbdw> CREATOR = new zzbdx();
    private final String mClassName;
    private final int zzdxr;
    private final zzbdr zzfwx;
    private final Parcel zzfxe;
    private final int zzfxf = 2;
    private int zzfxg;
    private int zzfxh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbdw(int i, Parcel parcel, zzbdr zzbdrVar) {
        this.zzdxr = i;
        this.zzfxe = (Parcel) zzbp.zzu(parcel);
        this.zzfwx = zzbdrVar;
        this.mClassName = zzbdrVar == null ? null : zzbdrVar.zzakw();
        this.zzfxg = 2;
    }

    private static void zza(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzn.zzgl(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzb.encode((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzb.zzj((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                com.google.android.gms.common.util.zzo.zza(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    private final void zza(StringBuilder sb, zzbdm<?, ?> zzbdmVar, Parcel parcel, int i) {
        int i2 = 0;
        if (zzbdmVar.zzfws) {
            sb.append("[");
            BigInteger[] bigIntegerArr = null;
            double[] dArr = null;
            switch (zzbdmVar.zzfwr) {
                case 0:
                    int[] zzw = zzbcl.zzw(parcel, i);
                    int length = zzw.length;
                    while (i2 < length) {
                        if (i2 != 0) {
                            sb.append(",");
                        }
                        sb.append(Integer.toString(zzw[i2]));
                        i2++;
                    }
                    break;
                case 1:
                    int zza = zzbcl.zza(parcel, i);
                    int dataPosition = parcel.dataPosition();
                    if (zza != 0) {
                        int readInt = parcel.readInt();
                        bigIntegerArr = new BigInteger[readInt];
                        while (i2 < readInt) {
                            bigIntegerArr[i2] = new BigInteger(parcel.createByteArray());
                            i2++;
                        }
                        parcel.setDataPosition(dataPosition + zza);
                    }
                    com.google.android.gms.common.util.zza.zza(sb, bigIntegerArr);
                    break;
                case 2:
                    com.google.android.gms.common.util.zza.zza(sb, zzbcl.zzx(parcel, i));
                    break;
                case 3:
                    com.google.android.gms.common.util.zza.zza(sb, zzbcl.zzy(parcel, i));
                    break;
                case 4:
                    int zza2 = zzbcl.zza(parcel, i);
                    int dataPosition2 = parcel.dataPosition();
                    if (zza2 != 0) {
                        dArr = parcel.createDoubleArray();
                        parcel.setDataPosition(dataPosition2 + zza2);
                    }
                    com.google.android.gms.common.util.zza.zza(sb, dArr);
                    break;
                case 5:
                    com.google.android.gms.common.util.zza.zza(sb, zzbcl.zzz(parcel, i));
                    break;
                case 6:
                    com.google.android.gms.common.util.zza.zza(sb, zzbcl.zzv(parcel, i));
                    break;
                case 7:
                    com.google.android.gms.common.util.zza.zza(sb, zzbcl.zzaa(parcel, i));
                    break;
                case 8:
                case 9:
                case 10:
                    throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                case 11:
                    Parcel[] zzae = zzbcl.zzae(parcel, i);
                    int length2 = zzae.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        if (i3 > 0) {
                            sb.append(",");
                        }
                        zzae[i3].setDataPosition(0);
                        zza(sb, zzbdmVar.zzaku(), zzae[i3]);
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown field type out.");
            }
            sb.append("]");
            return;
        }
        switch (zzbdmVar.zzfwr) {
            case 0:
                sb.append(zzbcl.zzg(parcel, i));
                return;
            case 1:
                sb.append(zzbcl.zzk(parcel, i));
                return;
            case 2:
                sb.append(zzbcl.zzi(parcel, i));
                return;
            case 3:
                sb.append(zzbcl.zzl(parcel, i));
                return;
            case 4:
                sb.append(zzbcl.zzn(parcel, i));
                return;
            case 5:
                sb.append(zzbcl.zzp(parcel, i));
                return;
            case 6:
                sb.append(zzbcl.zzc(parcel, i));
                return;
            case 7:
                String zzq = zzbcl.zzq(parcel, i);
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzn.zzgl(zzq));
                sb.append("\"");
                return;
            case 8:
                byte[] zzt = zzbcl.zzt(parcel, i);
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzb.encode(zzt));
                sb.append("\"");
                return;
            case 9:
                byte[] zzt2 = zzbcl.zzt(parcel, i);
                sb.append("\"");
                sb.append(com.google.android.gms.common.util.zzb.zzj(zzt2));
                sb.append("\"");
                return;
            case 10:
                Bundle zzs = zzbcl.zzs(parcel, i);
                Set<String> keySet = zzs.keySet();
                keySet.size();
                sb.append("{");
                boolean z = true;
                for (String str : keySet) {
                    if (!z) {
                        sb.append(",");
                    }
                    sb.append("\"");
                    sb.append(str);
                    sb.append("\"");
                    sb.append(":");
                    sb.append("\"");
                    sb.append(com.google.android.gms.common.util.zzn.zzgl(zzs.getString(str)));
                    sb.append("\"");
                    z = false;
                }
                sb.append("}");
                return;
            case 11:
                Parcel zzad = zzbcl.zzad(parcel, i);
                zzad.setDataPosition(0);
                zza(sb, zzbdmVar.zzaku(), zzad);
                return;
            default:
                throw new IllegalStateException("Unknown field type out");
        }
    }

    private final void zza(StringBuilder sb, Map<String, zzbdm<?, ?>> map, Parcel parcel) {
        Object valueOf;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, zzbdm<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().zzfwu, entry);
        }
        sb.append('{');
        int zzd = zzbcl.zzd(parcel);
        boolean z = false;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get(65535 & readInt);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                zzbdm<?, ?> zzbdmVar = (zzbdm) entry2.getValue();
                sb.append("\"");
                sb.append((String) entry2.getKey());
                sb.append("\":");
                if (zzbdmVar.zzakt()) {
                    switch (zzbdmVar.zzfwr) {
                        case 0:
                            valueOf = Integer.valueOf(zzbcl.zzg(parcel, readInt));
                            break;
                        case 1:
                            valueOf = zzbcl.zzk(parcel, readInt);
                            break;
                        case 2:
                            valueOf = Long.valueOf(zzbcl.zzi(parcel, readInt));
                            break;
                        case 3:
                            valueOf = Float.valueOf(zzbcl.zzl(parcel, readInt));
                            break;
                        case 4:
                            valueOf = Double.valueOf(zzbcl.zzn(parcel, readInt));
                            break;
                        case 5:
                            valueOf = zzbcl.zzp(parcel, readInt);
                            break;
                        case 6:
                            valueOf = Boolean.valueOf(zzbcl.zzc(parcel, readInt));
                            break;
                        case 7:
                            valueOf = zzbcl.zzq(parcel, readInt);
                            break;
                        case 8:
                        case 9:
                            valueOf = zzbcl.zzt(parcel, readInt);
                            break;
                        case 10:
                            valueOf = zzl(zzbcl.zzs(parcel, readInt));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int i = zzbdmVar.zzfwr;
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                    zzb(sb, zzbdmVar, zza(zzbdmVar, valueOf));
                } else {
                    zza(sb, zzbdmVar, parcel, readInt);
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == zzd) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(zzd);
        throw new zzbcm(sb3.toString(), parcel);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0005, code lost:
        if (r0 != 1) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Parcel zzaky() {
        int i = this.zzfxg;
        if (i == 0) {
            this.zzfxh = zzbcn.zze(this.zzfxe);
        }
        zzbcn.zzai(this.zzfxe, this.zzfxh);
        this.zzfxg = 2;
        return this.zzfxe;
    }

    private final void zzb(StringBuilder sb, zzbdm<?, ?> zzbdmVar, Object obj) {
        if (!zzbdmVar.zzfwq) {
            zza(sb, zzbdmVar.zzfwp, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            zza(sb, zzbdmVar.zzfwp, arrayList.get(i));
        }
        sb.append("]");
    }

    private static HashMap<String, String> zzl(Bundle bundle) {
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str : bundle.keySet()) {
            hashMap.put(str, bundle.getString(str));
        }
        return hashMap;
    }

    @Override // com.google.android.gms.internal.zzbdl
    public String toString() {
        zzbp.zzb(this.zzfwx, "Cannot convert to JSON on client side.");
        Parcel zzaky = zzaky();
        zzaky.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        zza(sb, this.zzfwx.zzgk(this.mClassName), zzaky);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbdr zzbdrVar;
        int zze = zzbcn.zze(parcel);
        zzbcn.zzc(parcel, 1, this.zzdxr);
        zzbcn.zza(parcel, 2, zzaky(), false);
        int i2 = this.zzfxf;
        if (i2 == 0) {
            zzbdrVar = null;
        } else if (i2 != 1 && i2 != 2) {
            int i3 = this.zzfxf;
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid creation type: ");
            sb.append(i3);
            throw new IllegalStateException(sb.toString());
        } else {
            zzbdrVar = this.zzfwx;
        }
        zzbcn.zza(parcel, 3, (Parcelable) zzbdrVar, i, false);
        zzbcn.zzai(parcel, zze);
    }

    @Override // com.google.android.gms.internal.zzbdo, com.google.android.gms.internal.zzbdl
    public final Object zzgi(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.internal.zzbdo, com.google.android.gms.internal.zzbdl
    public final boolean zzgj(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.internal.zzbdl
    public final Map<String, zzbdm<?, ?>> zzzz() {
        zzbdr zzbdrVar = this.zzfwx;
        if (zzbdrVar == null) {
            return null;
        }
        return zzbdrVar.zzgk(this.mClassName);
    }
}
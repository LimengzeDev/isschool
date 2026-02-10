package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzbp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class zzbdr extends zzbck {
    public static final Parcelable.Creator<zzbdr> CREATOR = new zzbdu();
    private int zzdxr;
    private final HashMap<String, Map<String, zzbdm<?, ?>>> zzfwz;
    private final ArrayList<zzbds> zzfxa = null;
    private final String zzfxb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbdr(int i, ArrayList<zzbds> arrayList, String str) {
        this.zzdxr = i;
        HashMap<String, Map<String, zzbdm<?, ?>>> hashMap = new HashMap<>();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzbds zzbdsVar = arrayList.get(i2);
            hashMap.put(zzbdsVar.className, zzbdsVar.zzakx());
        }
        this.zzfwz = hashMap;
        this.zzfxb = (String) zzbp.zzu(str);
        zzakv();
    }

    private final void zzakv() {
        for (String str : this.zzfwz.keySet()) {
            Map<String, zzbdm<?, ?>> map = this.zzfwz.get(str);
            for (String str2 : map.keySet()) {
                map.get(str2).zza(this);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.zzfwz.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map<String, zzbdm<?, ?>> map = this.zzfwz.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zze = zzbcn.zze(parcel);
        zzbcn.zzc(parcel, 1, this.zzdxr);
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzfwz.keySet()) {
            arrayList.add(new zzbds(str, this.zzfwz.get(str)));
        }
        zzbcn.zzc(parcel, 2, arrayList, false);
        zzbcn.zza(parcel, 3, this.zzfxb, false);
        zzbcn.zzai(parcel, zze);
    }

    public final String zzakw() {
        return this.zzfxb;
    }

    public final Map<String, zzbdm<?, ?>> zzgk(String str) {
        return this.zzfwz.get(str);
    }
}
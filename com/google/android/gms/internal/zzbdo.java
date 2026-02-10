package com.google.android.gms.internal;

public abstract class zzbdo extends zzbdl implements zzbco {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getClass().isInstance(obj)) {
            zzbdl zzbdlVar = (zzbdl) obj;
            for (zzbdm<?, ?> zzbdmVar : zzzz().values()) {
                if (zza(zzbdmVar)) {
                    if (!zzbdlVar.zza(zzbdmVar) || !zzb(zzbdmVar).equals(zzbdlVar.zzb(zzbdmVar))) {
                        return false;
                    }
                } else if (zzbdlVar.zza(zzbdmVar)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = 0;
        for (zzbdm<?, ?> zzbdmVar : zzzz().values()) {
            if (zza(zzbdmVar)) {
                i = (i * 31) + zzb(zzbdmVar).hashCode();
            }
        }
        return i;
    }

    @Override // com.google.android.gms.internal.zzbdl
    public Object zzgi(String str) {
        return null;
    }

    @Override // com.google.android.gms.internal.zzbdl
    public boolean zzgj(String str) {
        return false;
    }
}
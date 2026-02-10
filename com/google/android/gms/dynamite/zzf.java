package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

final class zzf implements DynamiteModule.zzd {
    @Override // com.google.android.gms.dynamite.DynamiteModule.zzd
    public final zzj zza(Context context, String str, zzi zziVar) throws DynamiteModule.zzc {
        int i;
        zzj zzjVar = new zzj();
        zzjVar.zzgpx = zziVar.zzad(context, str);
        zzjVar.zzgpy = zziVar.zzb(context, str, true);
        if (zzjVar.zzgpx == 0 && zzjVar.zzgpy == 0) {
            i = 0;
        } else if (zzjVar.zzgpy >= zzjVar.zzgpx) {
            zzjVar.zzgpz = 1;
            return zzjVar;
        } else {
            i = -1;
        }
        zzjVar.zzgpz = i;
        return zzjVar;
    }
}
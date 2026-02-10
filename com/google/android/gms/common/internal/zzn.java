package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

public final class zzn extends zze {
    private /* synthetic */ zzd zzftk;
    private IBinder zzfto;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzd zzdVar, int i, IBinder iBinder, Bundle bundle) {
        super(zzdVar, i, bundle);
        this.zzftk = zzdVar;
        this.zzfto = iBinder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
        if (r0 != false) goto L15;
     */
    @Override // com.google.android.gms.common.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean zzajo() {
        boolean zza;
        zzf zzfVar;
        zzf zzfVar2;
        boolean zza2;
        try {
            String interfaceDescriptor = this.zzfto.getInterfaceDescriptor();
            if (!this.zzftk.zzhd().equals(interfaceDescriptor)) {
                String zzhd = this.zzftk.zzhd();
                StringBuilder sb = new StringBuilder(String.valueOf(zzhd).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(zzhd);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.e("GmsClient", sb.toString());
                return false;
            }
            IInterface zzd = this.zzftk.zzd(this.zzfto);
            if (zzd != null) {
                zza = this.zzftk.zza(2, 4, (int) zzd);
                if (!zza) {
                    zza2 = this.zzftk.zza(3, 4, (int) zzd);
                }
                this.zzftk.zzftf = null;
                Bundle zzaeh = this.zzftk.zzaeh();
                zzfVar = this.zzftk.zzftb;
                if (zzfVar != null) {
                    zzfVar2 = this.zzftk.zzftb;
                    zzfVar2.onConnected(zzaeh);
                    return true;
                }
                return true;
            }
            return false;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.zze
    protected final void zzj(ConnectionResult connectionResult) {
        zzg zzgVar;
        zzg zzgVar2;
        zzgVar = this.zzftk.zzftc;
        if (zzgVar != null) {
            zzgVar2 = this.zzftk.zzftc;
            zzgVar2.onConnectionFailed(connectionResult);
        }
        this.zzftk.onConnectionFailed(connectionResult);
    }
}
package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzh extends Handler {
    private /* synthetic */ zzd zzftk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzd zzdVar, Looper looper) {
        super(looper);
        this.zzftk = zzdVar;
    }

    private static void zza(Message message) {
        ((zzi) message.obj).unregister();
    }

    private static boolean zzb(Message message) {
        return message.what == 2 || message.what == 1 || message.what == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        zzf zzfVar;
        zzf zzfVar2;
        ConnectionResult connectionResult;
        boolean zzajn;
        ConnectionResult connectionResult2;
        boolean z;
        if (this.zzftk.zzfth.get() != message.arg1) {
            if (zzb(message)) {
                zza(message);
            }
        } else if ((message.what == 1 || message.what == 7 || message.what == 4 || message.what == 5) && !this.zzftk.isConnecting()) {
            zza(message);
        } else {
            if (message.what == 4) {
                this.zzftk.zzftf = new ConnectionResult(message.arg2);
                zzajn = this.zzftk.zzajn();
                if (zzajn) {
                    z = this.zzftk.zzftg;
                    if (!z) {
                        this.zzftk.zza(3, (int) null);
                        return;
                    }
                }
                connectionResult2 = this.zzftk.zzftf;
                ConnectionResult connectionResult3 = connectionResult2 != null ? this.zzftk.zzftf : new ConnectionResult(8);
                this.zzftk.zzfsw.zzf(connectionResult3);
                this.zzftk.onConnectionFailed(connectionResult3);
            } else if (message.what == 5) {
                connectionResult = this.zzftk.zzftf;
                ConnectionResult connectionResult4 = connectionResult != null ? this.zzftk.zzftf : new ConnectionResult(8);
                this.zzftk.zzfsw.zzf(connectionResult4);
                this.zzftk.onConnectionFailed(connectionResult4);
            } else if (message.what == 3) {
                ConnectionResult connectionResult5 = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                this.zzftk.zzfsw.zzf(connectionResult5);
                this.zzftk.onConnectionFailed(connectionResult5);
            } else if (message.what == 6) {
                this.zzftk.zza(5, (int) null);
                zzfVar = this.zzftk.zzftb;
                if (zzfVar != null) {
                    zzfVar2 = this.zzftk.zzftb;
                    zzfVar2.onConnectionSuspended(message.arg2);
                }
                this.zzftk.onConnectionSuspended(message.arg2);
                this.zzftk.zza(5, 1, (int) null);
            } else if (message.what == 2 && !this.zzftk.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((zzi) message.obj).zzajp();
            } else {
                int i = message.what;
                StringBuilder sb = new StringBuilder(45);
                sb.append("Don't know how to handle message: ");
                sb.append(i);
                Log.wtf("GmsClient", sb.toString(), new Exception());
            }
        }
    }
}
package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.android.SystemUtils;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzah extends zzaf implements Handler.Callback {
    private final Context mApplicationContext;
    private final Handler mHandler;
    private final HashMap<zzag, zzai> zzfux = new HashMap<>();
    private final com.google.android.gms.common.stats.zza zzfuy = com.google.android.gms.common.stats.zza.zzakz();
    private final long zzfuz = 5000;
    private final long zzfva = 300000;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzah(Context context) {
        this.mApplicationContext = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.zzfux) {
                zzag zzagVar = (zzag) message.obj;
                zzai zzaiVar = this.zzfux.get(zzagVar);
                if (zzaiVar != null && zzaiVar.zzakj()) {
                    if (zzaiVar.isBound()) {
                        zzaiVar.zzgd("GmsClientSupervisor");
                    }
                    this.zzfux.remove(zzagVar);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.zzfux) {
                zzag zzagVar2 = (zzag) message.obj;
                zzai zzaiVar2 = this.zzfux.get(zzagVar2);
                if (zzaiVar2 != null && zzaiVar2.getState() == 3) {
                    String valueOf = String.valueOf(zzagVar2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.wtf("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = zzaiVar2.getComponentName();
                    if (componentName == null) {
                        componentName = zzagVar2.getComponentName();
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(zzagVar2.getPackage(), SystemUtils.UNKNOWN);
                    }
                    zzaiVar2.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzaf
    public final boolean zza(zzag zzagVar, ServiceConnection serviceConnection, String str) {
        boolean isBound;
        zzbp.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzfux) {
            zzai zzaiVar = this.zzfux.get(zzagVar);
            if (zzaiVar == null) {
                zzaiVar = new zzai(this, zzagVar);
                zzaiVar.zza(serviceConnection, str);
                zzaiVar.zzgc(str);
                this.zzfux.put(zzagVar, zzaiVar);
            } else {
                this.mHandler.removeMessages(0, zzagVar);
                if (zzaiVar.zza(serviceConnection)) {
                    String valueOf = String.valueOf(zzagVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
                zzaiVar.zza(serviceConnection, str);
                int state = zzaiVar.getState();
                if (state == 1) {
                    serviceConnection.onServiceConnected(zzaiVar.getComponentName(), zzaiVar.getBinder());
                } else if (state == 2) {
                    zzaiVar.zzgc(str);
                }
            }
            isBound = zzaiVar.isBound();
        }
        return isBound;
    }

    @Override // com.google.android.gms.common.internal.zzaf
    protected final void zzb(zzag zzagVar, ServiceConnection serviceConnection, String str) {
        zzbp.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzfux) {
            zzai zzaiVar = this.zzfux.get(zzagVar);
            if (zzaiVar == null) {
                String valueOf = String.valueOf(zzagVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (!zzaiVar.zza(serviceConnection)) {
                String valueOf2 = String.valueOf(zzagVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            } else {
                zzaiVar.zzb(serviceConnection, str);
                if (zzaiVar.zzakj()) {
                    this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzagVar), this.zzfuz);
                }
            }
        }
    }
}
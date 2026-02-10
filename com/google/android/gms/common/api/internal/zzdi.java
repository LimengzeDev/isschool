package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzdi extends Handler {
    private /* synthetic */ zzdg zzfpo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdi(zzdg zzdgVar, Looper looper) {
        super(looper);
        this.zzfpo = zzdgVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        zzdg zzdgVar;
        zzdg zzdgVar2;
        zzdg zzdgVar3;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                String valueOf = String.valueOf(runtimeException.getMessage());
                Log.e("TransformedResultImpl", valueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(valueOf) : new String("Runtime exception on the transformation worker thread: "));
                throw runtimeException;
            }
            int i2 = message.what;
            StringBuilder sb = new StringBuilder(70);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i2);
            Log.e("TransformedResultImpl", sb.toString());
            return;
        }
        PendingResult<?> pendingResult = (PendingResult) message.obj;
        obj = this.zzfpo.zzfje;
        synchronized (obj) {
            if (pendingResult == null) {
                zzdgVar3 = this.zzfpo.zzfph;
                zzdgVar3.zzd(new Status(13, "Transform returned null"));
            } else if (pendingResult instanceof zzcu) {
                zzdgVar2 = this.zzfpo.zzfph;
                zzdgVar2.zzd(((zzcu) pendingResult).getStatus());
            } else {
                zzdgVar = this.zzfpo.zzfph;
                zzdgVar.zza(pendingResult);
            }
        }
    }
}
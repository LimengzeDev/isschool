package com.google.android.gms.common.api.internal;

import android.os.Handler;

final class zzbq implements zzl {
    private /* synthetic */ zzbp zzfnt;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbq(zzbp zzbpVar) {
        this.zzfnt = zzbpVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzl
    public final void zzbe(boolean z) {
        Handler handler;
        Handler handler2;
        handler = this.zzfnt.mHandler;
        handler2 = this.zzfnt.mHandler;
        handler.sendMessage(handler2.obtainMessage(1, Boolean.valueOf(z)));
    }
}
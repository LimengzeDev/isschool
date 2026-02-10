package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.zzcg;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzx extends zzu {
    private /* synthetic */ Intent val$intent;
    private /* synthetic */ int val$requestCode;
    private /* synthetic */ zzcg zzftw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzx(Intent intent, zzcg zzcgVar, int i) {
        this.val$intent = intent;
        this.zzftw = zzcgVar;
        this.val$requestCode = i;
    }

    @Override // com.google.android.gms.common.internal.zzu
    public final void zzakb() {
        Intent intent = this.val$intent;
        if (intent != null) {
            this.zzftw.startActivityForResult(intent, this.val$requestCode);
        }
    }
}
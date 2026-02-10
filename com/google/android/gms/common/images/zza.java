package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.internal.zzbcj;

public abstract class zza {
    final zzb zzfro;
    protected int zzfrq;
    private int zzfrp = 0;
    private boolean zzfrr = false;
    private boolean zzfrs = true;
    private boolean zzfrt = false;
    private boolean zzfru = true;

    public zza(Uri uri, int i) {
        this.zzfrq = 0;
        this.zzfro = new zzb(uri);
        this.zzfrq = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Context context, Bitmap bitmap, boolean z) {
        com.google.android.gms.common.internal.zzc.zzr(bitmap);
        zza(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Context context, zzbcj zzbcjVar) {
        if (this.zzfru) {
            zza(null, false, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Context context, zzbcj zzbcjVar, boolean z) {
        int i = this.zzfrq;
        zza(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }

    protected abstract void zza(Drawable drawable, boolean z, boolean z2, boolean z3);

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zzc(boolean z, boolean z2) {
        return (!this.zzfrs || z2 || z) ? false : true;
    }
}
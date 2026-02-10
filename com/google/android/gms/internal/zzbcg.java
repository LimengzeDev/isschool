package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;

final class zzbcg extends Drawable.ConstantState {
    private zzbcg() {
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        zzbcf zzbcfVar;
        zzbcfVar = zzbcf.zzfsk;
        return zzbcfVar;
    }
}
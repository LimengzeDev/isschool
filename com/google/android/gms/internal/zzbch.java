package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzbch extends Drawable.ConstantState {
    int mChangingConfigurations;
    int zzfsm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbch(zzbch zzbchVar) {
        if (zzbchVar != null) {
            this.mChangingConfigurations = zzbchVar.mChangingConfigurations;
            this.zzfsm = zzbchVar.zzfsm;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new zzbcd(this);
    }
}
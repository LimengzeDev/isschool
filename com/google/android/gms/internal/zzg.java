package com.google.android.gms.internal;

import com.google.android.exoplayer2.DefaultLoadControl;

public final class zzg implements zzx {
    private int zzn;
    private int zzo;
    private final int zzp;
    private final float zzq;

    public zzg() {
        this(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1, 1.0f);
    }

    private zzg(int i, int i2, float f) {
        this.zzn = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        this.zzp = 1;
        this.zzq = 1.0f;
    }

    @Override // com.google.android.gms.internal.zzx
    public final int zza() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.zzx
    public final void zza(zzaa zzaaVar) throws zzaa {
        int i = this.zzo + 1;
        this.zzo = i;
        int i2 = this.zzn;
        this.zzn = (int) (i2 + (i2 * this.zzq));
        if (!(i <= this.zzp)) {
            throw zzaaVar;
        }
    }

    @Override // com.google.android.gms.internal.zzx
    public final int zzb() {
        return this.zzo;
    }
}
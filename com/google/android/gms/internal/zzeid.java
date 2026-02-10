package com.google.android.gms.internal;

import java.io.IOException;

public final class zzeid extends zzeha<zzeid> {
    private static volatile zzeid[] zznkg;
    public String zznkh = "";

    public zzeid() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    public static zzeid[] zzcfa() {
        if (zznkg == null) {
            synchronized (zzehe.zzngo) {
                if (zznkg == null) {
                    zznkg = new zzeid[0];
                }
            }
        }
        return zznkg;
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        while (true) {
            int zzcby = zzegxVar.zzcby();
            if (zzcby == 0) {
                return this;
            }
            if (zzcby == 10) {
                this.zznkh = zzegxVar.readString();
            } else if (!super.zza(zzegxVar, zzcby)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        String str = this.zznkh;
        if (str != null && !str.equals("")) {
            zzegyVar.zzl(1, this.zznkh);
        }
        super.zza(zzegyVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        int zzn = super.zzn();
        String str = this.zznkh;
        return (str == null || str.equals("")) ? zzn : zzn + zzegy.zzm(1, this.zznkh);
    }
}
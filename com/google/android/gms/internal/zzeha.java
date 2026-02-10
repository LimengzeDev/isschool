package com.google.android.gms.internal;

import com.google.android.gms.internal.zzeha;
import java.io.IOException;

public abstract class zzeha<M extends zzeha<M>> extends zzehg {
    protected zzehc zzngg;

    public final <T> T zza(zzehb<M, T> zzehbVar) {
        zzehd zzhi;
        zzehc zzehcVar = this.zzngg;
        if (zzehcVar == null || (zzhi = zzehcVar.zzhi(zzehbVar.tag >>> 3)) == null) {
            return null;
        }
        return (T) zzhi.zzb(zzehbVar);
    }

    @Override // com.google.android.gms.internal.zzehg
    public void zza(zzegy zzegyVar) throws IOException {
        if (this.zzngg == null) {
            return;
        }
        for (int i = 0; i < this.zzngg.size(); i++) {
            this.zzngg.zzhj(i).zza(zzegyVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zza(zzegx zzegxVar, int i) throws IOException {
        int position = zzegxVar.getPosition();
        if (zzegxVar.zzha(i)) {
            int i2 = i >>> 3;
            zzehi zzehiVar = new zzehi(i, zzegxVar.zzad(position, zzegxVar.getPosition() - position));
            zzehd zzehdVar = null;
            zzehc zzehcVar = this.zzngg;
            if (zzehcVar == null) {
                this.zzngg = new zzehc();
            } else {
                zzehdVar = zzehcVar.zzhi(i2);
            }
            if (zzehdVar == null) {
                zzehdVar = new zzehd();
                this.zzngg.zza(i2, zzehdVar);
            }
            zzehdVar.zza(zzehiVar);
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzehg
    /* renamed from: zzceh */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzehe.zza(this, m);
        return m;
    }

    @Override // com.google.android.gms.internal.zzehg
    public /* synthetic */ zzehg zzcei() throws CloneNotSupportedException {
        return (zzeha) clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzehg
    public int zzn() {
        if (this.zzngg != null) {
            int i = 0;
            for (int i2 = 0; i2 < this.zzngg.size(); i2++) {
                i += this.zzngg.zzhj(i2).zzn();
            }
            return i;
        }
        return 0;
    }
}
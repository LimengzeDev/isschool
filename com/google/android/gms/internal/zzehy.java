package com.google.android.gms.internal;

import java.io.IOException;

public final class zzehy extends zzeha<zzehy> implements Cloneable {
    private int zzime = 0;
    private String zznjf = "";
    private String version = "";

    public zzehy() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    /* renamed from: zzceu */
    public zzehy clone() {
        try {
            return (zzehy) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzehy) {
            zzehy zzehyVar = (zzehy) obj;
            if (this.zzime != zzehyVar.zzime) {
                return false;
            }
            String str = this.zznjf;
            if (str == null) {
                if (zzehyVar.zznjf != null) {
                    return false;
                }
            } else if (!str.equals(zzehyVar.zznjf)) {
                return false;
            }
            String str2 = this.version;
            if (str2 == null) {
                if (zzehyVar.version != null) {
                    return false;
                }
            } else if (!str2.equals(zzehyVar.version)) {
                return false;
            }
            return (this.zzngg == null || this.zzngg.isEmpty()) ? zzehyVar.zzngg == null || zzehyVar.zzngg.isEmpty() : this.zzngg.equals(zzehyVar.zzngg);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.zzime) * 31;
        String str = this.zznjf;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.version;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        if (this.zzngg != null && !this.zzngg.isEmpty()) {
            i = this.zzngg.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        while (true) {
            int zzcby = zzegxVar.zzcby();
            if (zzcby == 0) {
                return this;
            }
            if (zzcby == 8) {
                this.zzime = zzegxVar.zzcdz();
            } else if (zzcby == 18) {
                this.zznjf = zzegxVar.readString();
            } else if (zzcby == 26) {
                this.version = zzegxVar.readString();
            } else if (!super.zza(zzegxVar, zzcby)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        int i = this.zzime;
        if (i != 0) {
            zzegyVar.zzv(1, i);
        }
        String str = this.zznjf;
        if (str != null && !str.equals("")) {
            zzegyVar.zzl(2, this.zznjf);
        }
        String str2 = this.version;
        if (str2 != null && !str2.equals("")) {
            zzegyVar.zzl(3, this.version);
        }
        super.zza(zzegyVar);
    }

    @Override // com.google.android.gms.internal.zzeha
    public final /* synthetic */ zzehy zzceh() throws CloneNotSupportedException {
        return (zzehy) clone();
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zzcei() throws CloneNotSupportedException {
        return (zzehy) clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        int zzn = super.zzn();
        int i = this.zzime;
        if (i != 0) {
            zzn += zzegy.zzaf(1, i);
        }
        String str = this.zznjf;
        if (str != null && !str.equals("")) {
            zzn += zzegy.zzm(2, this.zznjf);
        }
        String str2 = this.version;
        return (str2 == null || str2.equals("")) ? zzn : zzn + zzegy.zzm(3, this.version);
    }
}
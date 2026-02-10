package com.google.android.gms.internal;

import java.io.IOException;

public final class zzeic extends zzeha<zzeic> implements Cloneable {
    private int zznke = -1;
    private int zznkf = 0;

    public zzeic() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    /* renamed from: zzcez */
    public zzeic clone() {
        try {
            return (zzeic) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeic) {
            zzeic zzeicVar = (zzeic) obj;
            if (this.zznke == zzeicVar.zznke && this.zznkf == zzeicVar.zznkf) {
                return (this.zzngg == null || this.zzngg.isEmpty()) ? zzeicVar.zzngg == null || zzeicVar.zzngg.isEmpty() : this.zzngg.equals(zzeicVar.zzngg);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((getClass().getName().hashCode() + 527) * 31) + this.zznke) * 31) + this.zznkf) * 31) + ((this.zzngg == null || this.zzngg.isEmpty()) ? 0 : this.zzngg.hashCode());
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        int position;
        while (true) {
            int zzcby = zzegxVar.zzcby();
            if (zzcby == 0) {
                return this;
            }
            if (zzcby == 8) {
                position = zzegxVar.getPosition();
                int zzcdz = zzegxVar.zzcdz();
                switch (zzcdz) {
                    case -1:
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        this.zznke = zzcdz;
                        break;
                    default:
                        zzegxVar.zzhb(position);
                        zza(zzegxVar, zzcby);
                        break;
                }
            } else if (zzcby == 16) {
                position = zzegxVar.getPosition();
                int zzcdz2 = zzegxVar.zzcdz();
                if (zzcdz2 != 100) {
                    switch (zzcdz2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                            break;
                        default:
                            zzegxVar.zzhb(position);
                            zza(zzegxVar, zzcby);
                            break;
                    }
                }
                this.zznkf = zzcdz2;
            } else if (!super.zza(zzegxVar, zzcby)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        int i = this.zznke;
        if (i != -1) {
            zzegyVar.zzv(1, i);
        }
        int i2 = this.zznkf;
        if (i2 != 0) {
            zzegyVar.zzv(2, i2);
        }
        super.zza(zzegyVar);
    }

    @Override // com.google.android.gms.internal.zzeha
    public final /* synthetic */ zzeic zzceh() throws CloneNotSupportedException {
        return (zzeic) clone();
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zzcei() throws CloneNotSupportedException {
        return (zzeic) clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        int zzn = super.zzn();
        int i = this.zznke;
        if (i != -1) {
            zzn += zzegy.zzaf(1, i);
        }
        int i2 = this.zznkf;
        return i2 != 0 ? zzn + zzegy.zzaf(2, i2) : zzn;
    }
}
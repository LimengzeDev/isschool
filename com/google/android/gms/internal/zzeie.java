package com.google.android.gms.internal;

import java.io.IOException;

public final class zzeie extends zzeha<zzeie> {
    public String zznkh = "";
    public String zznki = "";
    public long zznkj = 0;
    public String zznkk = "";
    public long zznkl = 0;
    public long zzgcb = 0;
    public String zznkm = "";
    public String zznkn = "";
    public String zznko = "";
    public String zznkp = "";
    public String zznkq = "";
    public int zznkr = 0;
    public zzeid[] zznks = zzeid.zzcfa();

    public zzeie() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    public static zzeie zzaz(byte[] bArr) throws zzehf {
        return (zzeie) zzehg.zza(new zzeie(), bArr);
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        while (true) {
            int zzcby = zzegxVar.zzcby();
            switch (zzcby) {
                case 0:
                    return this;
                case 10:
                    this.zznkh = zzegxVar.readString();
                    break;
                case 18:
                    this.zznki = zzegxVar.readString();
                    break;
                case 24:
                    this.zznkj = zzegxVar.zzcbz();
                    break;
                case 34:
                    this.zznkk = zzegxVar.readString();
                    break;
                case 40:
                    this.zznkl = zzegxVar.zzcbz();
                    break;
                case 48:
                    this.zzgcb = zzegxVar.zzcbz();
                    break;
                case 58:
                    this.zznkm = zzegxVar.readString();
                    break;
                case 66:
                    this.zznkn = zzegxVar.readString();
                    break;
                case 74:
                    this.zznko = zzegxVar.readString();
                    break;
                case 82:
                    this.zznkp = zzegxVar.readString();
                    break;
                case 90:
                    this.zznkq = zzegxVar.readString();
                    break;
                case 96:
                    this.zznkr = zzegxVar.zzcdz();
                    break;
                case 106:
                    int zzb = zzehj.zzb(zzegxVar, 106);
                    zzeid[] zzeidVarArr = this.zznks;
                    int length = zzeidVarArr == null ? 0 : zzeidVarArr.length;
                    int i = zzb + length;
                    zzeid[] zzeidVarArr2 = new zzeid[i];
                    if (length != 0) {
                        System.arraycopy(zzeidVarArr, 0, zzeidVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        zzeidVarArr2[length] = new zzeid();
                        zzegxVar.zza(zzeidVarArr2[length]);
                        zzegxVar.zzcby();
                        length++;
                    }
                    zzeidVarArr2[length] = new zzeid();
                    zzegxVar.zza(zzeidVarArr2[length]);
                    this.zznks = zzeidVarArr2;
                    break;
                default:
                    if (super.zza(zzegxVar, zzcby)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        String str = this.zznkh;
        if (str != null && !str.equals("")) {
            zzegyVar.zzl(1, this.zznkh);
        }
        String str2 = this.zznki;
        if (str2 != null && !str2.equals("")) {
            zzegyVar.zzl(2, this.zznki);
        }
        long j = this.zznkj;
        if (j != 0) {
            zzegyVar.zze(3, j);
        }
        String str3 = this.zznkk;
        if (str3 != null && !str3.equals("")) {
            zzegyVar.zzl(4, this.zznkk);
        }
        long j2 = this.zznkl;
        if (j2 != 0) {
            zzegyVar.zze(5, j2);
        }
        long j3 = this.zzgcb;
        if (j3 != 0) {
            zzegyVar.zze(6, j3);
        }
        String str4 = this.zznkm;
        if (str4 != null && !str4.equals("")) {
            zzegyVar.zzl(7, this.zznkm);
        }
        String str5 = this.zznkn;
        if (str5 != null && !str5.equals("")) {
            zzegyVar.zzl(8, this.zznkn);
        }
        String str6 = this.zznko;
        if (str6 != null && !str6.equals("")) {
            zzegyVar.zzl(9, this.zznko);
        }
        String str7 = this.zznkp;
        if (str7 != null && !str7.equals("")) {
            zzegyVar.zzl(10, this.zznkp);
        }
        String str8 = this.zznkq;
        if (str8 != null && !str8.equals("")) {
            zzegyVar.zzl(11, this.zznkq);
        }
        int i = this.zznkr;
        if (i != 0) {
            zzegyVar.zzv(12, i);
        }
        zzeid[] zzeidVarArr = this.zznks;
        if (zzeidVarArr != null && zzeidVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzeid[] zzeidVarArr2 = this.zznks;
                if (i2 >= zzeidVarArr2.length) {
                    break;
                }
                zzeid zzeidVar = zzeidVarArr2[i2];
                if (zzeidVar != null) {
                    zzegyVar.zza(13, zzeidVar);
                }
                i2++;
            }
        }
        super.zza(zzegyVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        int zzn = super.zzn();
        String str = this.zznkh;
        if (str != null && !str.equals("")) {
            zzn += zzegy.zzm(1, this.zznkh);
        }
        String str2 = this.zznki;
        if (str2 != null && !str2.equals("")) {
            zzn += zzegy.zzm(2, this.zznki);
        }
        long j = this.zznkj;
        if (j != 0) {
            zzn += zzegy.zzg(3, j);
        }
        String str3 = this.zznkk;
        if (str3 != null && !str3.equals("")) {
            zzn += zzegy.zzm(4, this.zznkk);
        }
        long j2 = this.zznkl;
        if (j2 != 0) {
            zzn += zzegy.zzg(5, j2);
        }
        long j3 = this.zzgcb;
        if (j3 != 0) {
            zzn += zzegy.zzg(6, j3);
        }
        String str4 = this.zznkm;
        if (str4 != null && !str4.equals("")) {
            zzn += zzegy.zzm(7, this.zznkm);
        }
        String str5 = this.zznkn;
        if (str5 != null && !str5.equals("")) {
            zzn += zzegy.zzm(8, this.zznkn);
        }
        String str6 = this.zznko;
        if (str6 != null && !str6.equals("")) {
            zzn += zzegy.zzm(9, this.zznko);
        }
        String str7 = this.zznkp;
        if (str7 != null && !str7.equals("")) {
            zzn += zzegy.zzm(10, this.zznkp);
        }
        String str8 = this.zznkq;
        if (str8 != null && !str8.equals("")) {
            zzn += zzegy.zzm(11, this.zznkq);
        }
        int i = this.zznkr;
        if (i != 0) {
            zzn += zzegy.zzaf(12, i);
        }
        zzeid[] zzeidVarArr = this.zznks;
        if (zzeidVarArr != null && zzeidVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzeid[] zzeidVarArr2 = this.zznks;
                if (i2 >= zzeidVarArr2.length) {
                    break;
                }
                zzeid zzeidVar = zzeidVarArr2[i2];
                if (zzeidVar != null) {
                    zzn += zzegy.zzb(13, zzeidVar);
                }
                i2++;
            }
        }
        return zzn;
    }
}
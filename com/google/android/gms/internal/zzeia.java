package com.google.android.gms.internal;

import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.io.IOException;
import java.util.Arrays;

public final class zzeia extends zzeha<zzeia> implements Cloneable {
    public long zznjk = 0;
    public long zznjl = 0;
    private long zznjm = 0;
    private String tag = "";
    private int zznjn = 0;
    private int zzaju = 0;
    private boolean zzlwn = false;
    private zzeib[] zznjo = zzeib.zzcex();
    private byte[] zznjp = zzehj.zznha;
    private zzehy zznjq = null;
    public byte[] zznjr = zzehj.zznha;
    private String zznjs = "";
    private String zznjt = "";
    private zzehx zznju = null;
    private String zznjv = "";
    public long zznjw = 180000;
    private zzehz zznjx = null;
    public byte[] zznjy = zzehj.zznha;
    private String zznjz = "";
    private int zznka = 0;
    private int[] zznkb = zzehj.zzngu;
    private long zznkc = 0;
    private zzeic zzmqy = null;

    public zzeia() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    /* renamed from: zzcew */
    public final zzeia clone() {
        try {
            zzeia zzeiaVar = (zzeia) super.clone();
            zzeib[] zzeibVarArr = this.zznjo;
            if (zzeibVarArr != null && zzeibVarArr.length > 0) {
                zzeiaVar.zznjo = new zzeib[zzeibVarArr.length];
                int i = 0;
                while (true) {
                    zzeib[] zzeibVarArr2 = this.zznjo;
                    if (i >= zzeibVarArr2.length) {
                        break;
                    }
                    if (zzeibVarArr2[i] != null) {
                        zzeiaVar.zznjo[i] = (zzeib) zzeibVarArr2[i].clone();
                    }
                    i++;
                }
            }
            zzehy zzehyVar = this.zznjq;
            if (zzehyVar != null) {
                zzeiaVar.zznjq = (zzehy) zzehyVar.clone();
            }
            zzehx zzehxVar = this.zznju;
            if (zzehxVar != null) {
                zzeiaVar.zznju = (zzehx) zzehxVar.clone();
            }
            zzehz zzehzVar = this.zznjx;
            if (zzehzVar != null) {
                zzeiaVar.zznjx = (zzehz) zzehzVar.clone();
            }
            int[] iArr = this.zznkb;
            if (iArr != null && iArr.length > 0) {
                zzeiaVar.zznkb = (int[]) iArr.clone();
            }
            zzeic zzeicVar = this.zzmqy;
            if (zzeicVar != null) {
                zzeiaVar.zzmqy = (zzeic) zzeicVar.clone();
            }
            return zzeiaVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeia) {
            zzeia zzeiaVar = (zzeia) obj;
            if (this.zznjk == zzeiaVar.zznjk && this.zznjl == zzeiaVar.zznjl && this.zznjm == zzeiaVar.zznjm) {
                String str = this.tag;
                if (str == null) {
                    if (zzeiaVar.tag != null) {
                        return false;
                    }
                } else if (!str.equals(zzeiaVar.tag)) {
                    return false;
                }
                if (this.zznjn == zzeiaVar.zznjn && this.zzaju == zzeiaVar.zzaju && this.zzlwn == zzeiaVar.zzlwn && zzehe.equals(this.zznjo, zzeiaVar.zznjo) && Arrays.equals(this.zznjp, zzeiaVar.zznjp)) {
                    zzehy zzehyVar = this.zznjq;
                    if (zzehyVar == null) {
                        if (zzeiaVar.zznjq != null) {
                            return false;
                        }
                    } else if (!zzehyVar.equals(zzeiaVar.zznjq)) {
                        return false;
                    }
                    if (Arrays.equals(this.zznjr, zzeiaVar.zznjr)) {
                        String str2 = this.zznjs;
                        if (str2 == null) {
                            if (zzeiaVar.zznjs != null) {
                                return false;
                            }
                        } else if (!str2.equals(zzeiaVar.zznjs)) {
                            return false;
                        }
                        String str3 = this.zznjt;
                        if (str3 == null) {
                            if (zzeiaVar.zznjt != null) {
                                return false;
                            }
                        } else if (!str3.equals(zzeiaVar.zznjt)) {
                            return false;
                        }
                        zzehx zzehxVar = this.zznju;
                        if (zzehxVar == null) {
                            if (zzeiaVar.zznju != null) {
                                return false;
                            }
                        } else if (!zzehxVar.equals(zzeiaVar.zznju)) {
                            return false;
                        }
                        String str4 = this.zznjv;
                        if (str4 == null) {
                            if (zzeiaVar.zznjv != null) {
                                return false;
                            }
                        } else if (!str4.equals(zzeiaVar.zznjv)) {
                            return false;
                        }
                        if (this.zznjw != zzeiaVar.zznjw) {
                            return false;
                        }
                        zzehz zzehzVar = this.zznjx;
                        if (zzehzVar == null) {
                            if (zzeiaVar.zznjx != null) {
                                return false;
                            }
                        } else if (!zzehzVar.equals(zzeiaVar.zznjx)) {
                            return false;
                        }
                        if (Arrays.equals(this.zznjy, zzeiaVar.zznjy)) {
                            String str5 = this.zznjz;
                            if (str5 == null) {
                                if (zzeiaVar.zznjz != null) {
                                    return false;
                                }
                            } else if (!str5.equals(zzeiaVar.zznjz)) {
                                return false;
                            }
                            if (this.zznka == zzeiaVar.zznka && zzehe.equals(this.zznkb, zzeiaVar.zznkb) && this.zznkc == zzeiaVar.zznkc) {
                                zzeic zzeicVar = this.zzmqy;
                                if (zzeicVar == null) {
                                    if (zzeiaVar.zzmqy != null) {
                                        return false;
                                    }
                                } else if (!zzeicVar.equals(zzeiaVar.zzmqy)) {
                                    return false;
                                }
                                return (this.zzngg == null || this.zzngg.isEmpty()) ? zzeiaVar.zzngg == null || zzeiaVar.zzngg.isEmpty() : this.zzngg.equals(zzeiaVar.zzngg);
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zznjk;
        long j2 = this.zznjl;
        long j3 = this.zznjm;
        int hashCode = (((((((getClass().getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.tag;
        int i = 0;
        int hashCode2 = ((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zznjn) * 31) + this.zzaju) * 31) + (this.zzlwn ? 1231 : 1237)) * 31) + zzehe.hashCode(this.zznjo)) * 31) + Arrays.hashCode(this.zznjp);
        zzehy zzehyVar = this.zznjq;
        int hashCode3 = ((((hashCode2 * 31) + (zzehyVar == null ? 0 : zzehyVar.hashCode())) * 31) + Arrays.hashCode(this.zznjr)) * 31;
        String str2 = this.zznjs;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zznjt;
        int hashCode5 = hashCode4 + (str3 == null ? 0 : str3.hashCode());
        zzehx zzehxVar = this.zznju;
        int hashCode6 = ((hashCode5 * 31) + (zzehxVar == null ? 0 : zzehxVar.hashCode())) * 31;
        String str4 = this.zznjv;
        int hashCode7 = str4 == null ? 0 : str4.hashCode();
        long j4 = this.zznjw;
        int i2 = ((hashCode6 + hashCode7) * 31) + ((int) (j4 ^ (j4 >>> 32)));
        zzehz zzehzVar = this.zznjx;
        int hashCode8 = ((((i2 * 31) + (zzehzVar == null ? 0 : zzehzVar.hashCode())) * 31) + Arrays.hashCode(this.zznjy)) * 31;
        String str5 = this.zznjz;
        int hashCode9 = str5 == null ? 0 : str5.hashCode();
        long j5 = this.zznkc;
        int hashCode10 = ((((((hashCode8 + hashCode9) * 31) + this.zznka) * 31) + zzehe.hashCode(this.zznkb)) * 31) + ((int) (j5 ^ (j5 >>> 32)));
        zzeic zzeicVar = this.zzmqy;
        int hashCode11 = ((hashCode10 * 31) + (zzeicVar == null ? 0 : zzeicVar.hashCode())) * 31;
        if (this.zzngg != null && !this.zzngg.isEmpty()) {
            i = this.zzngg.hashCode();
        }
        return hashCode11 + i;
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        zzehg zzehgVar;
        while (true) {
            int zzcby = zzegxVar.zzcby();
            switch (zzcby) {
                case 0:
                    return this;
                case 8:
                    this.zznjk = zzegxVar.zzcbz();
                    continue;
                case 18:
                    this.tag = zzegxVar.readString();
                    continue;
                case 26:
                    int zzb = zzehj.zzb(zzegxVar, 26);
                    zzeib[] zzeibVarArr = this.zznjo;
                    int length = zzeibVarArr == null ? 0 : zzeibVarArr.length;
                    int i = zzb + length;
                    zzeib[] zzeibVarArr2 = new zzeib[i];
                    if (length != 0) {
                        System.arraycopy(zzeibVarArr, 0, zzeibVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        zzeibVarArr2[length] = new zzeib();
                        zzegxVar.zza(zzeibVarArr2[length]);
                        zzegxVar.zzcby();
                        length++;
                    }
                    zzeibVarArr2[length] = new zzeib();
                    zzegxVar.zza(zzeibVarArr2[length]);
                    this.zznjo = zzeibVarArr2;
                    continue;
                case 34:
                    this.zznjp = zzegxVar.readBytes();
                    continue;
                case 50:
                    this.zznjr = zzegxVar.readBytes();
                    continue;
                case 58:
                    if (this.zznju == null) {
                        this.zznju = new zzehx();
                    }
                    zzehgVar = this.zznju;
                    break;
                case 66:
                    this.zznjs = zzegxVar.readString();
                    continue;
                case 74:
                    if (this.zznjq == null) {
                        this.zznjq = new zzehy();
                    }
                    zzehgVar = this.zznjq;
                    break;
                case 80:
                    this.zzlwn = zzegxVar.zzcea();
                    continue;
                case 88:
                    this.zznjn = zzegxVar.zzcdz();
                    continue;
                case 96:
                    this.zzaju = zzegxVar.zzcdz();
                    continue;
                case 106:
                    this.zznjt = zzegxVar.readString();
                    continue;
                case 114:
                    this.zznjv = zzegxVar.readString();
                    continue;
                case 120:
                    this.zznjw = zzegxVar.zzceb();
                    continue;
                case 130:
                    if (this.zznjx == null) {
                        this.zznjx = new zzehz();
                    }
                    zzehgVar = this.zznjx;
                    break;
                case NET_DVR_LOG_TYPE.MINOR_REMOTE_RECFILE_OUTPUT /* 136 */:
                    this.zznjl = zzegxVar.zzcbz();
                    continue;
                case NET_DVR_LOG_TYPE.MINOR_LOCAL_STOP_REC_CDRW /* 146 */:
                    this.zznjy = zzegxVar.readBytes();
                    continue;
                case NET_DVR_LOG_TYPE.MINOR_REMOTE_INQUEST_RESUME /* 152 */:
                    int position = zzegxVar.getPosition();
                    int zzcdz = zzegxVar.zzcdz();
                    if (zzcdz == 0 || zzcdz == 1 || zzcdz == 2) {
                        this.zznka = zzcdz;
                        continue;
                    } else {
                        zzegxVar.zzhb(position);
                        zza(zzegxVar, zzcby);
                    }
                    break;
                case 160:
                    int zzb2 = zzehj.zzb(zzegxVar, 160);
                    int[] iArr = this.zznkb;
                    int length2 = iArr == null ? 0 : iArr.length;
                    int i2 = zzb2 + length2;
                    int[] iArr2 = new int[i2];
                    if (length2 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        iArr2[length2] = zzegxVar.zzcdz();
                        zzegxVar.zzcby();
                        length2++;
                    }
                    iArr2[length2] = zzegxVar.zzcdz();
                    this.zznkb = iArr2;
                    continue;
                case 162:
                    int zzgn = zzegxVar.zzgn(zzegxVar.zzccj());
                    int position2 = zzegxVar.getPosition();
                    int i3 = 0;
                    while (zzegxVar.zzcef() > 0) {
                        zzegxVar.zzcdz();
                        i3++;
                    }
                    zzegxVar.zzhb(position2);
                    int[] iArr3 = this.zznkb;
                    int length3 = iArr3 == null ? 0 : iArr3.length;
                    int i4 = i3 + length3;
                    int[] iArr4 = new int[i4];
                    if (length3 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length3);
                    }
                    while (length3 < i4) {
                        iArr4[length3] = zzegxVar.zzcdz();
                        length3++;
                    }
                    this.zznkb = iArr4;
                    zzegxVar.zzgo(zzgn);
                    continue;
                case 168:
                    this.zznjm = zzegxVar.zzcbz();
                    continue;
                case 176:
                    this.zznkc = zzegxVar.zzcbz();
                    continue;
                case 186:
                    if (this.zzmqy == null) {
                        this.zzmqy = new zzeic();
                    }
                    zzehgVar = this.zzmqy;
                    break;
                case NET_DVR_LOG_TYPE.MINOR_SET_DISP_CFG /* 194 */:
                    this.zznjz = zzegxVar.readString();
                    continue;
                default:
                    if (super.zza(zzegxVar, zzcby)) {
                        continue;
                    } else {
                        return this;
                    }
            }
            zzegxVar.zza(zzehgVar);
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        long j = this.zznjk;
        if (j != 0) {
            zzegyVar.zze(1, j);
        }
        String str = this.tag;
        if (str != null && !str.equals("")) {
            zzegyVar.zzl(2, this.tag);
        }
        zzeib[] zzeibVarArr = this.zznjo;
        int i = 0;
        if (zzeibVarArr != null && zzeibVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzeib[] zzeibVarArr2 = this.zznjo;
                if (i2 >= zzeibVarArr2.length) {
                    break;
                }
                zzeib zzeibVar = zzeibVarArr2[i2];
                if (zzeibVar != null) {
                    zzegyVar.zza(3, zzeibVar);
                }
                i2++;
            }
        }
        if (!Arrays.equals(this.zznjp, zzehj.zznha)) {
            zzegyVar.zzc(4, this.zznjp);
        }
        if (!Arrays.equals(this.zznjr, zzehj.zznha)) {
            zzegyVar.zzc(6, this.zznjr);
        }
        zzehx zzehxVar = this.zznju;
        if (zzehxVar != null) {
            zzegyVar.zza(7, zzehxVar);
        }
        String str2 = this.zznjs;
        if (str2 != null && !str2.equals("")) {
            zzegyVar.zzl(8, this.zznjs);
        }
        zzehy zzehyVar = this.zznjq;
        if (zzehyVar != null) {
            zzegyVar.zza(9, zzehyVar);
        }
        boolean z = this.zzlwn;
        if (z) {
            zzegyVar.zzl(10, z);
        }
        int i3 = this.zznjn;
        if (i3 != 0) {
            zzegyVar.zzv(11, i3);
        }
        int i4 = this.zzaju;
        if (i4 != 0) {
            zzegyVar.zzv(12, i4);
        }
        String str3 = this.zznjt;
        if (str3 != null && !str3.equals("")) {
            zzegyVar.zzl(13, this.zznjt);
        }
        String str4 = this.zznjv;
        if (str4 != null && !str4.equals("")) {
            zzegyVar.zzl(14, this.zznjv);
        }
        long j2 = this.zznjw;
        if (j2 != 180000) {
            zzegyVar.zzf(15, j2);
        }
        zzehz zzehzVar = this.zznjx;
        if (zzehzVar != null) {
            zzegyVar.zza(16, zzehzVar);
        }
        long j3 = this.zznjl;
        if (j3 != 0) {
            zzegyVar.zze(17, j3);
        }
        if (!Arrays.equals(this.zznjy, zzehj.zznha)) {
            zzegyVar.zzc(18, this.zznjy);
        }
        int i5 = this.zznka;
        if (i5 != 0) {
            zzegyVar.zzv(19, i5);
        }
        int[] iArr = this.zznkb;
        if (iArr != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.zznkb;
                if (i >= iArr2.length) {
                    break;
                }
                zzegyVar.zzv(20, iArr2[i]);
                i++;
            }
        }
        long j4 = this.zznjm;
        if (j4 != 0) {
            zzegyVar.zze(21, j4);
        }
        long j5 = this.zznkc;
        if (j5 != 0) {
            zzegyVar.zze(22, j5);
        }
        zzeic zzeicVar = this.zzmqy;
        if (zzeicVar != null) {
            zzegyVar.zza(23, zzeicVar);
        }
        String str5 = this.zznjz;
        if (str5 != null && !str5.equals("")) {
            zzegyVar.zzl(24, this.zznjz);
        }
        super.zza(zzegyVar);
    }

    @Override // com.google.android.gms.internal.zzeha
    public final /* synthetic */ zzeia zzceh() throws CloneNotSupportedException {
        return (zzeia) clone();
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zzcei() throws CloneNotSupportedException {
        return (zzeia) clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        int[] iArr;
        int zzn = super.zzn();
        long j = this.zznjk;
        if (j != 0) {
            zzn += zzegy.zzg(1, j);
        }
        String str = this.tag;
        if (str != null && !str.equals("")) {
            zzn += zzegy.zzm(2, this.tag);
        }
        zzeib[] zzeibVarArr = this.zznjo;
        int i = 0;
        if (zzeibVarArr != null && zzeibVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzeib[] zzeibVarArr2 = this.zznjo;
                if (i2 >= zzeibVarArr2.length) {
                    break;
                }
                zzeib zzeibVar = zzeibVarArr2[i2];
                if (zzeibVar != null) {
                    zzn += zzegy.zzb(3, zzeibVar);
                }
                i2++;
            }
        }
        if (!Arrays.equals(this.zznjp, zzehj.zznha)) {
            zzn += zzegy.zzd(4, this.zznjp);
        }
        if (!Arrays.equals(this.zznjr, zzehj.zznha)) {
            zzn += zzegy.zzd(6, this.zznjr);
        }
        zzehx zzehxVar = this.zznju;
        if (zzehxVar != null) {
            zzn += zzegy.zzb(7, zzehxVar);
        }
        String str2 = this.zznjs;
        if (str2 != null && !str2.equals("")) {
            zzn += zzegy.zzm(8, this.zznjs);
        }
        zzehy zzehyVar = this.zznjq;
        if (zzehyVar != null) {
            zzn += zzegy.zzb(9, zzehyVar);
        }
        if (this.zzlwn) {
            zzn += zzegy.zzgs(10) + 1;
        }
        int i3 = this.zznjn;
        if (i3 != 0) {
            zzn += zzegy.zzaf(11, i3);
        }
        int i4 = this.zzaju;
        if (i4 != 0) {
            zzn += zzegy.zzaf(12, i4);
        }
        String str3 = this.zznjt;
        if (str3 != null && !str3.equals("")) {
            zzn += zzegy.zzm(13, this.zznjt);
        }
        String str4 = this.zznjv;
        if (str4 != null && !str4.equals("")) {
            zzn += zzegy.zzm(14, this.zznjv);
        }
        long j2 = this.zznjw;
        if (j2 != 180000) {
            zzn += zzegy.zzh(15, j2);
        }
        zzehz zzehzVar = this.zznjx;
        if (zzehzVar != null) {
            zzn += zzegy.zzb(16, zzehzVar);
        }
        long j3 = this.zznjl;
        if (j3 != 0) {
            zzn += zzegy.zzg(17, j3);
        }
        if (!Arrays.equals(this.zznjy, zzehj.zznha)) {
            zzn += zzegy.zzd(18, this.zznjy);
        }
        int i5 = this.zznka;
        if (i5 != 0) {
            zzn += zzegy.zzaf(19, i5);
        }
        int[] iArr2 = this.zznkb;
        if (iArr2 != null && iArr2.length > 0) {
            int i6 = 0;
            while (true) {
                iArr = this.zznkb;
                if (i >= iArr.length) {
                    break;
                }
                i6 += zzegy.zzhd(iArr[i]);
                i++;
            }
            zzn = zzn + i6 + (iArr.length * 2);
        }
        long j4 = this.zznjm;
        if (j4 != 0) {
            zzn += zzegy.zzg(21, j4);
        }
        long j5 = this.zznkc;
        if (j5 != 0) {
            zzn += zzegy.zzg(22, j5);
        }
        zzeic zzeicVar = this.zzmqy;
        if (zzeicVar != null) {
            zzn += zzegy.zzb(23, zzeicVar);
        }
        String str5 = this.zznjz;
        return (str5 == null || str5.equals("")) ? zzn : zzn + zzegy.zzm(24, this.zznjz);
    }
}
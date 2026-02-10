package com.google.android.gms.internal;

import java.io.IOException;

public final class zzehx extends zzeha<zzehx> implements Cloneable {
    private String[] zznja = zzehj.EMPTY_STRING_ARRAY;
    private String[] zznjb = zzehj.EMPTY_STRING_ARRAY;
    private int[] zznjc = zzehj.zzngu;
    private long[] zznjd = zzehj.zzngv;
    private long[] zznje = zzehj.zzngv;

    public zzehx() {
        this.zzngg = null;
        this.zzngp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    /* renamed from: zzcet */
    public zzehx clone() {
        try {
            zzehx zzehxVar = (zzehx) super.clone();
            String[] strArr = this.zznja;
            if (strArr != null && strArr.length > 0) {
                zzehxVar.zznja = (String[]) strArr.clone();
            }
            String[] strArr2 = this.zznjb;
            if (strArr2 != null && strArr2.length > 0) {
                zzehxVar.zznjb = (String[]) strArr2.clone();
            }
            int[] iArr = this.zznjc;
            if (iArr != null && iArr.length > 0) {
                zzehxVar.zznjc = (int[]) iArr.clone();
            }
            long[] jArr = this.zznjd;
            if (jArr != null && jArr.length > 0) {
                zzehxVar.zznjd = (long[]) jArr.clone();
            }
            long[] jArr2 = this.zznje;
            if (jArr2 != null && jArr2.length > 0) {
                zzehxVar.zznje = (long[]) jArr2.clone();
            }
            return zzehxVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzehx) {
            zzehx zzehxVar = (zzehx) obj;
            if (zzehe.equals(this.zznja, zzehxVar.zznja) && zzehe.equals(this.zznjb, zzehxVar.zznjb) && zzehe.equals(this.zznjc, zzehxVar.zznjc) && zzehe.equals(this.zznjd, zzehxVar.zznjd) && zzehe.equals(this.zznje, zzehxVar.zznje)) {
                return (this.zzngg == null || this.zzngg.isEmpty()) ? zzehxVar.zzngg == null || zzehxVar.zzngg.isEmpty() : this.zzngg.equals(zzehxVar.zzngg);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((getClass().getName().hashCode() + 527) * 31) + zzehe.hashCode(this.zznja)) * 31) + zzehe.hashCode(this.zznjb)) * 31) + zzehe.hashCode(this.zznjc)) * 31) + zzehe.hashCode(this.zznjd)) * 31) + zzehe.hashCode(this.zznje)) * 31) + ((this.zzngg == null || this.zzngg.isEmpty()) ? 0 : this.zzngg.hashCode());
    }

    @Override // com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zza(zzegx zzegxVar) throws IOException {
        int zzgn;
        while (true) {
            int zzcby = zzegxVar.zzcby();
            if (zzcby == 0) {
                return this;
            }
            if (zzcby == 10) {
                int zzb = zzehj.zzb(zzegxVar, 10);
                String[] strArr = this.zznja;
                int length = strArr == null ? 0 : strArr.length;
                int i = zzb + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = zzegxVar.readString();
                    zzegxVar.zzcby();
                    length++;
                }
                strArr2[length] = zzegxVar.readString();
                this.zznja = strArr2;
            } else if (zzcby == 18) {
                int zzb2 = zzehj.zzb(zzegxVar, 18);
                String[] strArr3 = this.zznjb;
                int length2 = strArr3 == null ? 0 : strArr3.length;
                int i2 = zzb2 + length2;
                String[] strArr4 = new String[i2];
                if (length2 != 0) {
                    System.arraycopy(strArr3, 0, strArr4, 0, length2);
                }
                while (length2 < i2 - 1) {
                    strArr4[length2] = zzegxVar.readString();
                    zzegxVar.zzcby();
                    length2++;
                }
                strArr4[length2] = zzegxVar.readString();
                this.zznjb = strArr4;
            } else if (zzcby != 24) {
                if (zzcby == 26) {
                    zzgn = zzegxVar.zzgn(zzegxVar.zzccj());
                    int position = zzegxVar.getPosition();
                    int i3 = 0;
                    while (zzegxVar.zzcef() > 0) {
                        zzegxVar.zzcdz();
                        i3++;
                    }
                    zzegxVar.zzhb(position);
                    int[] iArr = this.zznjc;
                    int length3 = iArr == null ? 0 : iArr.length;
                    int i4 = i3 + length3;
                    int[] iArr2 = new int[i4];
                    if (length3 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length3);
                    }
                    while (length3 < i4) {
                        iArr2[length3] = zzegxVar.zzcdz();
                        length3++;
                    }
                    this.zznjc = iArr2;
                } else if (zzcby == 32) {
                    int zzb3 = zzehj.zzb(zzegxVar, 32);
                    long[] jArr = this.zznjd;
                    int length4 = jArr == null ? 0 : jArr.length;
                    int i5 = zzb3 + length4;
                    long[] jArr2 = new long[i5];
                    if (length4 != 0) {
                        System.arraycopy(jArr, 0, jArr2, 0, length4);
                    }
                    while (length4 < i5 - 1) {
                        jArr2[length4] = zzegxVar.zzcbz();
                        zzegxVar.zzcby();
                        length4++;
                    }
                    jArr2[length4] = zzegxVar.zzcbz();
                    this.zznjd = jArr2;
                } else if (zzcby == 34) {
                    zzgn = zzegxVar.zzgn(zzegxVar.zzccj());
                    int position2 = zzegxVar.getPosition();
                    int i6 = 0;
                    while (zzegxVar.zzcef() > 0) {
                        zzegxVar.zzcbz();
                        i6++;
                    }
                    zzegxVar.zzhb(position2);
                    long[] jArr3 = this.zznjd;
                    int length5 = jArr3 == null ? 0 : jArr3.length;
                    int i7 = i6 + length5;
                    long[] jArr4 = new long[i7];
                    if (length5 != 0) {
                        System.arraycopy(jArr3, 0, jArr4, 0, length5);
                    }
                    while (length5 < i7) {
                        jArr4[length5] = zzegxVar.zzcbz();
                        length5++;
                    }
                    this.zznjd = jArr4;
                } else if (zzcby == 40) {
                    int zzb4 = zzehj.zzb(zzegxVar, 40);
                    long[] jArr5 = this.zznje;
                    int length6 = jArr5 == null ? 0 : jArr5.length;
                    int i8 = zzb4 + length6;
                    long[] jArr6 = new long[i8];
                    if (length6 != 0) {
                        System.arraycopy(jArr5, 0, jArr6, 0, length6);
                    }
                    while (length6 < i8 - 1) {
                        jArr6[length6] = zzegxVar.zzcbz();
                        zzegxVar.zzcby();
                        length6++;
                    }
                    jArr6[length6] = zzegxVar.zzcbz();
                    this.zznje = jArr6;
                } else if (zzcby == 42) {
                    zzgn = zzegxVar.zzgn(zzegxVar.zzccj());
                    int position3 = zzegxVar.getPosition();
                    int i9 = 0;
                    while (zzegxVar.zzcef() > 0) {
                        zzegxVar.zzcbz();
                        i9++;
                    }
                    zzegxVar.zzhb(position3);
                    long[] jArr7 = this.zznje;
                    int length7 = jArr7 == null ? 0 : jArr7.length;
                    int i10 = i9 + length7;
                    long[] jArr8 = new long[i10];
                    if (length7 != 0) {
                        System.arraycopy(jArr7, 0, jArr8, 0, length7);
                    }
                    while (length7 < i10) {
                        jArr8[length7] = zzegxVar.zzcbz();
                        length7++;
                    }
                    this.zznje = jArr8;
                } else if (!super.zza(zzegxVar, zzcby)) {
                    return this;
                }
                zzegxVar.zzgo(zzgn);
            } else {
                int zzb5 = zzehj.zzb(zzegxVar, 24);
                int[] iArr3 = this.zznjc;
                int length8 = iArr3 == null ? 0 : iArr3.length;
                int i11 = zzb5 + length8;
                int[] iArr4 = new int[i11];
                if (length8 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length8);
                }
                while (length8 < i11 - 1) {
                    iArr4[length8] = zzegxVar.zzcdz();
                    zzegxVar.zzcby();
                    length8++;
                }
                iArr4[length8] = zzegxVar.zzcdz();
                this.zznjc = iArr4;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final void zza(zzegy zzegyVar) throws IOException {
        String[] strArr = this.zznja;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zznja;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    zzegyVar.zzl(1, str);
                }
                i2++;
            }
        }
        String[] strArr3 = this.zznjb;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.zznjb;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    zzegyVar.zzl(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.zznjc;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.zznjc;
                if (i4 >= iArr2.length) {
                    break;
                }
                zzegyVar.zzv(3, iArr2[i4]);
                i4++;
            }
        }
        long[] jArr = this.zznjd;
        if (jArr != null && jArr.length > 0) {
            int i5 = 0;
            while (true) {
                long[] jArr2 = this.zznjd;
                if (i5 >= jArr2.length) {
                    break;
                }
                zzegyVar.zze(4, jArr2[i5]);
                i5++;
            }
        }
        long[] jArr3 = this.zznje;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.zznje;
                if (i >= jArr4.length) {
                    break;
                }
                zzegyVar.zze(5, jArr4[i]);
                i++;
            }
        }
        super.zza(zzegyVar);
    }

    @Override // com.google.android.gms.internal.zzeha
    public final /* synthetic */ zzehx zzceh() throws CloneNotSupportedException {
        return (zzehx) clone();
    }

    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final /* synthetic */ zzehg zzcei() throws CloneNotSupportedException {
        return (zzehx) clone();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzeha, com.google.android.gms.internal.zzehg
    public final int zzn() {
        long[] jArr;
        int[] iArr;
        int zzn = super.zzn();
        String[] strArr = this.zznja;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.zznja;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i4++;
                    i3 += zzegy.zzrk(str);
                }
                i2++;
            }
            zzn = zzn + i3 + (i4 * 1);
        }
        String[] strArr3 = this.zznjb;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr4 = this.zznjb;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    i7++;
                    i6 += zzegy.zzrk(str2);
                }
                i5++;
            }
            zzn = zzn + i6 + (i7 * 1);
        }
        int[] iArr2 = this.zznjc;
        if (iArr2 != null && iArr2.length > 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                iArr = this.zznjc;
                if (i8 >= iArr.length) {
                    break;
                }
                i9 += zzegy.zzhd(iArr[i8]);
                i8++;
            }
            zzn = zzn + i9 + (iArr.length * 1);
        }
        long[] jArr2 = this.zznjd;
        if (jArr2 != null && jArr2.length > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                jArr = this.zznjd;
                if (i10 >= jArr.length) {
                    break;
                }
                i11 += zzegy.zzcq(jArr[i10]);
                i10++;
            }
            zzn = zzn + i11 + (jArr.length * 1);
        }
        long[] jArr3 = this.zznje;
        if (jArr3 == null || jArr3.length <= 0) {
            return zzn;
        }
        int i12 = 0;
        while (true) {
            long[] jArr4 = this.zznje;
            if (i >= jArr4.length) {
                return zzn + i12 + (jArr4.length * 1);
            }
            i12 += zzegy.zzcq(jArr4[i]);
            i++;
        }
    }
}
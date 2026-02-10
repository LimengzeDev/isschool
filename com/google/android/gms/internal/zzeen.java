package com.google.android.gms.internal;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzeen extends zzeel {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zznbo;
    private int zznbp;
    private int zznbq;
    private int zznbr;
    private int zznbs;

    private zzeen(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.zznbs = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i2 + i;
        this.pos = i;
        this.zznbq = i;
        this.zznbo = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
        if (r2[r3] >= 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzccj() throws IOException {
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 != i2) {
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.pos = i4;
                return b;
            } else if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << Ascii.SO);
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << Ascii.NAK);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            byte b2 = bArr[i5];
                            i = (i9 ^ (b2 << Ascii.FS)) ^ 266354560;
                            if (b2 < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i5 + 1;
                                            if (bArr[i5] < 0) {
                                                i5 = i7 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i5 = i7;
                }
                this.pos = i5;
                return i;
            }
        }
        return (int) zzccg();
    }

    private final void zzcck() {
        int i = this.limit + this.zznbp;
        this.limit = i;
        int i2 = i - this.zznbq;
        int i3 = this.zznbs;
        if (i2 <= i3) {
            this.zznbp = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zznbp = i4;
        this.limit = i - i4;
    }

    @Override // com.google.android.gms.internal.zzeel
    public final <T extends zzeev<T, ?>> T zza(T t, zzeer zzeerVar) throws IOException {
        int zzccj = zzccj();
        if (this.zznbj < this.zznbk) {
            int zzgn = zzgn(zzccj);
            this.zznbj++;
            T t2 = (T) zzeev.zza(t, this, zzeerVar);
            zzgm(0);
            this.zznbj--;
            zzgo(zzgn);
            return t2;
        }
        throw zzefj.zzcdf();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzcby() throws IOException {
        if (zzcch()) {
            this.zznbr = 0;
            return 0;
        }
        int zzccj = zzccj();
        this.zznbr = zzccj;
        if ((zzccj >>> 3) != 0) {
            return zzccj;
        }
        throw new zzefj("Protocol message contained an invalid tag (zero).");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
        if (r2[r0] >= 0) goto L40;
     */
    @Override // com.google.android.gms.internal.zzeel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long zzcbz() throws IOException {
        long j;
        long j2;
        long j3;
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 != i2) {
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.pos = i4;
                return b;
            } else if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << Ascii.SO);
                    if (i8 >= 0) {
                        i5 = i7;
                        j = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << Ascii.NAK);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            long j4 = i9;
                            int i10 = i5 + 1;
                            long j5 = j4 ^ (bArr[i5] << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                i5 = i10 + 1;
                                long j6 = j5 ^ (bArr[i10] << 35);
                                if (j6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i10 = i5 + 1;
                                    j5 = j6 ^ (bArr[i5] << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i5 = i10 + 1;
                                        j6 = j5 ^ (bArr[i10] << 49);
                                        if (j6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            int i11 = i5 + 1;
                                            long j7 = (j6 ^ (bArr[i5] << 56)) ^ 71499008037633920L;
                                            i5 = j7 < 0 ? i11 + 1 : i11;
                                            j = j7;
                                        }
                                    }
                                }
                                j = j6 ^ j2;
                            }
                            j = j5 ^ j3;
                            i5 = i10;
                        }
                    }
                    this.pos = i5;
                    return j;
                }
                i = i6 ^ (-128);
                j = i;
                this.pos = i5;
                return j;
            }
        }
        return zzccg();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final long zzcca() throws IOException {
        int i = this.pos;
        if (this.limit - i >= 8) {
            byte[] bArr = this.buffer;
            this.pos = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzefj.zzcdc();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzccb() throws IOException {
        int i = this.pos;
        if (this.limit - i >= 4) {
            byte[] bArr = this.buffer;
            this.pos = i + 4;
            return ((bArr[i + 3] & UnsignedBytes.MAX_VALUE) << 24) | (bArr[i] & UnsignedBytes.MAX_VALUE) | ((bArr[i + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i + 2] & UnsignedBytes.MAX_VALUE) << 16);
        }
        throw zzefj.zzcdc();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final String zzccc() throws IOException {
        int zzccj = zzccj();
        if (zzccj > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (zzccj <= i - i2) {
                if (zzegl.zze(this.buffer, i2, i2 + zzccj)) {
                    int i3 = this.pos;
                    this.pos = i3 + zzccj;
                    return new String(this.buffer, i3, zzccj, zzeff.UTF_8);
                }
                throw new zzefj("Protocol message had invalid UTF-8.");
            }
        }
        if (zzccj == 0) {
            return "";
        }
        if (zzccj <= 0) {
            throw zzefj.zzcdd();
        }
        throw zzefj.zzcdc();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final zzeec zzccd() throws IOException {
        byte[] bArr;
        int zzccj = zzccj();
        if (zzccj > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (zzccj <= i - i2) {
                zzeec zzc = zzeec.zzc(this.buffer, i2, zzccj);
                this.pos += zzccj;
                return zzc;
            }
        }
        if (zzccj == 0) {
            return zzeec.zznbd;
        }
        if (zzccj > 0) {
            int i3 = this.limit;
            int i4 = this.pos;
            if (zzccj <= i3 - i4) {
                int i5 = zzccj + i4;
                this.pos = i5;
                bArr = Arrays.copyOfRange(this.buffer, i4, i5);
                return zzeec.zzas(bArr);
            }
        }
        if (zzccj <= 0) {
            if (zzccj == 0) {
                bArr = zzeff.EMPTY_BYTE_ARRAY;
                return zzeec.zzas(bArr);
            }
            throw zzefj.zzcdd();
        }
        throw zzefj.zzcdc();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzcce() throws IOException {
        return zzccj();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzccf() throws IOException {
        return zzccj();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzeel
    public final long zzccg() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.pos;
            if (i2 == this.limit) {
                throw zzefj.zzcdc();
            }
            byte[] bArr = this.buffer;
            this.pos = i2 + 1;
            byte b = bArr[i2];
            j |= (b & Ascii.DEL) << i;
            if ((b & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j;
            }
        }
        throw new zzefj("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.zzeel
    public final boolean zzcch() throws IOException {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzcci() {
        return this.pos - this.zznbq;
    }

    @Override // com.google.android.gms.internal.zzeel
    public final void zzgm(int i) throws zzefj {
        if (this.zznbr != i) {
            throw new zzefj("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.zzeel
    public final int zzgn(int i) throws zzefj {
        if (i >= 0) {
            int zzcci = i + zzcci();
            int i2 = this.zznbs;
            if (zzcci <= i2) {
                this.zznbs = zzcci;
                zzcck();
                return i2;
            }
            throw zzefj.zzcdc();
        }
        throw zzefj.zzcdd();
    }

    @Override // com.google.android.gms.internal.zzeel
    public final void zzgo(int i) {
        this.zznbs = i;
        zzcck();
    }
}
package com.google.android.gms.internal;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

public final class zzegx {
    private final byte[] buffer;
    private int zznbj;
    private int zznbp;
    private int zznbr;
    private int zzngc;
    private int zzngd;
    private int zznge;
    private int zznbs = Integer.MAX_VALUE;
    private int zznbk = 64;
    private int zznbl = 67108864;

    private zzegx(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzngc = i;
        this.zzngd = i2 + i;
        this.zznge = i;
    }

    public static zzegx zzav(byte[] bArr) {
        return zzh(bArr, 0, bArr.length);
    }

    private final void zzcck() {
        int i = this.zzngd + this.zznbp;
        this.zzngd = i;
        int i2 = this.zznbs;
        if (i <= i2) {
            this.zznbp = 0;
            return;
        }
        int i3 = i - i2;
        this.zznbp = i3;
        this.zzngd = i - i3;
    }

    private final byte zzceg() throws IOException {
        int i = this.zznge;
        if (i != this.zzngd) {
            byte[] bArr = this.buffer;
            this.zznge = i + 1;
            return bArr[i];
        }
        throw zzehf.zzcek();
    }

    public static zzegx zzh(byte[] bArr, int i, int i2) {
        return new zzegx(bArr, 0, i2);
    }

    private final void zzhc(int i) throws IOException {
        if (i < 0) {
            throw zzehf.zzcel();
        }
        int i2 = this.zznge;
        int i3 = i2 + i;
        int i4 = this.zznbs;
        if (i3 > i4) {
            zzhc(i4 - i2);
            throw zzehf.zzcek();
        } else if (i > this.zzngd - i2) {
            throw zzehf.zzcek();
        } else {
            this.zznge = i2 + i;
        }
    }

    public final int getPosition() {
        return this.zznge - this.zzngc;
    }

    public final byte[] readBytes() throws IOException {
        int zzccj = zzccj();
        if (zzccj >= 0) {
            if (zzccj == 0) {
                return zzehj.zznha;
            }
            int i = this.zzngd;
            int i2 = this.zznge;
            if (zzccj <= i - i2) {
                byte[] bArr = new byte[zzccj];
                System.arraycopy(this.buffer, i2, bArr, 0, zzccj);
                this.zznge += zzccj;
                return bArr;
            }
            throw zzehf.zzcek();
        }
        throw zzehf.zzcel();
    }

    public final String readString() throws IOException {
        int zzccj = zzccj();
        if (zzccj >= 0) {
            int i = this.zzngd;
            int i2 = this.zznge;
            if (zzccj <= i - i2) {
                String str = new String(this.buffer, i2, zzccj, zzehe.UTF_8);
                this.zznge += zzccj;
                return str;
            }
            throw zzehf.zzcek();
        }
        throw zzehf.zzcel();
    }

    public final void zza(zzehg zzehgVar) throws IOException {
        int zzccj = zzccj();
        if (this.zznbj >= this.zznbk) {
            throw zzehf.zzcen();
        }
        int zzgn = zzgn(zzccj);
        this.zznbj++;
        zzehgVar.zza(this);
        zzgm(0);
        this.zznbj--;
        zzgo(zzgn);
    }

    public final void zza(zzehg zzehgVar, int i) throws IOException {
        int i2 = this.zznbj;
        if (i2 >= this.zznbk) {
            throw zzehf.zzcen();
        }
        this.zznbj = i2 + 1;
        zzehgVar.zza(this);
        zzgm((i << 3) | 4);
        this.zznbj--;
    }

    public final byte[] zzad(int i, int i2) {
        if (i2 == 0) {
            return zzehj.zznha;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzngc + i, bArr, 0, i2);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzae(int i, int i2) {
        int i3 = this.zznge;
        int i4 = this.zzngc;
        if (i > i3 - i4) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Position ");
            sb.append(i);
            sb.append(" is beyond current ");
            sb.append(this.zznge - this.zzngc);
            throw new IllegalArgumentException(sb.toString());
        } else if (i >= 0) {
            this.zznge = i4 + i;
            this.zznbr = i2;
        } else {
            StringBuilder sb2 = new StringBuilder(24);
            sb2.append("Bad position ");
            sb2.append(i);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public final int zzcby() throws IOException {
        if (this.zznge == this.zzngd) {
            this.zznbr = 0;
            return 0;
        }
        int zzccj = zzccj();
        this.zznbr = zzccj;
        if (zzccj != 0) {
            return zzccj;
        }
        throw new zzehf("Protocol message contained an invalid tag (zero).");
    }

    public final long zzcbz() throws IOException {
        return zzcec();
    }

    public final int zzccj() throws IOException {
        int i;
        byte zzceg = zzceg();
        if (zzceg >= 0) {
            return zzceg;
        }
        int i2 = zzceg & Ascii.DEL;
        byte zzceg2 = zzceg();
        if (zzceg2 >= 0) {
            i = zzceg2 << 7;
        } else {
            i2 |= (zzceg2 & Ascii.DEL) << 7;
            byte zzceg3 = zzceg();
            if (zzceg3 >= 0) {
                i = zzceg3 << Ascii.SO;
            } else {
                i2 |= (zzceg3 & Ascii.DEL) << 14;
                byte zzceg4 = zzceg();
                if (zzceg4 < 0) {
                    int i3 = i2 | ((zzceg4 & Ascii.DEL) << 21);
                    byte zzceg5 = zzceg();
                    int i4 = i3 | (zzceg5 << Ascii.FS);
                    if (zzceg5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (zzceg() >= 0) {
                                return i4;
                            }
                        }
                        throw zzehf.zzcem();
                    }
                    return i4;
                }
                i = zzceg4 << Ascii.NAK;
            }
        }
        return i2 | i;
    }

    public final int zzcdz() throws IOException {
        return zzccj();
    }

    public final boolean zzcea() throws IOException {
        return zzccj() != 0;
    }

    public final long zzceb() throws IOException {
        long zzcec = zzcec();
        return (-(zzcec & 1)) ^ (zzcec >>> 1);
    }

    public final long zzcec() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte zzceg = zzceg();
            j |= (zzceg & Ascii.DEL) << i;
            if ((zzceg & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j;
            }
        }
        throw zzehf.zzcem();
    }

    public final int zzced() throws IOException {
        return (zzceg() & UnsignedBytes.MAX_VALUE) | ((zzceg() & UnsignedBytes.MAX_VALUE) << 8) | ((zzceg() & UnsignedBytes.MAX_VALUE) << 16) | ((zzceg() & UnsignedBytes.MAX_VALUE) << 24);
    }

    public final long zzcee() throws IOException {
        byte zzceg = zzceg();
        byte zzceg2 = zzceg();
        return ((zzceg2 & 255) << 8) | (zzceg & 255) | ((zzceg() & 255) << 16) | ((zzceg() & 255) << 24) | ((zzceg() & 255) << 32) | ((zzceg() & 255) << 40) | ((zzceg() & 255) << 48) | ((zzceg() & 255) << 56);
    }

    public final int zzcef() {
        int i = this.zznbs;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.zznge;
    }

    public final void zzgm(int i) throws zzehf {
        if (this.zznbr != i) {
            throw new zzehf("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int zzgn(int i) throws zzehf {
        if (i >= 0) {
            int i2 = i + this.zznge;
            int i3 = this.zznbs;
            if (i2 <= i3) {
                this.zznbs = i2;
                zzcck();
                return i3;
            }
            throw zzehf.zzcek();
        }
        throw zzehf.zzcel();
    }

    public final void zzgo(int i) {
        this.zznbs = i;
        zzcck();
    }

    public final boolean zzha(int i) throws IOException {
        int zzcby;
        int i2 = i & 7;
        if (i2 == 0) {
            zzccj();
            return true;
        } else if (i2 == 1) {
            zzcee();
            return true;
        } else if (i2 == 2) {
            zzhc(zzccj());
            return true;
        } else if (i2 != 3) {
            if (i2 != 4) {
                if (i2 == 5) {
                    zzced();
                    return true;
                }
                throw new zzehf("Protocol message tag had invalid wire type.");
            }
            return false;
        } else {
            do {
                zzcby = zzcby();
                if (zzcby == 0) {
                    break;
                }
            } while (zzha(zzcby));
            zzgm(((i >>> 3) << 3) | 4);
            return true;
        }
    }

    public final void zzhb(int i) {
        zzae(i, this.zznbr);
    }
}
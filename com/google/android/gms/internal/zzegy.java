package com.google.android.gms.internal;

import com.hikvision.audio.AudioCodec;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import com.hyphenate.util.ImageUtils;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

public final class zzegy {
    private final ByteBuffer zzngf;

    private zzegy(ByteBuffer byteBuffer) {
        this.zzngf = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private zzegy(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        return r8 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int zza(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char charAt;
        int length = charSequence.length();
        int i5 = i2 + i;
        int i6 = 0;
        while (i6 < length && (i4 = i6 + i) < i5 && (charAt = charSequence.charAt(i6)) < 128) {
            bArr[i4] = (byte) charAt;
            i6++;
        }
        int i7 = i + i6;
        while (i6 < length) {
            char charAt2 = charSequence.charAt(i6);
            if (charAt2 >= 128 || i7 >= i5) {
                if (charAt2 < 2048 && i7 <= i5 - 2) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) ((charAt2 >>> 6) | ImageUtils.SCALE_IMAGE_HEIGHT);
                    i7 = i8 + 1;
                    bArr[i8] = (byte) ((charAt2 & '?') | 128);
                } else if ((charAt2 >= 55296 && 57343 >= charAt2) || i7 > i5 - 3) {
                    if (i7 > i5 - 4) {
                        StringBuilder sb = new StringBuilder(37);
                        sb.append("Failed writing ");
                        sb.append(charAt2);
                        sb.append(" at index ");
                        sb.append(i7);
                        throw new ArrayIndexOutOfBoundsException(sb.toString());
                    }
                    int i9 = i6 + 1;
                    if (i9 != charSequence.length()) {
                        char charAt3 = charSequence.charAt(i9);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            int i10 = i7 + 1;
                            bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                            int i11 = i10 + 1;
                            bArr[i10] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i12 = i11 + 1;
                            bArr[i11] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i7 = i12 + 1;
                            bArr[i12] = (byte) ((codePoint & 63) | 128);
                            i6 = i9;
                        } else {
                            i6 = i9;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder(39);
                    sb2.append("Unpaired surrogate at index ");
                    sb2.append(i6 - 1);
                    throw new IllegalArgumentException(sb2.toString());
                } else {
                    int i13 = i7 + 1;
                    bArr[i7] = (byte) ((charAt2 >>> '\f') | AudioCodec.G723_DEC_SIZE);
                    int i14 = i13 + 1;
                    bArr[i13] = (byte) (((charAt2 >>> 6) & 63) | 128);
                    i3 = i14 + 1;
                    bArr[i14] = (byte) ((charAt2 & '?') | 128);
                }
                i6++;
            } else {
                i3 = i7 + 1;
                bArr[i7] = (byte) charAt2;
            }
            i7 = i3;
            i6++;
        }
        return i7;
    }

    private static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            zzb(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(zza(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int zzaf(int i, int i2) {
        return zzgs(i) + zzhd(i2);
    }

    public static zzegy zzaw(byte[] bArr) {
        return zzi(bArr, 0, bArr.length);
    }

    public static int zzax(byte[] bArr) {
        return zzhg(bArr.length) + bArr.length;
    }

    public static int zzb(int i, zzehg zzehgVar) {
        int zzgs = zzgs(i);
        int zzhi = zzehgVar.zzhi();
        return zzgs + zzhg(zzhi) + zzhi;
    }

    private static int zzb(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            char c = charAt;
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i = (charAt >>> 6) | ImageUtils.SCALE_IMAGE_HEIGHT;
                } else if (charAt >= 55296 && 57343 >= charAt) {
                    int i3 = i2 + 1;
                    if (i3 != charSequence.length()) {
                        char charAt2 = charSequence.charAt(i3);
                        if (Character.isSurrogatePair(charAt, charAt2)) {
                            int codePoint = Character.toCodePoint(charAt, charAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                            i2 = i3;
                            i2++;
                        } else {
                            i2 = i3;
                        }
                    }
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Unpaired surrogate at index ");
                    sb.append(i2 - 1);
                    throw new IllegalArgumentException(sb.toString());
                } else {
                    byteBuffer.put((byte) ((charAt >>> '\f') | AudioCodec.G723_DEC_SIZE));
                    i = ((charAt >>> 6) & 63) | 128;
                }
                byteBuffer.put((byte) i);
                c = (charAt & '?') | 128;
            }
            byteBuffer.put((byte) c);
            i2++;
        }
    }

    private final void zzcp(long j) throws IOException {
        while (((-128) & j) != 0) {
            zzhe((((int) j) & NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE) | 128);
            j >>>= 7;
        }
        zzhe((int) j);
    }

    public static int zzcq(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    private final void zzcr(long j) throws IOException {
        if (this.zzngf.remaining() < 8) {
            throw new zzegz(this.zzngf.position(), this.zzngf.limit());
        }
        this.zzngf.putLong(j);
    }

    private static long zzcs(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzd(int i, byte[] bArr) {
        return zzgs(i) + zzax(bArr);
    }

    public static int zzg(int i, long j) {
        return zzgs(i) + zzcq(j);
    }

    public static int zzgs(int i) {
        return zzhg(i << 3);
    }

    public static int zzh(int i, long j) {
        return zzgs(i) + zzcq(zzcs(j));
    }

    public static int zzhd(int i) {
        if (i >= 0) {
            return zzhg(i);
        }
        return 10;
    }

    private final void zzhe(int i) throws IOException {
        byte b = (byte) i;
        if (!this.zzngf.hasRemaining()) {
            throw new zzegz(this.zzngf.position(), this.zzngf.limit());
        }
        this.zzngf.put(b);
    }

    public static int zzhg(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzhh(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static zzegy zzi(byte[] bArr, int i, int i2) {
        return new zzegy(bArr, 0, i2);
    }

    public static int zzm(int i, String str) {
        return zzgs(i) + zzrk(str);
    }

    public static int zzrk(String str) {
        int zzb = zzb(str);
        return zzhg(zzb) + zzb;
    }

    public final void zza(int i, double d) throws IOException {
        zzu(i, 1);
        zzcr(Double.doubleToLongBits(d));
    }

    public final void zza(int i, long j) throws IOException {
        zzu(i, 0);
        zzcp(j);
    }

    public final void zza(int i, zzehg zzehgVar) throws IOException {
        zzu(i, 2);
        zzb(zzehgVar);
    }

    public final void zzay(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.zzngf.remaining() < length) {
            throw new zzegz(this.zzngf.position(), this.zzngf.limit());
        }
        this.zzngf.put(bArr, 0, length);
    }

    public final void zzb(int i, long j) throws IOException {
        zzu(i, 1);
        zzcr(j);
    }

    public final void zzb(zzehg zzehgVar) throws IOException {
        zzhf(zzehgVar.zzceo());
        zzehgVar.zza(this);
    }

    public final void zzc(int i, float f) throws IOException {
        zzu(i, 5);
        int floatToIntBits = Float.floatToIntBits(f);
        if (this.zzngf.remaining() < 4) {
            throw new zzegz(this.zzngf.position(), this.zzngf.limit());
        }
        this.zzngf.putInt(floatToIntBits);
    }

    public final void zzc(int i, byte[] bArr) throws IOException {
        zzu(i, 2);
        zzhf(bArr.length);
        zzay(bArr);
    }

    public final void zzccm() {
        if (this.zzngf.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.zzngf.remaining())));
        }
    }

    public final void zze(int i, long j) throws IOException {
        zzu(i, 0);
        zzcp(j);
    }

    public final void zzf(int i, long j) throws IOException {
        zzu(i, 0);
        zzcp(zzcs(j));
    }

    public final void zzhf(int i) throws IOException {
        while ((i & (-128)) != 0) {
            zzhe((i & NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE) | 128);
            i >>>= 7;
        }
        zzhe(i);
    }

    public final void zzl(int i, String str) throws IOException {
        zzu(i, 2);
        try {
            int zzhg = zzhg(str.length());
            if (zzhg != zzhg(str.length() * 3)) {
                zzhf(zzb(str));
                zza(str, this.zzngf);
                return;
            }
            int position = this.zzngf.position();
            if (this.zzngf.remaining() < zzhg) {
                throw new zzegz(position + zzhg, this.zzngf.limit());
            }
            this.zzngf.position(position + zzhg);
            zza(str, this.zzngf);
            int position2 = this.zzngf.position();
            this.zzngf.position(position);
            zzhf((position2 - position) - zzhg);
            this.zzngf.position(position2);
        } catch (BufferOverflowException e) {
            zzegz zzegzVar = new zzegz(this.zzngf.position(), this.zzngf.limit());
            zzegzVar.initCause(e);
            throw zzegzVar;
        }
    }

    public final void zzl(int i, boolean z) throws IOException {
        zzu(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        if (!this.zzngf.hasRemaining()) {
            throw new zzegz(this.zzngf.position(), this.zzngf.limit());
        }
        this.zzngf.put(b);
    }

    public final void zzu(int i, int i2) throws IOException {
        zzhf((i << 3) | i2);
    }

    public final void zzv(int i, int i2) throws IOException {
        zzu(i, 0);
        if (i2 >= 0) {
            zzhf(i2);
        } else {
            zzcp(i2);
        }
    }
}
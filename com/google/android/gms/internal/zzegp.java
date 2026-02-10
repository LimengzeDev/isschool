package com.google.android.gms.internal;

import com.google.common.base.Ascii;
import com.hikvision.audio.AudioCodec;
import com.hyphenate.util.ImageUtils;

final class zzegp extends zzegm {
    private static int zza(byte[] bArr, int i, long j, int i2) {
        int zzgy;
        int zzab;
        int zzh;
        if (i2 == 0) {
            zzgy = zzegl.zzgy(i);
            return zzgy;
        } else if (i2 == 1) {
            zzab = zzegl.zzab(i, zzegj.zzb(bArr, j));
            return zzab;
        } else if (i2 == 2) {
            zzh = zzegl.zzh(i, zzegj.zzb(bArr, j), zzegj.zzb(bArr, j + 1));
            return zzh;
        } else {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a9, code lost:
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int zza(byte[] bArr, long j, int i) {
        int i2;
        long j2;
        if (i >= 16) {
            long j3 = j;
            i2 = 0;
            while (true) {
                if (i2 >= i) {
                    i2 = i;
                    break;
                }
                long j4 = j3 + 1;
                if (zzegj.zzb(bArr, j3) < 0) {
                    break;
                }
                i2++;
                j3 = j4;
            }
        } else {
            i2 = 0;
        }
        int i3 = i - i2;
        long j5 = j + i2;
        while (true) {
            byte b = 0;
            while (true) {
                if (i3 <= 0) {
                    break;
                }
                long j6 = j5 + 1;
                byte zzb = zzegj.zzb(bArr, j5);
                if (zzb < 0) {
                    b = zzb;
                    j5 = j6;
                    break;
                }
                i3--;
                b = zzb;
                j5 = j6;
            }
            if (i3 == 0) {
                return 0;
            }
            int i4 = i3 - 1;
            if (b >= -32) {
                if (b >= -16) {
                    if (i4 >= 3) {
                        i3 = i4 - 3;
                        long j7 = j5 + 1;
                        byte zzb2 = zzegj.zzb(bArr, j5);
                        if (zzb2 > -65 || (((b << Ascii.FS) + (zzb2 + 112)) >> 30) != 0) {
                            break;
                        }
                        long j8 = j7 + 1;
                        if (zzegj.zzb(bArr, j7) > -65) {
                            break;
                        }
                        j2 = j8 + 1;
                        if (zzegj.zzb(bArr, j8) > -65) {
                            break;
                        }
                    } else {
                        return zza(bArr, b, j5, i4);
                    }
                } else if (i4 >= 2) {
                    i3 = i4 - 2;
                    long j9 = j5 + 1;
                    byte zzb3 = zzegj.zzb(bArr, j5);
                    if (zzb3 > -65 || ((b == -32 && zzb3 < -96) || (b == -19 && zzb3 >= -96))) {
                        break;
                    }
                    j5 = j9 + 1;
                    if (zzegj.zzb(bArr, j9) > -65) {
                        break;
                    }
                } else {
                    return zza(bArr, b, j5, i4);
                }
            } else if (i4 != 0) {
                i3 = i4 - 1;
                if (b < -62) {
                    break;
                }
                j2 = j5 + 1;
                if (zzegj.zzb(bArr, j5) > -65) {
                    break;
                }
            } else {
                return b;
            }
            j5 = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzegm
    public final int zzb(int i, byte[] bArr, int i2, int i3) {
        if ((i2 | i3 | (bArr.length - i3)) >= 0) {
            long j = i2;
            return zza(bArr, j, (int) (i3 - j));
        }
        throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzegm
    public final int zzb(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        int i3;
        char charAt;
        long j4 = i;
        long j5 = i2 + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char charAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(charAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            c = 128;
            j = 1;
            if (i4 >= length || (charAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zzegj.zza(bArr, j4, (byte) charAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char charAt3 = charSequence.charAt(i4);
            if (charAt3 >= c || j4 >= j5) {
                if (charAt3 < 2048 && j4 <= j5 - 2) {
                    long j6 = j4 + j;
                    zzegj.zza(bArr, j4, (byte) ((charAt3 >>> 6) | ImageUtils.SCALE_IMAGE_HEIGHT));
                    zzegj.zza(bArr, j6, (byte) ((charAt3 & '?') | 128));
                    j2 = j6 + j;
                    j3 = j;
                } else if ((charAt3 >= 55296 && 57343 >= charAt3) || j4 > j5 - 3) {
                    if (j4 > j5 - 4) {
                        if (55296 > charAt3 || charAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(charAt3);
                            sb2.append(" at index ");
                            sb2.append(j4);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        throw new zzego(i4, length);
                    }
                    int i5 = i4 + 1;
                    if (i5 != length) {
                        char charAt4 = charSequence.charAt(i5);
                        if (Character.isSurrogatePair(charAt3, charAt4)) {
                            int codePoint = Character.toCodePoint(charAt3, charAt4);
                            long j7 = j4 + 1;
                            zzegj.zza(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                            long j8 = j7 + 1;
                            zzegj.zza(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j9 = j8 + 1;
                            zzegj.zza(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                            j3 = 1;
                            j2 = j9 + 1;
                            zzegj.zza(bArr, j9, (byte) ((codePoint & 63) | 128));
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    throw new zzego(i4 - 1, length);
                } else {
                    long j10 = j4 + j;
                    zzegj.zza(bArr, j4, (byte) ((charAt3 >>> '\f') | AudioCodec.G723_DEC_SIZE));
                    long j11 = j10 + j;
                    zzegj.zza(bArr, j10, (byte) (((charAt3 >>> 6) & 63) | 128));
                    zzegj.zza(bArr, j11, (byte) ((charAt3 & '?') | 128));
                    j2 = j11 + 1;
                    j3 = 1;
                }
                i4++;
                c = 128;
                long j12 = j3;
                j4 = j2;
                j = j12;
            } else {
                long j13 = j4 + j;
                zzegj.zza(bArr, j4, (byte) charAt3);
                j3 = j;
                j2 = j13;
            }
            i4++;
            c = 128;
            long j122 = j3;
            j4 = j2;
            j = j122;
        }
        return (int) j4;
    }
}
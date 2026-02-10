package com.loc;

import com.google.common.primitives.UnsignedBytes;

/* compiled from: Base64.java */
public class ef {
    static final /* synthetic */ boolean a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Base64.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static abstract class a {
        public byte[] a;
        public int b;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Base64.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class b extends a {
        private static final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private int e;
        private int f;
        private final int[] g;

        public b(byte[] bArr) {
            this.a = bArr;
            this.g = c;
            this.e = 0;
            this.f = 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f3, code lost:
            if (r1 != 4) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean a(byte[] bArr, int i) {
            int i2 = this.e;
            if (i2 == 6) {
                return false;
            }
            int i3 = i + 0;
            int i4 = this.f;
            byte[] bArr2 = this.a;
            int[] iArr = this.g;
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3) {
                if (i2 == 0) {
                    while (true) {
                        int i7 = i5 + 4;
                        if (i7 > i3) {
                            break;
                        }
                        i4 = iArr[bArr[i5 + 3] & UnsignedBytes.MAX_VALUE] | (iArr[bArr[i5 + 1] & UnsignedBytes.MAX_VALUE] << 12) | (iArr[bArr[i5] & UnsignedBytes.MAX_VALUE] << 18) | (iArr[bArr[i5 + 2] & UnsignedBytes.MAX_VALUE] << 6);
                        if (i4 < 0) {
                            break;
                        }
                        bArr2[i6 + 2] = (byte) i4;
                        bArr2[i6 + 1] = (byte) (i4 >> 8);
                        bArr2[i6] = (byte) (i4 >> 16);
                        i6 += 3;
                        i5 = i7;
                    }
                    if (i5 >= i3) {
                        break;
                    }
                }
                int i8 = i5 + 1;
                int i9 = iArr[bArr[i5] & UnsignedBytes.MAX_VALUE];
                if (i2 != 0) {
                    if (i2 == 1) {
                        if (i9 < 0) {
                            if (i9 != -1) {
                                this.e = 6;
                                return false;
                            }
                        }
                        i4 = (i4 << 6) | i9;
                        i2++;
                    } else if (i2 == 2) {
                        if (i9 < 0) {
                            if (i9 == -2) {
                                bArr2[i6] = (byte) (i4 >> 4);
                                i6++;
                                i5 = i8;
                                i2 = 4;
                            } else if (i9 != -1) {
                                this.e = 6;
                                return false;
                            }
                        }
                        i4 = (i4 << 6) | i9;
                        i2++;
                    } else if (i2 == 3) {
                        if (i9 < 0) {
                            if (i9 != -2) {
                                if (i9 != -1) {
                                    break;
                                }
                            } else {
                                bArr2[i6 + 1] = (byte) (i4 >> 2);
                                bArr2[i6] = (byte) (i4 >> 10);
                                i6 += 2;
                                i5 = i8;
                                i2 = 5;
                            }
                        } else {
                            i4 = (i4 << 6) | i9;
                            bArr2[i6 + 2] = (byte) i4;
                            bArr2[i6 + 1] = (byte) (i4 >> 8);
                            bArr2[i6] = (byte) (i4 >> 16);
                            i6 += 3;
                            i5 = i8;
                            i2 = 0;
                        }
                    } else if (i2 == 4) {
                        if (i9 != -2) {
                            if (i9 != -1) {
                                this.e = 6;
                                return false;
                            }
                        }
                        i2++;
                    } else if (i2 == 5 && i9 != -1) {
                        this.e = 6;
                        return false;
                    }
                } else if (i9 >= 0) {
                    i2++;
                    i4 = i9;
                } else if (i9 != -1) {
                    this.e = 6;
                    return false;
                }
                i5 = i8;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    bArr2[i6] = (byte) (i4 >> 4);
                    i6++;
                } else if (i2 == 3) {
                    int i10 = i6 + 1;
                    bArr2[i6] = (byte) (i4 >> 10);
                    i6 = i10 + 1;
                    bArr2[i10] = (byte) (i4 >> 2);
                }
                this.e = i2;
                this.b = i6;
                return true;
            }
            this.e = 6;
            return false;
        }
    }

    private ef() {
    }

    public static byte[] a(byte[] bArr) {
        return a(bArr, bArr.length);
    }

    private static byte[] a(byte[] bArr, int i) {
        b bVar = new b(new byte[(i * 3) / 4]);
        if (bVar.a(bArr, i)) {
            if (bVar.b == bVar.a.length) {
                return bVar.a;
            }
            byte[] bArr2 = new byte[bVar.b];
            System.arraycopy(bVar.a, 0, bArr2, 0, bVar.b);
            return bArr2;
        }
        throw new IllegalArgumentException("bad base-64");
    }
}
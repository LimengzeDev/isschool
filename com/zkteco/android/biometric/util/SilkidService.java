package com.zkteco.android.biometric.util;

public class SilkidService {
    public static native int correctArc(long j, int i, int i2, int i3, int i4);

    public static native int correctCutin(long j, int i, int i2, int i3, int i4);

    public static native int correctCutout(long j, int i, int i2, int i3, int i4);

    public static native int correctFree(long j);

    public static native int correctGrid(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    public static native int correctImage(long j, byte[] bArr, byte[] bArr2);

    public static native int correctImage2Rgb(long j, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    public static native long correctInit();

    public static native int correctLinear(long j, int i);

    public static native int correctOption(long j, int i, int i2, int i3, int i4, int i5, int i6);

    public static native int correctPerspective(long j, int i, int i2, int i3, int i4);

    public static native int correctQuality(long j, int i);

    public static native int correctSizeorigin(long j, int i, int i2);

    public static native int correctUniform(long j, byte[] bArr, byte[] bArr2);

    public static native int silkidAntiFakeFree();

    public static native int silkidAntiFakeGetStatus(int[] iArr, int i);

    public static native int silkidAntiFakeInit(int i, int i2);

    public static native int silkidAntiFakeSetImage(byte[] bArr, int i, int i2, int i3);

    public static native void silkidBayerSmoothWithBlueOnly(byte[] bArr, int i, int i2);

    public static native void silkidBayerSmoothWithGreenOnly(byte[] bArr, int i, int i2);

    public static native void silkidComputeAntiCurve(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, float[] fArr2);

    public static native void silkidComputeAntiData(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6);

    public static native void silkidComputeAverageFromHistogram(int[] iArr, float[] fArr);

    public static native float silkidComputeFingerBrightScore(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public static native int silkidComputeFingerCenterFIQ(byte[] bArr, int i, int i2, int[] iArr, int[] iArr2, int[] iArr3);

    public static native int silkidComputeFingerImageScore(byte[] bArr, int i, int i2, int i3, int i4, int i5, boolean z, int i6);

    public static native void silkidComputeHistogram(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int[] iArr);

    public static native void silkidComputeImageContrast(byte[] bArr, byte[] bArr2, int i, int i2, float[] fArr);

    public static native void silkidComputeImageContrastEx(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, float f, float[] fArr);

    public static native int silkidComputeMainFIQ(byte[] bArr, int i, int i2);

    public static native int silkidComputeMainFIQEx(long j, byte[] bArr, int i, int i2, int i3, int i4, int[] iArr);

    public static native void silkidComputeRotatingCoordinate(int i, int i2, int i3, int i4, float f, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8);

    public static native void silkidGetImageInfoFromHistogram(int[] iArr, int i, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6);

    public static native void silkidGetPeakFromHistogramWithFilter(int[] iArr, int i, int[] iArr2);

    public static native void silkidSplitBayerData(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    public static native int sizeTarget(long j, int i, int i2);

    static {
        System.loadLibrary("zksilkid");
    }
}
package com.zkteco.android.biometric.module.fingerprintreader.meta;

public class PerspAdjustParams {
    short Bottom;
    int CalcSum = 0;
    short CheckSum;
    short Left;
    short Right;
    short Top;

    public boolean checkDataSum() {
        return true;
    }

    public int getLeft() {
        return this.Left;
    }

    public int getTop() {
        return this.Top;
    }

    public int getRight() {
        return this.Right;
    }

    public int getBottom() {
        return this.Bottom;
    }

    public int getCheckSum() {
        return this.CheckSum;
    }

    public void unPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 10) {
            return;
        }
        short s = (short) (bArr[0] & 255);
        this.Left = s;
        this.Left = (short) (s + ((short) ((bArr[1] << 8) & 65280)));
        short s2 = (short) (bArr[2] & 255);
        this.Top = s2;
        this.Top = (short) (s2 + ((short) ((bArr[3] << 8) & 65280)));
        short s3 = (short) (bArr[4] & 255);
        this.Right = s3;
        this.Right = (short) (s3 + ((short) ((bArr[5] << 8) & 65280)));
        short s4 = (short) (bArr[6] & 255);
        this.Bottom = s4;
        this.Bottom = (short) (s4 + ((short) ((bArr[7] << 8) & 65280)));
        short s5 = (short) (bArr[8] & 255);
        this.CheckSum = s5;
        this.CheckSum = (short) (s5 + ((short) ((bArr[9] << 8) & 65280)));
    }
}
package com.zkteco.android.biometric.module.fingerprintreader.meta;

public class ExposureParams {
    private int CheckSum;
    private int SensorBlueGain;
    private int SensorExposure;
    private int SensorGreenGain1;
    private int SensorGreenGain2;
    private int SensorRedGain;

    public int getSensorExposure() {
        return this.SensorExposure;
    }

    public int getSensorRedGain() {
        return this.SensorRedGain;
    }

    public int getSensorGreenGain1() {
        return this.SensorGreenGain1;
    }

    public int getSensorGreenGain2() {
        return this.SensorGreenGain2;
    }

    public int getSensorBlueGain() {
        return this.SensorBlueGain;
    }

    public void unPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 12) {
            return;
        }
        int i = bArr[0] & 255;
        this.SensorExposure = i;
        this.SensorExposure = i + ((bArr[1] << 8) & 65280);
        int i2 = bArr[2] & 255;
        this.SensorRedGain = i2;
        this.SensorRedGain = i2 + ((bArr[3] << 8) & 65280);
        int i3 = bArr[4] & 255;
        this.SensorGreenGain1 = i3;
        this.SensorGreenGain1 = i3 + ((bArr[5] << 8) & 65280);
        int i4 = bArr[6] & 255;
        this.SensorGreenGain2 = i4;
        this.SensorGreenGain2 = i4 + ((bArr[7] << 8) & 65280);
        int i5 = bArr[8] & 255;
        this.SensorBlueGain = i5;
        this.SensorBlueGain = i5 + ((bArr[9] << 8) & 65280);
        int i6 = bArr[10] & 255;
        this.CheckSum = i6;
        this.CheckSum = i6 + ((bArr[11] << 8) & 65280);
    }

    public boolean checkDataSum() {
        return ((((this.SensorExposure + 1) + this.SensorRedGain) + this.SensorGreenGain1) + this.SensorGreenGain2) + this.SensorBlueGain == this.CheckSum;
    }
}
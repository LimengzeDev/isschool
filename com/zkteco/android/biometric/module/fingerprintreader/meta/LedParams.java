package com.zkteco.android.biometric.module.fingerprintreader.meta;

public class LedParams {
    private byte Anti1LED;
    private byte Anti2LED;
    private byte GreenLED;
    private byte Main1LED;
    private byte Main2LED;
    private byte RedLED;
    private byte Side1LED;
    private byte Side2LED;
    private byte WhiteLED;
    private byte checkSum;

    public byte getMain1LED() {
        return this.Main1LED;
    }

    public byte getMain2LED() {
        return this.Main2LED;
    }

    public byte getSide1LED() {
        return this.Side1LED;
    }

    public byte getSide2LED() {
        return this.Side2LED;
    }

    public byte getAnti1LED() {
        return this.Anti1LED;
    }

    public byte getAnti2LED() {
        return this.Anti2LED;
    }

    public byte getRedLED() {
        return this.RedLED;
    }

    public byte getGreenLED() {
        return this.GreenLED;
    }

    public byte getWhiteLED() {
        return this.WhiteLED;
    }

    public void unPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 10) {
            return;
        }
        this.Main1LED = bArr[0];
        this.Main2LED = bArr[1];
        this.Side1LED = bArr[2];
        this.Side2LED = bArr[3];
        this.Anti1LED = bArr[4];
        this.Anti2LED = bArr[5];
        this.RedLED = bArr[6];
        this.GreenLED = bArr[7];
        this.WhiteLED = bArr[8];
        this.checkSum = bArr[9];
    }

    public boolean checkDataSum() {
        return ((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (this.Main1LED + 1)) + this.Main2LED)) + this.Side1LED)) + this.Side2LED)) + this.Anti1LED)) + this.Anti2LED)) + this.RedLED)) + this.GreenLED)) + this.WhiteLED)) & 255)) == this.checkSum;
    }
}
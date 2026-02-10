package com.zkteco.android.biometric.module.fingerprintreader.meta;

import org.MediaPlayer.PlayM4.Player;

public class DistortionParams {
    private int CheckSum;
    private int DstHeight;
    private int DstWidth;
    private int LeftBottomX;
    private int LeftBottomY;
    private int LeftTopX;
    private int LeftTopY;
    private int OrgHeight;
    private int OrgLeft;
    private int OrgTop;
    private int OrgWidth;
    private int RightBottomX;
    private int RightBottomY;
    private int RightTopX;
    private int RightTopY;

    public int getOrgLeft() {
        return this.OrgLeft;
    }

    public int getOrgTop() {
        return this.OrgTop;
    }

    public int getOrgWidth() {
        return this.OrgWidth;
    }

    public int getOrgHeight() {
        return this.OrgHeight;
    }

    public int getLeftTopX() {
        return this.LeftTopX;
    }

    public int getLeftTopY() {
        return this.LeftTopY;
    }

    public int getRightTopX() {
        return this.RightTopX;
    }

    public int getRightTopY() {
        return this.RightTopY;
    }

    public int getLeftBottomX() {
        return this.LeftBottomX;
    }

    public int getLeftBottomY() {
        return this.LeftBottomY;
    }

    public int getRightBottomX() {
        return this.RightBottomX;
    }

    public int getRightBottomY() {
        return this.RightBottomY;
    }

    public int getDstWidth() {
        return this.DstWidth;
    }

    public void setDstWidth(int i) {
        this.DstWidth = i;
    }

    public int getDstHeight() {
        return this.DstHeight;
    }

    public void setDstHeight(int i) {
        this.DstHeight = i;
    }

    public int getCheckSum() {
        return this.CheckSum;
    }

    public void unPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 30) {
            return;
        }
        int i = bArr[0] & 255;
        this.OrgLeft = i;
        this.OrgLeft = i + ((bArr[1] << 8) & 65280);
        int i2 = bArr[2] & 255;
        this.OrgTop = i2;
        this.OrgTop = i2 + ((bArr[3] << 8) & 65280);
        int i3 = bArr[4] & 255;
        this.OrgWidth = i3;
        this.OrgWidth = i3 + ((bArr[5] << 8) & 65280);
        int i4 = bArr[6] & 255;
        this.OrgHeight = i4;
        this.OrgHeight = i4 + ((bArr[7] << 8) & 65280);
        int i5 = bArr[8] & 255;
        this.LeftTopX = i5;
        this.LeftTopX = i5 + ((bArr[9] << 8) & 65280);
        int i6 = bArr[10] & 255;
        this.LeftTopY = i6;
        this.LeftTopY = i6 + ((bArr[11] << 8) & 65280);
        int i7 = bArr[12] & 255;
        this.RightTopX = i7;
        this.RightTopX = i7 + ((bArr[13] << 8) & 65280);
        int i8 = bArr[14] & 255;
        this.RightTopY = i8;
        this.RightTopY = i8 + ((bArr[15] << 8) & 65280);
        int i9 = bArr[16] & 255;
        this.LeftBottomX = i9;
        this.LeftBottomX = i9 + ((bArr[17] << 8) & 65280);
        int i10 = bArr[18] & 255;
        this.LeftBottomY = i10;
        this.LeftBottomY = i10 + ((bArr[19] << 8) & 65280);
        int i11 = bArr[20] & 255;
        this.RightBottomX = i11;
        this.RightBottomX = i11 + ((bArr[21] << 8) & 65280);
        int i12 = bArr[22] & 255;
        this.RightBottomY = i12;
        this.RightBottomY = i12 + ((bArr[23] << 8) & 65280);
        int i13 = bArr[24] & 255;
        this.DstWidth = i13;
        this.DstWidth = i13 + ((bArr[25] << 8) & 65280);
        int i14 = bArr[26] & 255;
        this.DstHeight = i14;
        this.DstHeight = i14 + ((bArr[27] << 8) & 65280);
        int i15 = bArr[28] & 255;
        this.CheckSum = i15;
        this.CheckSum = i15 + ((bArr[29] << 8) & 65280);
    }

    public boolean checkDataSum() {
        return (((((((((((((((this.OrgLeft + 1) + this.OrgTop) + this.OrgWidth) + this.OrgHeight) + this.LeftTopX) + this.LeftTopY) + this.RightTopX) + this.RightTopY) + this.LeftBottomX) + this.LeftBottomY) + this.RightBottomX) + this.RightBottomY) + this.DstWidth) + this.DstHeight) & Player.VOLUME_MAX) == this.CheckSum;
    }
}
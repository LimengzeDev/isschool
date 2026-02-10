package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.google.common.primitives.UnsignedBytes;

public final class VorbisBitArray {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public VorbisBitArray(byte[] data) {
        this.data = data;
        this.byteLimit = data.length;
    }

    public void reset() {
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    public boolean readBit() {
        boolean z = (((this.data[this.byteOffset] & UnsignedBytes.MAX_VALUE) >> this.bitOffset) & 1) == 1;
        skipBits(1);
        return z;
    }

    public int readBits(int numBits) {
        int i = this.byteOffset;
        int min = Math.min(numBits, 8 - this.bitOffset);
        int i2 = i + 1;
        int i3 = ((this.data[i] & UnsignedBytes.MAX_VALUE) >> this.bitOffset) & (255 >> (8 - min));
        while (min < numBits) {
            i3 |= (this.data[i2] & UnsignedBytes.MAX_VALUE) << min;
            min += 8;
            i2++;
        }
        int i4 = i3 & ((-1) >>> (32 - numBits));
        skipBits(numBits);
        return i4;
    }

    public void skipBits(int numBits) {
        int i = numBits / 8;
        int i2 = this.byteOffset + i;
        this.byteOffset = i2;
        int i3 = this.bitOffset + (numBits - (i * 8));
        this.bitOffset = i3;
        if (i3 > 7) {
            this.byteOffset = i2 + 1;
            this.bitOffset = i3 - 8;
        }
        assertValidOffset();
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public void setPosition(int position) {
        int i = position / 8;
        this.byteOffset = i;
        this.bitOffset = position - (i * 8);
        assertValidOffset();
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    private void assertValidOffset() {
        int i;
        int i2 = this.byteOffset;
        Assertions.checkState(i2 >= 0 && (i2 < (i = this.byteLimit) || (i2 == i && this.bitOffset == 0)));
    }
}
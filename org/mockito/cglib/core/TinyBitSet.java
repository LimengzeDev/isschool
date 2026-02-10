package org.mockito.cglib.core;

public class TinyBitSet {
    private static int[] T = new int[256];
    private int value = 0;

    private static int gcount(int i) {
        int i2 = 0;
        while (i != 0) {
            i2++;
            i &= i - 1;
        }
        return i2;
    }

    private static int log2(int i) {
        int i2 = 0;
        while (i != 0) {
            i2++;
            i >>= 1;
        }
        return i2;
    }

    private static int topbit(int i) {
        int i2 = 0;
        while (i != 0) {
            i2 = (-i) & i;
            i ^= i2;
        }
        return i2;
    }

    static {
        for (int i = 0; i < 256; i++) {
            T[i] = gcount(i);
        }
    }

    public int length() {
        return log2(topbit(this.value));
    }

    public int cardinality() {
        int i = 0;
        for (int i2 = this.value; i2 != 0; i2 >>= 8) {
            i += T[i2 & 255];
        }
        return i;
    }

    public boolean get(int i) {
        return ((1 << i) & this.value) != 0;
    }

    public void set(int i) {
        this.value = (1 << i) | this.value;
    }

    public void clear(int i) {
        this.value = (~(1 << i)) & this.value;
    }
}
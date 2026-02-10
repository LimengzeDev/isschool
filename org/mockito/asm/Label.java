package org.mockito.asm;

public class Label {
    static final int DEBUG = 1;
    static final int JSR = 128;
    static final int PUSHED = 8;
    static final int REACHABLE = 64;
    static final int RESIZED = 4;
    static final int RESOLVED = 2;
    static final int RET = 256;
    static final int STORE = 32;
    static final int SUBROUTINE = 512;
    static final int TARGET = 16;
    static final int VISITED = 1024;
    Frame frame;
    public Object info;
    int inputStackTop;
    int line;
    Label next;
    int outputStackMax;
    int position;
    private int referenceCount;
    private int[] srcAndRefPositions;
    int status;
    Label successor;
    Edge successors;

    public int getOffset() {
        if ((this.status & 2) == 0) {
            throw new IllegalStateException("Label offset position has not been resolved yet");
        }
        return this.position;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void put(MethodWriter methodWriter, ByteVector byteVector, int i, boolean z) {
        if ((this.status & 2) != 0) {
            if (z) {
                byteVector.putInt(this.position - i);
            } else {
                byteVector.putShort(this.position - i);
            }
        } else if (z) {
            addReference((-1) - i, byteVector.length);
            byteVector.putInt(-1);
        } else {
            addReference(i, byteVector.length);
            byteVector.putShort(-1);
        }
    }

    private void addReference(int i, int i2) {
        if (this.srcAndRefPositions == null) {
            this.srcAndRefPositions = new int[6];
        }
        int i3 = this.referenceCount;
        int[] iArr = this.srcAndRefPositions;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.srcAndRefPositions = iArr2;
        }
        int[] iArr3 = this.srcAndRefPositions;
        int i4 = this.referenceCount;
        int i5 = i4 + 1;
        this.referenceCount = i5;
        iArr3[i4] = i;
        this.referenceCount = i5 + 1;
        iArr3[i5] = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean resolve(MethodWriter methodWriter, int i, byte[] bArr) {
        this.status |= 2;
        this.position = i;
        int i2 = 0;
        boolean z = false;
        while (i2 < this.referenceCount) {
            int[] iArr = this.srcAndRefPositions;
            int i3 = i2 + 1;
            int i4 = iArr[i2];
            int i5 = i3 + 1;
            int i6 = iArr[i3];
            if (i4 >= 0) {
                int i7 = i - i4;
                if (i7 < -32768 || i7 > 32767) {
                    int i8 = i6 - 1;
                    int i9 = bArr[i8] & 255;
                    if (i9 <= 168) {
                        bArr[i8] = (byte) (i9 + 49);
                    } else {
                        bArr[i8] = (byte) (i9 + 20);
                    }
                    z = true;
                }
                bArr[i6] = (byte) (i7 >>> 8);
                bArr[i6 + 1] = (byte) i7;
            } else {
                int i10 = i4 + i + 1;
                int i11 = i6 + 1;
                bArr[i6] = (byte) (i10 >>> 24);
                int i12 = i11 + 1;
                bArr[i11] = (byte) (i10 >>> 16);
                bArr[i12] = (byte) (i10 >>> 8);
                bArr[i12 + 1] = (byte) i10;
            }
            i2 = i5;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Label getFirst() {
        Frame frame = this.frame;
        return frame == null ? this : frame.owner;
    }

    boolean inSubroutine(long j) {
        return ((this.status & 1024) == 0 || (this.srcAndRefPositions[(int) (j >>> 32)] & ((int) j)) == 0) ? false : true;
    }

    boolean inSameSubroutine(Label label) {
        int i = 0;
        while (true) {
            int[] iArr = this.srcAndRefPositions;
            if (i >= iArr.length) {
                return false;
            }
            if ((iArr[i] & label.srcAndRefPositions[i]) != 0) {
                return true;
            }
            i++;
        }
    }

    void addToSubroutine(long j, int i) {
        int i2 = this.status;
        if ((i2 & 1024) == 0) {
            this.status = i2 | 1024;
            this.srcAndRefPositions = new int[((i - 1) / 32) + 1];
        }
        int[] iArr = this.srcAndRefPositions;
        int i3 = (int) (j >>> 32);
        iArr[i3] = iArr[i3] | ((int) j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void visitSubroutine(Label label, long j, int i) {
        if (label != null) {
            int i2 = this.status;
            if ((i2 & 1024) != 0) {
                return;
            }
            int i3 = i2 | 1024;
            this.status = i3;
            if ((i3 & 256) != 0 && !inSameSubroutine(label)) {
                Edge edge = new Edge();
                edge.info = this.inputStackTop;
                edge.successor = label.successors.successor;
                edge.next = this.successors;
                this.successors = edge;
            }
        } else if (inSubroutine(j)) {
            return;
        } else {
            addToSubroutine(j, i);
        }
        for (Edge edge2 = this.successors; edge2 != null; edge2 = edge2.next) {
            if ((this.status & 128) == 0 || edge2 != this.successors.next) {
                edge2.successor.visitSubroutine(label, j, i);
            }
        }
    }

    public String toString() {
        return "L" + System.identityHashCode(this);
    }
}
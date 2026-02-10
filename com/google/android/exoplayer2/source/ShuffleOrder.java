package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

public interface ShuffleOrder {
    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int insertionIndex, int insertionCount);

    ShuffleOrder cloneAndRemove(int indexFrom, int indexToExclusive);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int index);

    int getPreviousIndex(int index);

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int length) {
            this(length, new Random());
        }

        public DefaultShuffleOrder(int length, long randomSeed) {
            this(length, new Random(randomSeed));
        }

        public DefaultShuffleOrder(int[] shuffledIndices, long randomSeed) {
            this(Arrays.copyOf(shuffledIndices, shuffledIndices.length), new Random(randomSeed));
        }

        private DefaultShuffleOrder(int length, Random random) {
            this(createShuffledList(length, random), random);
        }

        private DefaultShuffleOrder(int[] shuffled, Random random) {
            this.shuffled = shuffled;
            this.random = random;
            this.indexInShuffled = new int[shuffled.length];
            for (int i = 0; i < shuffled.length; i++) {
                this.indexInShuffled[shuffled[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int index) {
            int i = this.indexInShuffled[index] + 1;
            int[] iArr = this.shuffled;
            if (i < iArr.length) {
                return iArr[i];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int index) {
            int i = this.indexInShuffled[index] - 1;
            if (i >= 0) {
                return this.shuffled[i];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int insertionIndex, int insertionCount) {
            int[] iArr = new int[insertionCount];
            int[] iArr2 = new int[insertionCount];
            int i = 0;
            int i2 = 0;
            while (i2 < insertionCount) {
                iArr[i2] = this.random.nextInt(this.shuffled.length + 1);
                int i3 = i2 + 1;
                int nextInt = this.random.nextInt(i3);
                iArr2[i2] = iArr2[nextInt];
                iArr2[nextInt] = i2 + insertionIndex;
                i2 = i3;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.shuffled.length + insertionCount];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr4 = this.shuffled;
                if (i < iArr4.length + insertionCount) {
                    if (i4 < insertionCount && i5 == iArr[i4]) {
                        iArr3[i] = iArr2[i4];
                        i4++;
                    } else {
                        int i6 = i5 + 1;
                        iArr3[i] = iArr4[i5];
                        if (iArr3[i] >= insertionIndex) {
                            iArr3[i] = iArr3[i] + insertionCount;
                        }
                        i5 = i6;
                    }
                    i++;
                } else {
                    return new DefaultShuffleOrder(iArr3, new Random(this.random.nextLong()));
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int indexFrom, int indexToExclusive) {
            int i = indexToExclusive - indexFrom;
            int[] iArr = new int[this.shuffled.length - i];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.shuffled;
                if (i2 < iArr2.length) {
                    if (iArr2[i2] < indexFrom || iArr2[i2] >= indexToExclusive) {
                        iArr[i2 - i3] = iArr2[i2] >= indexFrom ? iArr2[i2] - i : iArr2[i2];
                    } else {
                        i3++;
                    }
                    i2++;
                } else {
                    return new DefaultShuffleOrder(iArr, new Random(this.random.nextLong()));
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        private static int[] createShuffledList(int length, Random random) {
            int[] iArr = new int[length];
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                int nextInt = random.nextInt(i2);
                iArr[i] = iArr[nextInt];
                iArr[nextInt] = i;
                i = i2;
            }
            return iArr;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int index) {
            int i = index - 1;
            if (i >= 0) {
                return i;
            }
            return -1;
        }

        public UnshuffledShuffleOrder(int length) {
            this.length = length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int index) {
            int i = index + 1;
            if (i < this.length) {
                return i;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int i = this.length;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            return this.length > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int insertionIndex, int insertionCount) {
            return new UnshuffledShuffleOrder(this.length + insertionCount);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int indexFrom, int indexToExclusive) {
            return new UnshuffledShuffleOrder((this.length - indexToExclusive) + indexFrom);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }
    }
}
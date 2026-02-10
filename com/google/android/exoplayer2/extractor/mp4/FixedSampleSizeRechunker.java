package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;

final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] offsets, int[] sizes, int maximumSize, long[] timestamps, int[] flags, long duration) {
            this.offsets = offsets;
            this.sizes = sizes;
            this.maximumSize = maximumSize;
            this.timestamps = timestamps;
            this.flags = flags;
            this.duration = duration;
        }
    }

    public static Results rechunk(int fixedSampleSize, long[] chunkOffsets, int[] chunkSampleCounts, long timestampDeltaInTimeUnits) {
        int i = 8192 / fixedSampleSize;
        int i2 = 0;
        for (int i3 : chunkSampleCounts) {
            i2 += Util.ceilDivide(i3, i);
        }
        long[] jArr = new long[i2];
        int[] iArr = new int[i2];
        long[] jArr2 = new long[i2];
        int[] iArr2 = new int[i2];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < chunkSampleCounts.length; i7++) {
            int i8 = chunkSampleCounts[i7];
            long j = chunkOffsets[i7];
            while (i8 > 0) {
                int min = Math.min(i, i8);
                jArr[i5] = j;
                iArr[i5] = fixedSampleSize * min;
                i6 = Math.max(i6, iArr[i5]);
                jArr2[i5] = i4 * timestampDeltaInTimeUnits;
                iArr2[i5] = 1;
                j += iArr[i5];
                i4 += min;
                i8 -= min;
                i5++;
            }
        }
        return new Results(jArr, iArr, i6, jArr2, iArr2, timestampDeltaInTimeUnits * i4);
    }

    private FixedSampleSizeRechunker() {
    }
}
package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

final class WavSeekMap implements SeekMap {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final WavHeader wavHeader;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public WavSeekMap(WavHeader wavHeader, int framesPerBlock, long dataStartPosition, long dataEndPosition) {
        this.wavHeader = wavHeader;
        this.framesPerBlock = framesPerBlock;
        this.firstBlockPosition = dataStartPosition;
        long j = (dataEndPosition - dataStartPosition) / wavHeader.blockSize;
        this.blockCount = j;
        this.durationUs = blockIndexToTimeUs(j);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long timeUs) {
        long constrainValue = Util.constrainValue((this.wavHeader.frameRateHz * timeUs) / (this.framesPerBlock * 1000000), 0L, this.blockCount - 1);
        long j = this.firstBlockPosition + (this.wavHeader.blockSize * constrainValue);
        long blockIndexToTimeUs = blockIndexToTimeUs(constrainValue);
        SeekPoint seekPoint = new SeekPoint(blockIndexToTimeUs, j);
        if (blockIndexToTimeUs >= timeUs || constrainValue == this.blockCount - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j2 = constrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(blockIndexToTimeUs(j2), this.firstBlockPosition + (this.wavHeader.blockSize * j2)));
    }

    private long blockIndexToTimeUs(long blockIndex) {
        return Util.scaleLargeTimestamp(blockIndex * this.framesPerBlock, 1000000L, this.wavHeader.frameRateHz);
    }
}
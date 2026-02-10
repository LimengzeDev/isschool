package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public final class PsBinarySearchSeeker extends BinarySearchSeeker {
    private static final int MINIMUM_SEARCH_RANGE_BYTES = 1000;
    private static final long SEEK_TOLERANCE_US = 100000;
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;

    public PsBinarySearchSeeker(TimestampAdjuster scrTimestampAdjuster, long streamDurationUs, long inputLength) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsScrSeeker(scrTimestampAdjuster), streamDurationUs, 0L, streamDurationUs + 1, 0L, inputLength, 188L, 1000);
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    private static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {
        private final ParsableByteArray packetBuffer;
        private final TimestampAdjuster scrTimestampAdjuster;

        private PsScrSeeker(TimestampAdjuster scrTimestampAdjuster) {
            this.scrTimestampAdjuster = scrTimestampAdjuster;
            this.packetBuffer = new ParsableByteArray();
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput input, long targetTimestamp) throws IOException {
            long position = input.getPosition();
            int min = (int) Math.min((long) SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, input.getLength() - position);
            this.packetBuffer.reset(min);
            input.peekFully(this.packetBuffer.getData(), 0, min);
            return searchForScrValueInBuffer(this.packetBuffer, targetTimestamp, position);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public void onSeekFinished() {
            this.packetBuffer.reset(Util.EMPTY_BYTE_ARRAY);
        }

        private BinarySearchSeeker.TimestampSearchResult searchForScrValueInBuffer(ParsableByteArray packetBuffer, long targetScrTimeUs, long bufferStartOffset) {
            int i = -1;
            long j = -9223372036854775807L;
            int i2 = -1;
            while (packetBuffer.bytesLeft() >= 4) {
                if (PsBinarySearchSeeker.peekIntAtPosition(packetBuffer.getData(), packetBuffer.getPosition()) != 442) {
                    packetBuffer.skipBytes(1);
                } else {
                    packetBuffer.skipBytes(4);
                    long readScrValueFromPack = PsDurationReader.readScrValueFromPack(packetBuffer);
                    if (readScrValueFromPack != C.TIME_UNSET) {
                        long adjustTsTimestamp = this.scrTimestampAdjuster.adjustTsTimestamp(readScrValueFromPack);
                        if (adjustTsTimestamp > targetScrTimeUs) {
                            if (j == C.TIME_UNSET) {
                                return BinarySearchSeeker.TimestampSearchResult.overestimatedResult(adjustTsTimestamp, bufferStartOffset);
                            }
                            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(bufferStartOffset + i2);
                        } else if (PsBinarySearchSeeker.SEEK_TOLERANCE_US + adjustTsTimestamp > targetScrTimeUs) {
                            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(bufferStartOffset + packetBuffer.getPosition());
                        } else {
                            i2 = packetBuffer.getPosition();
                            j = adjustTsTimestamp;
                        }
                    }
                    skipToEndOfCurrentPack(packetBuffer);
                    i = packetBuffer.getPosition();
                }
            }
            if (j != C.TIME_UNSET) {
                return BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j, bufferStartOffset + i);
            }
            return BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
        }

        private static void skipToEndOfCurrentPack(ParsableByteArray packetBuffer) {
            int peekIntAtPosition;
            int limit = packetBuffer.limit();
            if (packetBuffer.bytesLeft() < 10) {
                packetBuffer.setPosition(limit);
                return;
            }
            packetBuffer.skipBytes(9);
            int readUnsignedByte = packetBuffer.readUnsignedByte() & 7;
            if (packetBuffer.bytesLeft() < readUnsignedByte) {
                packetBuffer.setPosition(limit);
                return;
            }
            packetBuffer.skipBytes(readUnsignedByte);
            if (packetBuffer.bytesLeft() >= 4) {
                if (PsBinarySearchSeeker.peekIntAtPosition(packetBuffer.getData(), packetBuffer.getPosition()) == 443) {
                    packetBuffer.skipBytes(4);
                    int readUnsignedShort = packetBuffer.readUnsignedShort();
                    if (packetBuffer.bytesLeft() < readUnsignedShort) {
                        packetBuffer.setPosition(limit);
                        return;
                    }
                    packetBuffer.skipBytes(readUnsignedShort);
                }
                while (packetBuffer.bytesLeft() >= 4 && (peekIntAtPosition = PsBinarySearchSeeker.peekIntAtPosition(packetBuffer.getData(), packetBuffer.getPosition())) != 442 && peekIntAtPosition != 441 && (peekIntAtPosition >>> 8) == 1) {
                    packetBuffer.skipBytes(4);
                    if (packetBuffer.bytesLeft() < 2) {
                        packetBuffer.setPosition(limit);
                        return;
                    }
                    packetBuffer.setPosition(Math.min(packetBuffer.limit(), packetBuffer.getPosition() + packetBuffer.readUnsignedShort()));
                }
                return;
            }
            packetBuffer.setPosition(limit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int peekIntAtPosition(byte[] data, int position) {
        return (data[position + 3] & UnsignedBytes.MAX_VALUE) | ((data[position] & UnsignedBytes.MAX_VALUE) << 24) | ((data[position + 1] & UnsignedBytes.MAX_VALUE) << 16) | ((data[position + 2] & UnsignedBytes.MAX_VALUE) << 8);
    }
}
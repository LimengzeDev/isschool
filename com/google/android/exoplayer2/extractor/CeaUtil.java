package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

public final class CeaUtil {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";
    public static final int USER_DATA_IDENTIFIER_GA94 = 1195456820;
    public static final int USER_DATA_TYPE_CODE_MPEG_CC = 3;

    public static void consume(long presentationTimeUs, ParsableByteArray seiBuffer, TrackOutput[] outputs) {
        while (true) {
            if (seiBuffer.bytesLeft() <= 1) {
                return;
            }
            int readNon255TerminatedValue = readNon255TerminatedValue(seiBuffer);
            int readNon255TerminatedValue2 = readNon255TerminatedValue(seiBuffer);
            int position = seiBuffer.getPosition() + readNon255TerminatedValue2;
            if (readNon255TerminatedValue2 == -1 || readNon255TerminatedValue2 > seiBuffer.bytesLeft()) {
                Log.w(TAG, "Skipping remainder of malformed SEI NAL unit.");
                position = seiBuffer.limit();
            } else if (readNon255TerminatedValue == 4 && readNon255TerminatedValue2 >= 8) {
                int readUnsignedByte = seiBuffer.readUnsignedByte();
                int readUnsignedShort = seiBuffer.readUnsignedShort();
                int readInt = readUnsignedShort == 49 ? seiBuffer.readInt() : 0;
                int readUnsignedByte2 = seiBuffer.readUnsignedByte();
                if (readUnsignedShort == 47) {
                    seiBuffer.skipBytes(1);
                }
                boolean z = readUnsignedByte == 181 && (readUnsignedShort == 49 || readUnsignedShort == 47) && readUnsignedByte2 == 3;
                if (readUnsignedShort == 49) {
                    z &= readInt == 1195456820;
                }
                if (z) {
                    consumeCcData(presentationTimeUs, seiBuffer, outputs);
                }
            }
            seiBuffer.setPosition(position);
        }
    }

    public static void consumeCcData(long presentationTimeUs, ParsableByteArray ccDataBuffer, TrackOutput[] outputs) {
        int readUnsignedByte = ccDataBuffer.readUnsignedByte();
        if ((readUnsignedByte & 64) != 0) {
            ccDataBuffer.skipBytes(1);
            int i = (readUnsignedByte & 31) * 3;
            int position = ccDataBuffer.getPosition();
            for (TrackOutput trackOutput : outputs) {
                ccDataBuffer.setPosition(position);
                trackOutput.sampleData(ccDataBuffer, i);
                if (presentationTimeUs != C.TIME_UNSET) {
                    trackOutput.sampleMetadata(presentationTimeUs, 1, i, 0, null);
                }
            }
        }
    }

    private static int readNon255TerminatedValue(ParsableByteArray buffer) {
        int i = 0;
        while (buffer.bytesLeft() != 0) {
            int readUnsignedByte = buffer.readUnsignedByte();
            i += readUnsignedByte;
            if (readUnsignedByte != 255) {
                return i;
            }
        }
        return -1;
    }

    private CeaUtil() {
    }
}
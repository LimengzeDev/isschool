package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import com.hikvision.audio.AudioCodec;
import com.hikvision.audio.AudioCodecParam;
import com.hikvision.netsdk.HCNetSDK;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class DtsUtil {
    public static final int DTS_HD_MAX_RATE_BYTES_PER_SECOND = 2250000;
    public static final int DTS_MAX_RATE_BYTES_PER_SECOND = 192000;
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = Byte.MAX_VALUE;
    private static final byte FIRST_BYTE_LE = -2;
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int[] CHANNELS_BY_AMODE = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] SAMPLE_RATE_BY_SFREQ = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, AudioCodecParam.AudioSampleRate.AUDIO_SAMPLERATE_44K, -1, -1, 12000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_24K, 48000, -1, -1};
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, AudioCodec.G722_DEC_SIZE, HCNetSDK.SCREENCONTROL_ABILITY, 1920, 2048, HCNetSDKByJNA.NET_DVR_GET_CARD_RIGHT_WEEK_PLAN_V50, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static boolean isSyncWord(int word) {
        return word == SYNC_VALUE_BE || word == SYNC_VALUE_LE || word == SYNC_VALUE_14B_BE || word == SYNC_VALUE_14B_LE;
    }

    public static Format parseDtsFormat(byte[] frame, String trackId, String language, DrmInitData drmInitData) {
        ParsableBitArray normalizedFrameHeader = getNormalizedFrameHeader(frame);
        normalizedFrameHeader.skipBits(60);
        int i = CHANNELS_BY_AMODE[normalizedFrameHeader.readBits(6)];
        int i2 = SAMPLE_RATE_BY_SFREQ[normalizedFrameHeader.readBits(4)];
        int readBits = normalizedFrameHeader.readBits(5);
        int[] iArr = TWICE_BITRATE_KBPS_BY_RATE;
        int i3 = readBits >= iArr.length ? -1 : (iArr[readBits] * 1000) / 2;
        normalizedFrameHeader.skipBits(10);
        return new Format.Builder().setId(trackId).setSampleMimeType(MimeTypes.AUDIO_DTS).setAverageBitrate(i3).setChannelCount(i + (normalizedFrameHeader.readBits(2) > 0 ? 1 : 0)).setSampleRate(i2).setDrmInitData(drmInitData).setLanguage(language).build();
    }

    public static int parseDtsAudioSampleCount(byte[] data) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = data[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (data[4] & 7) << 4;
                b2 = data[7];
            } else if (b3 == 31) {
                i = (data[5] & 7) << 4;
                b2 = data[6];
            } else {
                i = (data[4] & 1) << 6;
                b = data[5];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (data[5] & 1) << 6;
        b = data[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    public static int parseDtsAudioSampleCount(ByteBuffer buffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        int position = buffer.position();
        byte b3 = buffer.get(position);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (buffer.get(position + 4) & 7) << 4;
                b2 = buffer.get(position + 7);
            } else if (b3 == 31) {
                i = (buffer.get(position + 5) & 7) << 4;
                b2 = buffer.get(position + 6);
            } else {
                i = (buffer.get(position + 4) & 1) << 6;
                b = buffer.get(position + 5);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (buffer.get(position + 5) & 1) << 6;
        b = buffer.get(position + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getDtsFrameSize(byte[] data) {
        int i;
        byte b;
        int i2;
        int i3;
        byte b2;
        boolean z = false;
        byte b3 = data[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i3 = ((data[7] & 3) << 12) | ((data[6] & 255) << 4);
                b2 = data[9];
            } else if (b3 == 31) {
                i3 = ((data[6] & 3) << 12) | ((data[7] & 255) << 4);
                b2 = data[8];
            } else {
                i = ((data[5] & 3) << 12) | ((data[6] & 255) << 4);
                b = data[7];
            }
            i2 = (((b2 & 60) >> 2) | i3) + 1;
            z = true;
            return !z ? (i2 * 16) / 14 : i2;
        }
        i = ((data[4] & 3) << 12) | ((data[7] & 255) << 4);
        b = data[6];
        i2 = (((b & 240) >> 4) | i) + 1;
        if (!z) {
        }
    }

    private static ParsableBitArray getNormalizedFrameHeader(byte[] frameHeader) {
        if (frameHeader[0] == Byte.MAX_VALUE) {
            return new ParsableBitArray(frameHeader);
        }
        byte[] copyOf = Arrays.copyOf(frameHeader, frameHeader.length);
        if (isLittleEndianFrameHeader(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(copyOf);
        if (copyOf[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(copyOf);
            while (parsableBitArray2.bitsLeft() >= 16) {
                parsableBitArray2.skipBits(2);
                parsableBitArray.putInt(parsableBitArray2.readBits(14), 14);
            }
        }
        parsableBitArray.reset(copyOf);
        return parsableBitArray;
    }

    private static boolean isLittleEndianFrameHeader(byte[] frameHeader) {
        return frameHeader[0] == -2 || frameHeader[0] == -1;
    }

    private DtsUtil() {
    }
}
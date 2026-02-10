package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.MimeTypes;
import com.hikvision.audio.AudioCodecParam;

public final class MpegAudioUtil {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {AudioCodecParam.AudioSampleRate.AUDIO_SAMPLERATE_44K, 48000, 32000};
    private static final int[] BITRATE_V1_L1 = {32000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] BITRATE_V2_L1 = {32000, 48000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K, 80000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_144K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K, 176000, 192000, 224000, 256000};
    private static final int[] BITRATE_V1_L2 = {32000, 48000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K, 80000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K, 192000, 224000, 256000, 320000, 384000};
    private static final int[] BITRATE_V1_L3 = {32000, 40000, 48000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K, 80000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K, 192000, 224000, 256000, 320000};
    private static final int[] BITRATE_V2 = {8000, 16000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_24K, 32000, 40000, 48000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K, 80000, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_144K, AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K};

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMagicPresent(int headerData) {
        return (headerData & (-2097152)) == -2097152;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Header {
        public int bitrate;
        public int channels;
        public int frameSize;
        public String mimeType;
        public int sampleRate;
        public int samplesPerFrame;
        public int version;

        public boolean setForHeaderData(int headerData) {
            int i;
            int i2;
            int i3;
            int i4;
            if (!MpegAudioUtil.isMagicPresent(headerData) || (i = (headerData >>> 19) & 3) == 1 || (i2 = (headerData >>> 17) & 3) == 0 || (i3 = (headerData >>> 12) & 15) == 0 || i3 == 15 || (i4 = (headerData >>> 10) & 3) == 3) {
                return false;
            }
            this.version = i;
            this.mimeType = MpegAudioUtil.MIME_TYPE_BY_LAYER[3 - i2];
            int i5 = MpegAudioUtil.SAMPLING_RATE_V1[i4];
            this.sampleRate = i5;
            if (i == 2) {
                this.sampleRate = i5 / 2;
            } else if (i == 0) {
                this.sampleRate = i5 / 4;
            }
            int i6 = (headerData >>> 9) & 1;
            this.samplesPerFrame = MpegAudioUtil.getFrameSizeInSamples(i, i2);
            if (i2 == 3) {
                int i7 = i == 3 ? MpegAudioUtil.BITRATE_V1_L1[i3 - 1] : MpegAudioUtil.BITRATE_V2_L1[i3 - 1];
                this.bitrate = i7;
                this.frameSize = (((i7 * 12) / this.sampleRate) + i6) * 4;
            } else {
                if (i == 3) {
                    int i8 = i2 == 2 ? MpegAudioUtil.BITRATE_V1_L2[i3 - 1] : MpegAudioUtil.BITRATE_V1_L3[i3 - 1];
                    this.bitrate = i8;
                    this.frameSize = ((i8 * 144) / this.sampleRate) + i6;
                } else {
                    int i9 = MpegAudioUtil.BITRATE_V2[i3 - 1];
                    this.bitrate = i9;
                    this.frameSize = (((i2 == 1 ? 72 : 144) * i9) / this.sampleRate) + i6;
                }
            }
            this.channels = ((headerData >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int getFrameSize(int headerData) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (!isMagicPresent(headerData) || (i = (headerData >>> 19) & 3) == 1 || (i2 = (headerData >>> 17) & 3) == 0 || (i3 = (headerData >>> 12) & 15) == 0 || i3 == 15 || (i4 = (headerData >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = SAMPLING_RATE_V1[i4];
        if (i == 2) {
            i6 /= 2;
        } else if (i == 0) {
            i6 /= 4;
        }
        int i7 = (headerData >>> 9) & 1;
        if (i2 == 3) {
            return ((((i == 3 ? BITRATE_V1_L1[i3 - 1] : BITRATE_V2_L1[i3 - 1]) * 12) / i6) + i7) * 4;
        }
        if (i == 3) {
            i5 = i2 == 2 ? BITRATE_V1_L2[i3 - 1] : BITRATE_V1_L3[i3 - 1];
        } else {
            i5 = BITRATE_V2[i3 - 1];
        }
        if (i == 3) {
            return ((i5 * 144) / i6) + i7;
        }
        return (((i2 == 1 ? 72 : 144) * i5) / i6) + i7;
    }

    public static int parseMpegAudioFrameSampleCount(int headerData) {
        int i;
        int i2;
        if (!isMagicPresent(headerData) || (i = (headerData >>> 19) & 3) == 1 || (i2 = (headerData >>> 17) & 3) == 0) {
            return -1;
        }
        int i3 = (headerData >>> 12) & 15;
        int i4 = (headerData >>> 10) & 3;
        if (i3 == 0 || i3 == 15 || i4 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i, i2);
    }

    private MpegAudioUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFrameSizeInSamples(int version, int layer) {
        if (layer == 1) {
            if (version == 3) {
                return 1152;
            }
            return SAMPLES_PER_FRAME_L3_V2;
        } else if (layer != 2) {
            if (layer == 3) {
                return SAMPLES_PER_FRAME_L1;
            }
            throw new IllegalArgumentException();
        } else {
            return 1152;
        }
    }
}
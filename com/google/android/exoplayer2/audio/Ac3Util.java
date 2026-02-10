package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.UnsignedBytes;
import com.hikvision.audio.AudioCodecParam;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import com.hikvision.netsdk.SDKError;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

public final class Ac3Util {
    public static final int AC3_MAX_RATE_BYTES_PER_SECOND = 80000;
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    public static final String E_AC3_JOC_CODEC_STRING = "ec+3";
    public static final int E_AC3_MAX_RATE_BYTES_PER_SECOND = 768000;
    public static final int TRUEHD_MAX_RATE_BYTES_PER_SECOND = 3062500;
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = {1, 2, 3, 6};
    private static final int[] SAMPLE_RATE_BY_FSCOD = {48000, AudioCodecParam.AudioSampleRate.AUDIO_SAMPLERATE_44K, 32000};
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = {AudioCodecParam.AudioBitRate.AUDIO_BITRATE_24K, 22050, 16000};
    private static final int[] CHANNEL_COUNT_BY_ACMOD = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = {69, 87, 104, 121, NET_DVR_LOG_TYPE.MINOR_REMOTE_IPC_DEL, NET_DVR_LOG_TYPE.MINOR_ANR_RECORD_START, 208, 243, NET_DVR_LOG_TYPE.MINOR_REMOTE_REB_RAID, 348, 417, 487, 557, 696, 835, SDKError.NET_DVR_ERR_WINDOW_SIZE_PLACE, 1114, 1253, 1393};

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class SyncFrameInfo {
        public static final int STREAM_TYPE_TYPE0 = 0;
        public static final int STREAM_TYPE_TYPE1 = 1;
        public static final int STREAM_TYPE_TYPE2 = 2;
        public static final int STREAM_TYPE_UNDEFINED = -1;
        public final int channelCount;
        public final int frameSize;
        public final String mimeType;
        public final int sampleCount;
        public final int sampleRate;
        public final int streamType;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
        public @interface StreamType {
        }

        private SyncFrameInfo(String mimeType, int streamType, int channelCount, int sampleRate, int frameSize, int sampleCount) {
            this.mimeType = mimeType;
            this.streamType = streamType;
            this.channelCount = channelCount;
            this.sampleRate = sampleRate;
            this.frameSize = frameSize;
            this.sampleCount = sampleCount;
        }
    }

    public static Format parseAc3AnnexFFormat(ParsableByteArray data, String trackId, String language, DrmInitData drmInitData) {
        int i = SAMPLE_RATE_BY_FSCOD[(data.readUnsignedByte() & 192) >> 6];
        int readUnsignedByte = data.readUnsignedByte();
        int i2 = CHANNEL_COUNT_BY_ACMOD[(readUnsignedByte & 56) >> 3];
        if ((readUnsignedByte & 4) != 0) {
            i2++;
        }
        return new Format.Builder().setId(trackId).setSampleMimeType(MimeTypes.AUDIO_AC3).setChannelCount(i2).setSampleRate(i).setDrmInitData(drmInitData).setLanguage(language).build();
    }

    public static Format parseEAc3AnnexFFormat(ParsableByteArray data, String trackId, String language, DrmInitData drmInitData) {
        data.skipBytes(2);
        int i = SAMPLE_RATE_BY_FSCOD[(data.readUnsignedByte() & 192) >> 6];
        int readUnsignedByte = data.readUnsignedByte();
        int i2 = CHANNEL_COUNT_BY_ACMOD[(readUnsignedByte & 14) >> 1];
        if ((readUnsignedByte & 1) != 0) {
            i2++;
        }
        if (((data.readUnsignedByte() & 30) >> 1) > 0 && (2 & data.readUnsignedByte()) != 0) {
            i2 += 2;
        }
        return new Format.Builder().setId(trackId).setSampleMimeType((data.bytesLeft() <= 0 || (data.readUnsignedByte() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC).setChannelCount(i2).setSampleRate(i).setDrmInitData(drmInitData).setLanguage(language).build();
    }

    public static SyncFrameInfo parseAc3SyncframeInfo(ParsableBitArray data) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int readBits;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int position = data.getPosition();
        data.skipBits(40);
        boolean z = data.readBits(5) > 10;
        data.setPosition(position);
        int i11 = -1;
        if (z) {
            data.skipBits(16);
            int readBits2 = data.readBits(2);
            if (readBits2 == 0) {
                i11 = 0;
            } else if (readBits2 == 1) {
                i11 = 1;
            } else if (readBits2 == 2) {
                i11 = 2;
            }
            data.skipBits(3);
            int readBits3 = (data.readBits(11) + 1) * 2;
            int readBits4 = data.readBits(2);
            if (readBits4 == 3) {
                i7 = SAMPLE_RATE_BY_FSCOD2[data.readBits(2)];
                readBits = 3;
                i6 = 6;
            } else {
                readBits = data.readBits(2);
                i6 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[readBits];
                i7 = SAMPLE_RATE_BY_FSCOD[readBits4];
            }
            int i12 = i6 * 256;
            int readBits5 = data.readBits(3);
            boolean readBit = data.readBit();
            int i13 = CHANNEL_COUNT_BY_ACMOD[readBits5] + (readBit ? 1 : 0);
            data.skipBits(10);
            if (data.readBit()) {
                data.skipBits(8);
            }
            if (readBits5 == 0) {
                data.skipBits(5);
                if (data.readBit()) {
                    data.skipBits(8);
                }
            }
            if (i11 == 1 && data.readBit()) {
                data.skipBits(16);
            }
            if (data.readBit()) {
                if (readBits5 > 2) {
                    data.skipBits(2);
                }
                if ((readBits5 & 1) == 0 || readBits5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    data.skipBits(6);
                }
                if ((readBits5 & 4) != 0) {
                    data.skipBits(i9);
                }
                if (readBit && data.readBit()) {
                    data.skipBits(5);
                }
                if (i11 == 0) {
                    if (data.readBit()) {
                        i10 = 6;
                        data.skipBits(6);
                    } else {
                        i10 = 6;
                    }
                    if (readBits5 == 0 && data.readBit()) {
                        data.skipBits(i10);
                    }
                    if (data.readBit()) {
                        data.skipBits(i10);
                    }
                    int readBits6 = data.readBits(2);
                    if (readBits6 == 1) {
                        data.skipBits(5);
                    } else if (readBits6 == 2) {
                        data.skipBits(12);
                    } else if (readBits6 == 3) {
                        int readBits7 = data.readBits(5);
                        if (data.readBit()) {
                            data.skipBits(5);
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                data.skipBits(4);
                            }
                            if (data.readBit()) {
                                if (data.readBit()) {
                                    data.skipBits(4);
                                }
                                if (data.readBit()) {
                                    data.skipBits(4);
                                }
                            }
                        }
                        if (data.readBit()) {
                            data.skipBits(5);
                            if (data.readBit()) {
                                data.skipBits(7);
                                if (data.readBit()) {
                                    data.skipBits(8);
                                }
                            }
                        }
                        data.skipBits((readBits7 + 2) * 8);
                        data.byteAlign();
                    }
                    if (readBits5 < 2) {
                        if (data.readBit()) {
                            data.skipBits(14);
                        }
                        if (readBits5 == 0 && data.readBit()) {
                            data.skipBits(14);
                        }
                    }
                    if (data.readBit()) {
                        if (readBits == 0) {
                            data.skipBits(5);
                        } else {
                            for (int i14 = 0; i14 < i6; i14++) {
                                if (data.readBit()) {
                                    data.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (data.readBit()) {
                data.skipBits(5);
                if (readBits5 == 2) {
                    data.skipBits(4);
                }
                if (readBits5 >= 6) {
                    data.skipBits(2);
                }
                if (data.readBit()) {
                    data.skipBits(8);
                }
                if (readBits5 == 0 && data.readBit()) {
                    data.skipBits(8);
                }
                if (readBits4 < 3) {
                    data.skipBit();
                }
            }
            if (i11 == 0 && readBits != 3) {
                data.skipBit();
            }
            if (i11 == 2 && (readBits == 3 || data.readBit())) {
                i8 = 6;
                data.skipBits(6);
            } else {
                i8 = 6;
            }
            str = (data.readBit() && data.readBits(i8) == 1 && data.readBits(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i4 = i11;
            i5 = i12;
            i = readBits3;
            i2 = i7;
            i3 = i13;
        } else {
            data.skipBits(32);
            int readBits8 = data.readBits(2);
            String str2 = readBits8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int ac3SyncframeSize = getAc3SyncframeSize(readBits8, data.readBits(6));
            data.skipBits(8);
            int readBits9 = data.readBits(3);
            if ((readBits9 & 1) != 0 && readBits9 != 1) {
                data.skipBits(2);
            }
            if ((readBits9 & 4) != 0) {
                data.skipBits(2);
            }
            if (readBits9 == 2) {
                data.skipBits(2);
            }
            int[] iArr = SAMPLE_RATE_BY_FSCOD;
            str = str2;
            i = ac3SyncframeSize;
            i2 = readBits8 < iArr.length ? iArr[readBits8] : -1;
            i3 = CHANNEL_COUNT_BY_ACMOD[readBits9] + (data.readBit() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new SyncFrameInfo(str, i4, i3, i2, i, i5);
    }

    public static int parseAc3SyncframeSize(byte[] data) {
        if (data.length < 6) {
            return -1;
        }
        if (((data[5] & 248) >> 3) > 10) {
            return (((data[3] & UnsignedBytes.MAX_VALUE) | ((data[2] & 7) << 8)) + 1) * 2;
        }
        return getAc3SyncframeSize((data[4] & 192) >> 6, data[4] & 63);
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer buffer) {
        if (((buffer.get(buffer.position() + 5) & 248) >> 3) > 10) {
            return BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[((buffer.get(buffer.position() + 4) & 192) >> 6) != 3 ? (buffer.get(buffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer buffer) {
        int position = buffer.position();
        int limit = buffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((Util.getBigEndianInt(buffer, i + 4) & (-2)) == -126718022) {
                return i - position;
            }
        }
        return -1;
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] syncframe) {
        if (syncframe[4] == -8 && syncframe[5] == 114 && syncframe[6] == 111 && (syncframe[7] & 254) == 186) {
            return 40 << ((syncframe[(syncframe[7] & UnsignedBytes.MAX_VALUE) == 187 ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer buffer, int offset) {
        return 40 << ((buffer.get((buffer.position() + offset) + ((buffer.get((buffer.position() + offset) + 7) & UnsignedBytes.MAX_VALUE) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int getAc3SyncframeSize(int fscod, int frmsizecod) {
        int i = frmsizecod / 2;
        if (fscod >= 0) {
            int[] iArr = SAMPLE_RATE_BY_FSCOD;
            if (fscod >= iArr.length || frmsizecod < 0) {
                return -1;
            }
            int[] iArr2 = SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;
            if (i >= iArr2.length) {
                return -1;
            }
            int i2 = iArr[fscod];
            if (i2 == 44100) {
                return (iArr2[i] + (frmsizecod % 2)) * 2;
            }
            int i3 = BITRATE_BY_HALF_FRMSIZECOD[i];
            return i2 == 32000 ? i3 * 6 : i3 * 4;
        }
        return -1;
    }

    private Ac3Util() {
    }
}
package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.hikvision.audio.AudioCodec;
import com.hikvision.audio.AudioCodecParam;
import com.hyphenate.util.ImageUtils;
import java.nio.ByteBuffer;

public final class Ac4Util {
    public static final int AC40_SYNCWORD = 44096;
    public static final int AC41_SYNCWORD = 44097;
    private static final int CHANNEL_COUNT_2 = 2;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    public static final int MAX_RATE_BYTES_PER_SECOND = 336000;
    private static final int[] SAMPLE_COUNT = {2002, 2000, 1920, 1601, 1600, 1001, 1000, ImageUtils.SCALE_IMAGE_HEIGHT, 800, 800, AudioCodec.G723_DEC_SIZE, 400, 400, 2048};
    public static final int SAMPLE_HEADER_SIZE = 7;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class SyncFrameInfo {
        public final int bitstreamVersion;
        public final int channelCount;
        public final int frameSize;
        public final int sampleCount;
        public final int sampleRate;

        private SyncFrameInfo(int bitstreamVersion, int channelCount, int sampleRate, int frameSize, int sampleCount) {
            this.bitstreamVersion = bitstreamVersion;
            this.channelCount = channelCount;
            this.sampleRate = sampleRate;
            this.frameSize = frameSize;
            this.sampleCount = sampleCount;
        }
    }

    public static Format parseAc4AnnexEFormat(ParsableByteArray data, String trackId, String language, DrmInitData drmInitData) {
        data.skipBytes(1);
        return new Format.Builder().setId(trackId).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(2).setSampleRate(((data.readUnsignedByte() & 32) >> 5) == 1 ? 48000 : AudioCodecParam.AudioSampleRate.AUDIO_SAMPLERATE_44K).setDrmInitData(drmInitData).setLanguage(language).build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0086, code lost:
        if (r10 != 11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
        if (r10 != 11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0090, code lost:
        if (r10 != 8) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SyncFrameInfo parseAc4SyncframeInfo(ParsableBitArray data) {
        int i;
        int i2;
        int readBits = data.readBits(16);
        int readBits2 = data.readBits(16);
        if (readBits2 == 65535) {
            readBits2 = data.readBits(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = readBits2 + i;
        if (readBits == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int readBits3 = data.readBits(2);
        if (readBits3 == 3) {
            readBits3 += readVariableBits(data, 2);
        }
        int i5 = readBits3;
        int readBits4 = data.readBits(10);
        if (data.readBit() && data.readBits(3) > 0) {
            data.skipBits(2);
        }
        int i6 = data.readBit() ? 48000 : AudioCodecParam.AudioSampleRate.AUDIO_SAMPLERATE_44K;
        int readBits5 = data.readBits(4);
        if (i6 == 44100 && readBits5 == 13) {
            i2 = SAMPLE_COUNT[readBits5];
        } else {
            if (i6 == 48000) {
                int[] iArr = SAMPLE_COUNT;
                if (readBits5 < iArr.length) {
                    int i7 = iArr[readBits5];
                    int i8 = readBits4 % 5;
                    if (i8 != 1) {
                        if (i8 == 2) {
                            if (readBits5 != 8) {
                            }
                            i7++;
                            i2 = i7;
                        } else if (i8 != 3) {
                            if (i8 == 4) {
                                if (readBits5 != 3) {
                                    if (readBits5 != 8) {
                                    }
                                }
                                i7++;
                            }
                            i2 = i7;
                        }
                    }
                    if (readBits5 != 3) {
                    }
                    i7++;
                    i2 = i7;
                }
            }
            i2 = 0;
        }
        return new SyncFrameInfo(i5, 2, i6, i4, i2);
    }

    public static int parseAc4SyncframeSize(byte[] data, int syncword) {
        int i = 7;
        if (data.length < 7) {
            return -1;
        }
        int i2 = ((data[2] & UnsignedBytes.MAX_VALUE) << 8) | (data[3] & UnsignedBytes.MAX_VALUE);
        if (i2 == 65535) {
            i2 = ((data[4] & UnsignedBytes.MAX_VALUE) << 16) | ((data[5] & UnsignedBytes.MAX_VALUE) << 8) | (data[6] & UnsignedBytes.MAX_VALUE);
        } else {
            i = 4;
        }
        if (syncword == 44097) {
            i += 2;
        }
        return i2 + i;
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer buffer) {
        byte[] bArr = new byte[16];
        int position = buffer.position();
        buffer.get(bArr);
        buffer.position(position);
        return parseAc4SyncframeInfo(new ParsableBitArray(bArr)).sampleCount;
    }

    public static void getAc4SampleHeader(int size, ParsableByteArray buffer) {
        buffer.reset(7);
        byte[] data = buffer.getData();
        data[0] = -84;
        data[1] = SignedBytes.MAX_POWER_OF_TWO;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((size >> 16) & 255);
        data[5] = (byte) ((size >> 8) & 255);
        data[6] = (byte) (size & 255);
    }

    private static int readVariableBits(ParsableBitArray data, int bitsPerRead) {
        int i = 0;
        while (true) {
            int readBits = i + data.readBits(bitsPerRead);
            if (!data.readBit()) {
                return readBits;
            }
            i = (readBits + 1) << bitsPerRead;
        }
    }

    private Ac4Util() {
    }
}
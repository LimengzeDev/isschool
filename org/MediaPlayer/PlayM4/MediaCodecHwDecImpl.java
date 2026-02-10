package org.MediaPlayer.PlayM4;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.nio.ByteBuffer;

public class MediaCodecHwDecImpl {
    private String TAG = "PlayerSDK";
    private MediaCodec mediaCodec = null;
    private MediaFormat mediaFormat = null;
    private ByteBuffer[] inputBuffers = null;
    private ByteBuffer[] outputBuffers = null;
    private MediaCodec.BufferInfo bufferInfo = null;
    private int outputBufferIndex = -1;
    private int inputBufferIndex = -1;
    private boolean bInit = false;
    private boolean bStart = false;

    public int Init(int i, int i2, int i3) {
        String str;
        if (i < 0 || i2 <= 0 || i3 <= 0) {
            return 32771;
        }
        if (i == 0) {
            Log.i(this.TAG, "Create H264 MediaCodec and MediaFormat");
            str = "video/avc";
        } else if (i == 1) {
            Log.i(this.TAG, "Create H265 MediaCodec and MediaFormat");
            str = "video/hevc";
        } else if (i == 2) {
            Log.i(this.TAG, "Create MPEG4 MediaCodec and MediaFormat");
            str = "video/mp4v-es";
        } else {
            Log.i(this.TAG, "other type is not support set mime null");
            str = "";
        }
        if (str.isEmpty()) {
            return Constants.MEDIACODEC_MIME_NOT_SUPPORT;
        }
        if (this.bInit) {
            return 32770;
        }
        try {
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
            this.mediaFormat = createVideoFormat;
            if (createVideoFormat == null) {
                return Constants.MEDIACODEC_CREATE_MEDIAFORMAT_FAIL;
            }
            try {
                MediaCodecInfo chooseCodec = chooseCodec(str);
                if (chooseCodec == null) {
                    return Constants.MEDIACODEC_CREATE_MEDIAFORMAT_FAIL;
                }
                String str2 = this.TAG;
                Log.e(str2, "Codec name: " + chooseCodec.getName());
                if (chooseCodec.getName().indexOf("OMX.SEC") != -1) {
                    String str3 = this.TAG;
                    Log.e(str3, "MEDIACODEC_TRY_CATCH_ERR Codec name:" + chooseCodec.getName() + "is invalid!");
                    return 32772;
                }
                MediaCodec createByCodecName = MediaCodec.createByCodecName(chooseCodec.getName());
                this.mediaCodec = createByCodecName;
                if (createByCodecName == null) {
                    return Constants.MEDIACODEC_CREATE_MEDIACODEC_FAIL;
                }
                this.bInit = true;
                return 0;
            } catch (Exception e) {
                String str4 = this.TAG;
                Log.e(str4, "MEDIACODEC_TRY_CATCH_ERR createDecoderByType mime: " + str);
                e.printStackTrace();
                return 32772;
            }
        } catch (Exception e2) {
            String str5 = this.TAG;
            Log.e(str5, "MEDIACODEC_TRY_CATCH_ERR createVideoFormat mime=" + str + "width*height=" + i2 + FileSelectorUtil.FILE_SELECT_TYPE_ALL + i3);
            e2.printStackTrace();
            return 32772;
        }
    }

    private MediaCodecInfo chooseCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public int Start(Surface surface) {
        MediaCodec mediaCodec;
        if (this.bInit && !this.bStart) {
            MediaFormat mediaFormat = this.mediaFormat;
            if (mediaFormat == null || (mediaCodec = this.mediaCodec) == null) {
                return 32769;
            }
            try {
                mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
                this.mediaCodec.start();
                this.inputBuffers = this.mediaCodec.getInputBuffers();
                ByteBuffer[] outputBuffers = this.mediaCodec.getOutputBuffers();
                this.outputBuffers = outputBuffers;
                if (this.inputBuffers == null || outputBuffers == null) {
                    return Constants.MEDIACODEC_BYTEBUFFER_NULL;
                }
                this.bStart = true;
                return 0;
            } catch (Exception e) {
                Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR start");
                e.printStackTrace();
                return 32772;
            }
        }
        return 32770;
    }

    public int PushDataIntoCodec(byte[] bArr, int i, int i2, int i3) {
        if (this.bStart) {
            if (bArr == null || i == 0) {
                return 32771;
            }
            try {
                int dequeueInputBuffer = this.mediaCodec.dequeueInputBuffer(i3);
                this.inputBufferIndex = dequeueInputBuffer;
                if (dequeueInputBuffer < 0) {
                    return Constants.MEDIACODEC_INPUTBUFFER_INDEX_INVALID;
                }
                ByteBuffer byteBuffer = this.inputBuffers[dequeueInputBuffer];
                byteBuffer.clear();
                byteBuffer.put(bArr, 0, i);
                try {
                    this.mediaCodec.queueInputBuffer(this.inputBufferIndex, 0, i, i2, 0);
                    return 0;
                } catch (Exception e) {
                    Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR queueInputBuffer");
                    e.printStackTrace();
                    return 32772;
                }
            } catch (Exception e2) {
                Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR dequeueInputBuffer");
                e2.printStackTrace();
                return 32772;
            }
        }
        return 32770;
    }

    public int OutputDataFromCodec(TimeStruct timeStruct) {
        if (this.bStart) {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            this.bufferInfo = bufferInfo;
            try {
                int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                this.outputBufferIndex = dequeueOutputBuffer;
                if (dequeueOutputBuffer >= 0) {
                    timeStruct.value = this.bufferInfo.presentationTimeUs;
                    timeStruct.size = this.bufferInfo.size;
                    return 0;
                } else if (-3 == dequeueOutputBuffer) {
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    return Constants.MEDIACODEC_OUTPUT_BUFFERS_CHANGED;
                } else if (-2 != dequeueOutputBuffer) {
                    return -1 == dequeueOutputBuffer ? Constants.MEDIACODEC_TRY_AGAIN_LATER : Constants.MEDIACODEC_OUTPUTBUFFER_INDEX_INVALID;
                } else {
                    MediaFormat outputFormat = this.mediaCodec.getOutputFormat();
                    String str = this.TAG;
                    Log.e(str, "Output format changed: " + outputFormat);
                    return Constants.MEDIACODEC_OUTPUT_FORMAT_CHANGED;
                }
            } catch (Exception e) {
                Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR dequeueOutputBuffer");
                e.printStackTrace();
                return 32772;
            }
        }
        return 32770;
    }

    public int OutputDataRender() {
        if (this.bStart) {
            int i = this.outputBufferIndex;
            if (i < 0) {
                return Constants.MEDIACODEC_OUTPUTBUFFER_INDEX_INVALID;
            }
            try {
                this.mediaCodec.releaseOutputBuffer(i, true);
                return 0;
            } catch (Exception e) {
                Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR releaseOutputBuffer");
                e.printStackTrace();
                return 32772;
            }
        }
        return 32770;
    }

    public int Stop() {
        if (this.bStart) {
            try {
                this.mediaCodec.stop();
                this.mediaCodec.release();
                this.mediaCodec = null;
                this.bInit = false;
                this.bStart = false;
                Log.i(this.TAG, "stop");
                return 0;
            } catch (Exception e) {
                Log.e(this.TAG, "MEDIACODEC_TRY_CATCH_ERR stop");
                e.printStackTrace();
                return 32772;
            }
        }
        return 32770;
    }
}
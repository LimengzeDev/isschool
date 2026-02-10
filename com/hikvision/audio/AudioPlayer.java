package com.hikvision.audio;

import android.media.AudioTrack;
import android.media.audiofx.LoudnessEnhancer;
import android.media.audiofx.Visualizer;
import android.os.Build;
import android.util.Log;
import com.hikvision.audio.AudioEngineCallBack;
import com.hikvision.audio.AudioEngineParam;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
public class AudioPlayer implements Visualizer.OnDataCaptureListener {
    public static final int PLAYSTATE_PLAYING = 3;
    private AudioCodec mAudioCodec;
    private final String TAG = "AudioPlayer";
    private AudioTrack mAudioPlayer = null;
    private AudioEngineCallBack.PlayDataCallBack mDataCallBack = null;
    private byte[] mDecOutBuffer = null;
    private byte[] mDataBuffer = null;
    private byte[] mDecInBuffer = null;
    private byte[] mDemuxOutBuffer = null;
    private final int CHANNEL_CONFIG = 2;
    private final int AUDIO_FORMAT = 2;
    private final int ADTS_LENGTH = 7;
    private int mAudioType = 1;
    private int mSampleRateInHz = 8000;
    private int mBitRate = 48000;
    private int mDataBufferSize = 8000;
    private int mDecInBufferSize = 320;
    private int mDataBufferOffset = 0;
    private int mDataTotal = 0;
    private int mDecOutSize = 8000;
    private int mPlayBufferSize = 0;
    private boolean mbRTPType = false;
    private int mAECTYpe = 0;
    private int mIntercomType = 1;
    private boolean mbDebug = false;
    private String msAddr = "/sdcard/";
    private FileOutputStream fos1 = null;
    private FileOutputStream fos2 = null;
    private FileOutputStream wrongdata = null;
    private boolean mbLoudnessEnhancer = false;
    LoudnessEnhancer mloudnessEnhancer = null;
    private final int LOUNDNESS_ENHANCER_VALUE = 8000;
    private final int ANDROID_API_19 = 19;
    private int mCurAPIVersion = Build.VERSION.SDK_INT;
    private boolean mbVisualizer = false;
    private Visualizer mVisualizer = null;
    private AudioEngineParam.VISUALIZER_CALLBACK_TYPE mVisualizerCallbackType = AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_FFT_DATA;
    private AudioEngineCallBack.VisualizerDataCallBack mVisualizerDataCallBack = null;
    private AUDIO_PLAYER_STATUS mPlayState = AUDIO_PLAYER_STATUS.PLAY_STATUS_RELEASE;
    private int mMaxMixChannelNum = 0;
    private int mMaxMixSamplerate = 0;
    private boolean mbSetSamplerate = false;
    private final int MAX_AMER_COUNT = 4;
    private AudioEngineCallBack.MixDataCallBack mMixDataCallBack = null;
    private int[] mMixSamplerate = new int[4];
    private AUDIO_PLAYER_STATUS mMixState = AUDIO_PLAYER_STATUS.MIX_STATUS_RELEASE;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    private enum AUDIO_PLAYER_STATUS {
        PLAY_STATUS_START,
        PLAY_STATUS_STOP,
        PLAY_STATUS_RELEASE,
        MIX_STATUS_START,
        MIX_STATUS_STOP,
        MIX_STATUS_RELEASE
    }

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public void onWaveFormDataCapture(Visualizer visualizer, byte[] bArr, int i) {
        if (this.mVisualizerCallbackType == AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_WAVEFORM_DATA) {
            long j = 0;
            for (byte b : bArr) {
                j = (long) (j + Math.pow(b, 2.0d));
            }
            double log10 = Math.log10(j / bArr.length) * 10.0d;
            AudioEngineCallBack.VisualizerDataCallBack visualizerDataCallBack = this.mVisualizerDataCallBack;
            if (visualizerDataCallBack != null) {
                visualizerDataCallBack.onVisualizerDataCallBack(AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_WAVEFORM_DATA, (long) log10);
            }
        }
    }

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public void onFftDataCapture(Visualizer visualizer, byte[] bArr, int i) {
        if (this.mVisualizerCallbackType == AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_FFT_DATA) {
            int length = bArr.length / 2;
            float[] fArr = new float[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = i3 * 2;
                fArr[i3] = (float) Math.hypot(bArr[i4], bArr[i4 + 1]);
                if (fArr[i2] < fArr[i3]) {
                    i2 = i3;
                }
            }
            long length2 = (i2 * i) / bArr.length;
            AudioEngineCallBack.VisualizerDataCallBack visualizerDataCallBack = this.mVisualizerDataCallBack;
            if (visualizerDataCallBack != null) {
                visualizerDataCallBack.onVisualizerDataCallBack(AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_FFT_DATA, length2);
            }
        }
    }

    public AudioPlayer(AudioCodec audioCodec) {
        this.mAudioCodec = null;
        this.mAudioCodec = audioCodec;
    }

    public synchronized int startPlay(int i) {
        boolean z;
        boolean z2;
        if (this.mPlayState == AUDIO_PLAYER_STATUS.PLAY_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (this.mPlayState == AUDIO_PLAYER_STATUS.PLAY_STATUS_RELEASE) {
            if (this.mMixState != AUDIO_PLAYER_STATUS.MIX_STATUS_START) {
                initAudioFormat(i);
                int openAudioDecoder = this.mAudioCodec.openAudioDecoder(i);
                if (openAudioDecoder != 0) {
                    return openAudioDecoder;
                }
                this.mDecInBuffer = new byte[this.mDecInBufferSize];
                this.mDecOutBuffer = new byte[this.mDecOutSize];
                this.mDataBuffer = new byte[this.mDataBufferSize];
                this.mDemuxOutBuffer = new byte[10240];
            }
            this.mPlayBufferSize = AudioTrack.getMinBufferSize(this.mSampleRateInHz, 2, 2);
            try {
                int i2 = this.mIntercomType;
                if (i2 == 1) {
                    if (this.mAECTYpe == 0) {
                        int sessionID = AudioRecoder.getSessionID();
                        if (sessionID == -1) {
                            this.mAudioPlayer = new AudioTrack(3, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1);
                            Log.e("AudioPlayer", "Session id illegal");
                        } else {
                            this.mAudioPlayer = new AudioTrack(3, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1, sessionID);
                            Log.e("AudioPlayer", "IntercomType new AT with STREAM_VOICE_CALL with FULL_DUPLEX mode");
                        }
                    } else {
                        this.mAudioPlayer = new AudioTrack(3, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1);
                        Log.e("AudioPlayer", "IntercomType new AT with STREAM_MUSIC with FULL_DUPLEX mode");
                    }
                } else if (i2 == 0) {
                    this.mAudioPlayer = new AudioTrack(3, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1);
                    Log.e("AudioPlayer", "IntercomType new AT with STREAM_MUSIC with HALF_DUPLEX mode");
                } else {
                    Log.e("AudioPlayer", "IntercomType err happen");
                    return Integer.MIN_VALUE;
                }
                this.mAudioPlayer.setStereoVolume(1.0f, 1.0f);
            } catch (IllegalArgumentException e) {
                Log.i("AudioPlayer", "new AudioTrack exception: " + e.toString());
                return Integer.MIN_VALUE;
            }
        }
        try {
            this.mAudioPlayer.play();
            if (this.mbLoudnessEnhancer && this.mAECTYpe == 0 && this.mloudnessEnhancer == null) {
                LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(this.mAudioPlayer.getAudioSessionId());
                this.mloudnessEnhancer = loudnessEnhancer;
                loudnessEnhancer.setEnabled(true);
                this.mloudnessEnhancer.setTargetGain(8000);
            }
            if (this.mbVisualizer && this.mVisualizer == null) {
                Visualizer visualizer = new Visualizer(this.mAudioPlayer.getAudioSessionId());
                this.mVisualizer = visualizer;
                visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[1]);
                if (this.mVisualizerCallbackType == AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_FFT_DATA) {
                    z = false;
                    z2 = true;
                } else {
                    z = true;
                    z2 = false;
                }
                this.mVisualizer.setDataCaptureListener(this, Visualizer.getMaxCaptureRate() / 2, z, z2);
                this.mVisualizer.setEnabled(true);
            }
            this.mPlayState = AUDIO_PLAYER_STATUS.PLAY_STATUS_START;
            return 0;
        } catch (IllegalStateException e2) {
            Log.i("AudioPlayer", "AudioTrack play exception: " + e2.toString());
            this.mAudioPlayer = null;
            return ErrorCode.AUDIOCOM_E_WAVEPLAY;
        }
    }

    public synchronized int changeSpeaker(int i) {
        if (this.mPlayState != AUDIO_PLAYER_STATUS.PLAY_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        try {
            if (i == 0) {
                this.mAudioPlayer = new AudioTrack(0, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1);
            } else if (i != 1) {
                return ErrorCode.AUDIOCOM_E_PARA;
            } else {
                this.mAudioPlayer = new AudioTrack(3, this.mSampleRateInHz, 2, 2, this.mPlayBufferSize, 1);
            }
            try {
                this.mAudioPlayer.play();
                return 0;
            } catch (IllegalStateException e) {
                Log.i("AudioPlayer", "AudioTrack play exception: " + e.toString());
                this.mAudioPlayer = null;
                return ErrorCode.AUDIOCOM_E_WAVEPLAY;
            }
        } catch (IllegalArgumentException e2) {
            Log.i("AudioPlayer", "new AudioTrack exception: " + e2.toString());
            return Integer.MIN_VALUE;
        }
    }

    public synchronized int stopPlay() {
        Visualizer visualizer;
        if (this.mPlayState != AUDIO_PLAYER_STATUS.PLAY_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        AudioTrack audioTrack = this.mAudioPlayer;
        if (audioTrack != null) {
            audioTrack.pause();
            this.mAudioPlayer.flush();
        }
        AudioCodec audioCodec = this.mAudioCodec;
        if (audioCodec != null) {
            audioCodec.closeAudioDecoder();
        }
        if (this.mbVisualizer && (visualizer = this.mVisualizer) != null) {
            visualizer.setEnabled(false);
            this.mVisualizer.release();
            this.mVisualizer = null;
        }
        this.mDataBufferOffset = 0;
        this.mPlayState = AUDIO_PLAYER_STATUS.PLAY_STATUS_STOP;
        return 0;
    }

    public synchronized int closePlay() {
        Visualizer visualizer;
        LoudnessEnhancer loudnessEnhancer;
        if (this.mPlayState == AUDIO_PLAYER_STATUS.PLAY_STATUS_RELEASE) {
            return 0;
        }
        AudioTrack audioTrack = this.mAudioPlayer;
        if (audioTrack != null) {
            audioTrack.flush();
            this.mAudioPlayer.stop();
            this.mAudioPlayer.release();
            this.mAudioPlayer = null;
        }
        if (this.mbDebug) {
            try {
                FileOutputStream fileOutputStream = this.fos1;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                    this.fos1 = null;
                }
                FileOutputStream fileOutputStream2 = this.fos2;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    this.fos2 = null;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.mDataCallBack = null;
        this.mDecOutBuffer = null;
        this.mDecInBuffer = null;
        this.mDataBuffer = null;
        this.mDataBufferOffset = 0;
        this.mDemuxOutBuffer = null;
        if (!this.mbLoudnessEnhancer && (loudnessEnhancer = this.mloudnessEnhancer) != null) {
            loudnessEnhancer.setEnabled(false);
            this.mloudnessEnhancer.release();
            this.mloudnessEnhancer = null;
        }
        if (this.mbVisualizer && (visualizer = this.mVisualizer) != null) {
            visualizer.setEnabled(false);
            this.mVisualizer.release();
            this.mVisualizer = null;
        }
        this.mPlayState = AUDIO_PLAYER_STATUS.PLAY_STATUS_RELEASE;
        this.mAECTYpe = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x014d, code lost:
        return com.hikvision.audio.ErrorCode.AUDIOCOM_E_ERRORDATA;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int inputData(byte[] bArr, int i, boolean z) {
        if (this.mPlayState != AUDIO_PLAYER_STATUS.PLAY_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (i <= 0 || bArr == null) {
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        if (this.mDecInBuffer != null && this.mDecOutBuffer != null && this.mDataBuffer != null && this.mDemuxOutBuffer != null) {
            if (this.mbDebug) {
                try {
                    if (this.fos1 == null) {
                        this.fos1 = new FileOutputStream(this.msAddr + "AudioEngine_InputData.data");
                    }
                    FileOutputStream fileOutputStream = this.fos1;
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            int i2 = this.mDataBufferOffset;
            int i3 = i2 + i;
            byte[] bArr2 = this.mDataBuffer;
            if (i3 > bArr2.length) {
                return ErrorCode.AUDIOCOM_E_OVERFLOW;
            }
            if (this.mbRTPType) {
                i = this.mAudioCodec.demuxAudioData(bArr, i, this.mDemuxOutBuffer);
                System.arraycopy(this.mDemuxOutBuffer, 0, this.mDataBuffer, this.mDataBufferOffset, i);
            } else {
                System.arraycopy(bArr, 0, bArr2, i2, i);
            }
            int i4 = this.mDataBufferOffset + i;
            this.mDataBufferOffset = i4;
            this.mDataTotal = i4;
            int i5 = this.mAudioType;
            if (i5 == 6) {
                int i6 = 0;
                while (true) {
                    if (this.mDataBufferOffset < 7) {
                        break;
                    }
                    int i7 = i6;
                    while (i7 < this.mDataTotal - 2) {
                        byte[] bArr3 = this.mDataBuffer;
                        if (bArr3[i7] == -1) {
                            int i8 = i7 + 1;
                            if (bArr3[i8] == -7 || bArr3[i8] == -15) {
                                break;
                            }
                        }
                        i7++;
                    }
                    int i9 = this.mDataBufferOffset;
                    if (i7 == i9 - 2) {
                        this.mDataBufferOffset = 0;
                        break;
                    }
                    int i10 = (i9 + i6) - i7;
                    this.mDataBufferOffset = i10;
                    byte[] bArr4 = this.mDataBuffer;
                    int i11 = ((bArr4[i7 + 3] & 3) << 11) | (bArr4[i7 + 4] << 3) | ((bArr4[i7 + 5] & 224) >> 5);
                    if (i11 < 7 || i11 > this.mDecInBufferSize) {
                        break;
                    } else if (i11 > i10) {
                        i6 = i7;
                        break;
                    } else {
                        System.arraycopy(bArr4, i7, this.mDecInBuffer, 0, i11);
                        int decodeAudioData = this.mAudioCodec.decodeAudioData(this.mDecInBuffer, i11, this.mDecOutBuffer, false);
                        if (decodeAudioData < 0) {
                            this.mDataBufferOffset = 0;
                            return ErrorCode.AUDIOCOM_E_DECODEFAIL;
                        }
                        if (this.mbDebug) {
                            try {
                                if (this.fos2 == null) {
                                    this.fos2 = new FileOutputStream(this.msAddr + "AudioEngine_Audiotrack.pcm");
                                }
                                FileOutputStream fileOutputStream2 = this.fos2;
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.write(this.mDecOutBuffer, 0, decodeAudioData);
                                }
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        AudioEngineCallBack.PlayDataCallBack playDataCallBack = this.mDataCallBack;
                        if (playDataCallBack != null && decodeAudioData > 0) {
                            playDataCallBack.onPlayDataCallBack(this.mDecOutBuffer, decodeAudioData);
                        }
                        AudioTrack audioTrack = this.mAudioPlayer;
                        if (audioTrack == null) {
                            return ErrorCode.AUDIOCOM_E_PARA;
                        }
                        audioTrack.write(this.mDecOutBuffer, 0, decodeAudioData);
                        i6 = i7 + i11;
                        this.mDataBufferOffset -= i11;
                    }
                }
                byte[] bArr5 = this.mDataBuffer;
                System.arraycopy(bArr5, i6, bArr5, 0, this.mDataBufferOffset);
                return 0;
            } else if (i5 == 0) {
                if (i > 8000) {
                    return ErrorCode.AUDIOCOM_E_OVERFLOW;
                }
                if (z) {
                    this.mAudioCodec.decodeAudioData(this.mDataBuffer, i, this.mDecOutBuffer, true);
                    int i12 = this.mDataBufferOffset - i;
                    this.mDataBufferOffset = i12;
                    byte[] bArr6 = this.mDataBuffer;
                    System.arraycopy(bArr6, i, bArr6, 0, i12);
                } else {
                    int decodeAudioData2 = this.mAudioCodec.decodeAudioData(this.mDataBuffer, i, this.mDecOutBuffer, true);
                    if (decodeAudioData2 < 0) {
                        this.mDataBufferOffset = 0;
                        return ErrorCode.AUDIOCOM_E_DECODEFAIL;
                    }
                    if (this.mbDebug) {
                        try {
                            if (this.fos2 == null) {
                                this.fos2 = new FileOutputStream(this.msAddr + "AudioEngine_Audiotrack.pcm");
                            }
                            FileOutputStream fileOutputStream3 = this.fos2;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.write(this.mDecOutBuffer, 0, decodeAudioData2);
                            }
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    int write = this.mAudioPlayer.write(this.mDecOutBuffer, 0, decodeAudioData2);
                    if (write < 0) {
                        this.mDataBufferOffset = 0;
                        return ErrorCode.AUDIOCOM_E_DECODEFAIL;
                    }
                    int i13 = this.mDataBufferOffset - write;
                    this.mDataBufferOffset = i13;
                    byte[] bArr7 = this.mDataBuffer;
                    System.arraycopy(bArr7, write, bArr7, 0, i13);
                    AudioEngineCallBack.PlayDataCallBack playDataCallBack2 = this.mDataCallBack;
                    if (playDataCallBack2 != null) {
                        playDataCallBack2.onPlayDataCallBack(this.mDecOutBuffer, decodeAudioData2);
                    }
                }
                return 0;
            } else {
                if (i5 != 5 && i5 != 9 && i5 != 10 && i5 != 11) {
                    int i14 = i4 / this.mDecInBufferSize;
                    for (int i15 = 0; i15 < i14; i15++) {
                        byte[] bArr8 = this.mDataBuffer;
                        int i16 = this.mDecInBufferSize;
                        System.arraycopy(bArr8, i15 * i16, this.mDecInBuffer, 0, i16);
                        int decodeAudioData3 = this.mAudioCodec.decodeAudioData(this.mDecInBuffer, this.mDecInBufferSize, this.mDecOutBuffer, false);
                        if (decodeAudioData3 < 0) {
                            this.mDataBufferOffset = 0;
                            return ErrorCode.AUDIOCOM_E_DECODEFAIL;
                        }
                        if (this.mbDebug) {
                            try {
                                if (this.fos2 == null) {
                                    this.fos2 = new FileOutputStream(this.msAddr + "AudioEngine_Audiotrack.pcm");
                                }
                                FileOutputStream fileOutputStream4 = this.fos2;
                                if (fileOutputStream4 != null) {
                                    fileOutputStream4.write(this.mDecOutBuffer, 0, decodeAudioData3);
                                }
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        AudioEngineCallBack.PlayDataCallBack playDataCallBack3 = this.mDataCallBack;
                        if (playDataCallBack3 != null) {
                            playDataCallBack3.onPlayDataCallBack(this.mDecOutBuffer, decodeAudioData3);
                        }
                        this.mAudioPlayer.write(this.mDecOutBuffer, 0, decodeAudioData3);
                        this.mDataBufferOffset -= this.mDecInBufferSize;
                    }
                    int i17 = i14 * this.mDecInBufferSize;
                    byte[] bArr9 = this.mDataBuffer;
                    System.arraycopy(bArr9, i17, bArr9, 0, this.mDataBufferOffset);
                    return 0;
                }
                int decodeAudioData4 = this.mAudioCodec.decodeAudioData(this.mDataBuffer, i, this.mDecOutBuffer, false);
                if (decodeAudioData4 < 0) {
                    this.mDataBufferOffset = 0;
                    return ErrorCode.AUDIOCOM_E_DECODEFAIL;
                }
                if (this.mbDebug) {
                    try {
                        if (this.fos2 == null) {
                            this.fos2 = new FileOutputStream(this.msAddr + "AudioEngine_Audiotrack.pcm");
                        }
                        FileOutputStream fileOutputStream5 = this.fos2;
                        if (fileOutputStream5 != null) {
                            fileOutputStream5.write(this.mDecOutBuffer, 0, decodeAudioData4);
                        }
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                AudioEngineCallBack.PlayDataCallBack playDataCallBack4 = this.mDataCallBack;
                if (playDataCallBack4 != null) {
                    playDataCallBack4.onPlayDataCallBack(this.mDecOutBuffer, decodeAudioData4);
                }
                this.mAudioPlayer.write(this.mDecOutBuffer, 0, decodeAudioData4);
                int i18 = this.mDataBufferOffset - i;
                this.mDataBufferOffset = i18;
                byte[] bArr10 = this.mDataBuffer;
                System.arraycopy(bArr10, i, bArr10, 0, i18);
                return 0;
            }
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public void setAudioPlayParam(AudioCodecParam audioCodecParam) {
        this.mSampleRateInHz = audioCodecParam.nSampleRate;
        this.mBitRate = audioCodecParam.nBitRate;
        this.mbSetSamplerate = true;
    }

    protected boolean initAudioFormat(int i) {
        this.mAudioType = i;
        if (2 == i || 1 == i) {
            this.mDecInBufferSize = 160;
            this.mDecOutSize = 320;
        } else if (3 == i) {
            int i2 = this.mBitRate;
            if (i2 == 16000) {
                this.mDecInBufferSize = 80;
            } else if (i2 == 24000) {
                this.mDecInBufferSize = 120;
            } else if (i2 != 32000) {
                return false;
            } else {
                this.mDecInBufferSize = 160;
            }
            this.mDecOutSize = AudioCodec.G722_DEC_SIZE;
        } else if (7 == i) {
            this.mDecInBufferSize = 20;
            this.mDecOutSize = AudioCodec.G723_DEC_SIZE;
        } else if (4 == i) {
            this.mDecInBufferSize = 80;
            this.mDecOutSize = 640;
        } else if (8 == i) {
            this.mDecInBufferSize = 10;
            this.mDecOutSize = 160;
        } else if (6 == i) {
            this.mDecInBufferSize = 4096;
            this.mDecOutSize = 8192;
            this.mDataBufferSize = 102400;
        } else if (5 == i) {
            this.mDecInBufferSize = 144;
            this.mDecOutSize = AudioCodec.MPEG2_DEC_SIZE;
            this.mDataBufferSize = 115200;
        } else if (9 == i) {
            this.mDecInBufferSize = 2048;
            this.mDecOutSize = 2048;
            this.mDataBufferSize = 102400;
        } else if (10 == i) {
            this.mDecInBufferSize = 2048;
            this.mDecOutSize = 4096;
            this.mDataBufferSize = 102400;
        } else if (12 == i) {
            int i3 = this.mBitRate;
            if (i3 == 48000) {
                this.mDecInBufferSize = 120;
            } else if (i3 == 56000) {
                this.mDecInBufferSize = NET_DVR_LOG_TYPE.MINOR_REMOTE_IPC_SET;
            } else if (i3 != 64000) {
                return false;
            } else {
                this.mDecInBufferSize = 160;
            }
            this.mDecOutSize = AudioCodec.G722_DEC_SIZE;
        } else if (11 != i) {
            return false;
        } else {
            this.mDecInBufferSize = 2048;
            this.mDecOutSize = 30720;
            this.mDataBufferSize = 102400;
        }
        return true;
    }

    public synchronized void setAudioDataCallBack(AudioEngineCallBack.PlayDataCallBack playDataCallBack) {
        this.mDataCallBack = playDataCallBack;
    }

    public synchronized void setErrorInfoCallBack(AudioEngineCallBack.ErrorInfoCallBack errorInfoCallBack) {
    }

    public synchronized void setMixDataCallBack(AudioEngineCallBack.MixDataCallBack mixDataCallBack) {
        this.mMixDataCallBack = mixDataCallBack;
    }

    public void setRTPType(boolean z) {
        this.mbRTPType = z;
    }

    public int setAECType(int i) {
        if (this.mPlayState == AUDIO_PLAYER_STATUS.PLAY_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        this.mAECTYpe = i;
        return 0;
    }

    public int setIntercomType(int i) {
        this.mIntercomType = i;
        Log.e("AudioPlayer", "AudioPlay setIntercomType nType:%d" + i);
        return 0;
    }

    public void setWriteFile(boolean z) {
        this.mbDebug = z;
    }

    public void setWriteFileEx(boolean z, String str) {
        this.mbDebug = z;
        this.msAddr = str;
    }

    public synchronized int setLoudnessEnhancer(boolean z) {
        if (Build.VERSION.SDK_INT < 19) {
            return ErrorCode.AUDIOCOM_E_MIN_API;
        }
        if (this.mAECTYpe == 1) {
            return ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        if (this.mbLoudnessEnhancer == z) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (z) {
            if (this.mAudioPlayer != null && this.mloudnessEnhancer == null) {
                LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(this.mAudioPlayer.getAudioSessionId());
                this.mloudnessEnhancer = loudnessEnhancer;
                loudnessEnhancer.setEnabled(true);
                this.mloudnessEnhancer.setTargetGain(8000);
            }
        } else {
            LoudnessEnhancer loudnessEnhancer2 = this.mloudnessEnhancer;
            if (loudnessEnhancer2 != null) {
                loudnessEnhancer2.setEnabled(false);
                this.mloudnessEnhancer.release();
                this.mloudnessEnhancer = null;
            }
        }
        this.mbLoudnessEnhancer = z;
        return 0;
    }

    public synchronized int SetVisualizer(boolean z, AudioEngineParam.VISUALIZER_CALLBACK_TYPE visualizer_callback_type, AudioEngineCallBack.VisualizerDataCallBack visualizerDataCallBack) {
        boolean z2;
        boolean z3;
        if (this.mbVisualizer == z) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (z) {
            if (this.mAudioPlayer != null && this.mVisualizer == null) {
                Visualizer visualizer = new Visualizer(this.mAudioPlayer.getAudioSessionId());
                this.mVisualizer = visualizer;
                visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[1] / 4);
                if (visualizer_callback_type == AudioEngineParam.VISUALIZER_CALLBACK_TYPE.VISUALIZER_CALLBACK_FFT_DATA) {
                    z2 = false;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                this.mVisualizer.setDataCaptureListener(this, Visualizer.getMaxCaptureRate() / 2, z2, z3);
                this.mVisualizer.setEnabled(true);
                int samplingRate = this.mVisualizer.getSamplingRate();
                int captureSize = this.mVisualizer.getCaptureSize();
                int maxCaptureRate = Visualizer.getMaxCaptureRate();
                int[] captureSizeRange = Visualizer.getCaptureSizeRange();
                for (int i = 0; i < captureSizeRange.length; i++) {
                    Log.e("AudioPlayer", "SetVisualizer nCaptureSizeRange[" + i + "]=" + captureSizeRange[i] + ",nSampleRate:" + samplingRate + ",nCaptureSize" + captureSize + ",nCaptureRate:" + maxCaptureRate);
                }
            }
        } else {
            Visualizer visualizer2 = this.mVisualizer;
            if (visualizer2 != null) {
                visualizer2.setEnabled(false);
                this.mVisualizer.release();
                this.mVisualizer = null;
            }
        }
        this.mbVisualizer = z;
        this.mVisualizerCallbackType = visualizer_callback_type;
        this.mVisualizerDataCallBack = visualizerDataCallBack;
        return 0;
    }

    public int setMaxMixChannelNum(int i) {
        if (i <= 1 || i > 4) {
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        this.mMaxMixChannelNum = i;
        return 0;
    }

    public int setMixSampleRate(AudioCodecParam audioCodecParam, int i) {
        if (i >= this.mMaxMixChannelNum || i < 0) {
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        this.mMixSamplerate[i] = audioCodecParam.nSampleRate;
        if (audioCodecParam.nSampleRate > this.mMaxMixSamplerate) {
            this.mMaxMixSamplerate = audioCodecParam.nSampleRate;
            return 0;
        }
        return 0;
    }

    public int inputMixChannelData(int i, byte[] bArr, int i2, boolean z) {
        AudioCodec audioCodec;
        int inputMixChannelData;
        if (this.mMixState != AUDIO_PLAYER_STATUS.MIX_STATUS_START || (audioCodec = this.mAudioCodec) == null) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (i2 <= 0 || bArr == null) {
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        if (z && (inputMixChannelData = audioCodec.inputMixChannelData(i, bArr, i2, z)) != 0) {
            return inputMixChannelData;
        }
        return 0;
    }

    public void putAmerDataToPlay(byte[] bArr, int i) {
        if (bArr == null || i < 0) {
            return;
        }
        AudioEngineCallBack.MixDataCallBack mixDataCallBack = this.mMixDataCallBack;
        if (mixDataCallBack != null) {
            mixDataCallBack.onMixDataCallBack(bArr, i);
        }
        if (this.mAudioPlayer != null) {
            try {
                if (this.wrongdata == null) {
                    this.wrongdata = new FileOutputStream("/sdcard/audiotrack.pcm");
                }
                FileOutputStream fileOutputStream = this.wrongdata;
                if (fileOutputStream != null) {
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (this.mAudioPlayer.getPlayState() != 3) {
                this.mAudioPlayer.play();
            }
            this.mAudioPlayer.write(bArr, 0, i);
        }
    }

    public int startMix() {
        if (this.mAudioCodec == null || this.mMixState == AUDIO_PLAYER_STATUS.MIX_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        if (!this.mbSetSamplerate) {
            this.mSampleRateInHz = this.mMaxMixSamplerate;
        }
        int startMix = this.mAudioCodec.startMix(this.mSampleRateInHz, this);
        if (startMix != 0) {
            return startMix;
        }
        this.mMixState = AUDIO_PLAYER_STATUS.MIX_STATUS_START;
        return 0;
    }

    public synchronized int stopMix() {
        if (this.mMixState != AUDIO_PLAYER_STATUS.MIX_STATUS_START) {
            return ErrorCode.AUDIOCOM_E_CALLORDER;
        }
        AudioTrack audioTrack = this.mAudioPlayer;
        if (audioTrack != null) {
            audioTrack.pause();
            this.mAudioPlayer.flush();
        }
        AudioCodec audioCodec = this.mAudioCodec;
        if (audioCodec != null) {
            audioCodec.stopMix();
        }
        this.mMixState = AUDIO_PLAYER_STATUS.MIX_STATUS_STOP;
        return 0;
    }
}
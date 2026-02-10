package com.hikvision.audio;

import android.media.AudioManager;
import android.util.Log;
import com.hikvision.audio.AudioCodecParam;
import com.hikvision.audio.AudioEngineCallBack;
import com.hikvision.audio.AudioEngineParam;

public class AudioEngine {
    public static final String TAG = "AudioEngine";
    private static String tag = "以下是不建议调用的接口";
    private int mMode;
    private boolean isOpened = false;
    private boolean isParamSet = false;
    private boolean isParamCorrect = false;
    private int mPlayCodecType = -1;
    private int mPlayBitWidth = -1;
    private int mPlaySampleRate = -1;
    private int mPlayBitRate = -1;
    private int mPlayChannel = -1;
    private float mPlayVolume = 0.5f;
    private int mRecordCodecType = -1;
    private int mRecordBitWidth = -1;
    private int mRecordSampleRate = -1;
    private int mRecordBitRate = -1;
    private int mRecordChannel = -1;
    private AudioRecoder mAudioRecoder = null;
    private AudioPlayer mAudioPlayer = null;
    private AudioCodec mAudioCodec = null;

    public int getVersion() {
        return 50398755;
    }

    public AudioEngine(int i) {
        this.mMode = -1;
        if (i == 1 || i == 3 || i == 2 || i == 4 || i == 5) {
            this.mMode = i;
        }
    }

    public int open() {
        int i = this.mMode;
        if (i == 1 || i == 3 || i == 2 || i == 4 || i == 5) {
            if (this.isOpened) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            AudioCodec audioCodec = new AudioCodec();
            this.mAudioCodec = audioCodec;
            int i2 = this.mMode;
            if (i2 == 1) {
                this.mAudioPlayer = new AudioPlayer(audioCodec);
            } else if (i2 == 2) {
                this.mAudioRecoder = new AudioRecoder(this.mAudioCodec);
            } else if (i2 == 3) {
                this.mAudioPlayer = new AudioPlayer(audioCodec);
                this.mAudioRecoder = new AudioRecoder(this.mAudioCodec);
            }
            this.isOpened = true;
            return 0;
        }
        return Integer.MIN_VALUE;
    }

    public int close() {
        int i;
        if (this.isOpened) {
            AudioPlayer audioPlayer = this.mAudioPlayer;
            if (audioPlayer != null) {
                audioPlayer.stopMix();
            }
            AudioCodec audioCodec = this.mAudioCodec;
            if (audioCodec != null) {
                i = audioCodec.release();
                if (i != 0) {
                    return i;
                }
                this.mAudioCodec = null;
            } else {
                i = 0;
            }
            int i2 = this.mMode;
            if (i2 == 1) {
                i = this.mAudioPlayer.closePlay();
                if (i != 0) {
                    return i;
                }
                this.mAudioPlayer = null;
            } else if (i2 == 2) {
                i = this.mAudioRecoder.closeRecord();
                if (i != 0) {
                    return i;
                }
                this.mAudioRecoder = null;
            } else if (i2 == 3) {
                int closePlay = this.mAudioPlayer.closePlay();
                if (closePlay != 0) {
                    return closePlay;
                }
                this.mAudioPlayer = null;
                i = this.mAudioRecoder.closeRecord();
                if (i != 0) {
                    return i;
                }
                this.mAudioRecoder = null;
            }
            this.isParamCorrect = false;
            this.isParamSet = false;
            this.isOpened = false;
            return i;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int startPlay() {
        if (this.isOpened) {
            if (this.isParamCorrect) {
                int i = this.mMode;
                return (i == 1 || i == 3) ? this.mAudioPlayer.startPlay(this.mPlayCodecType) : ErrorCode.AUDIOCOM_E_SUPPORT;
            }
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int stopPlay() {
        if (this.isOpened) {
            int i = this.mMode;
            return (i == 1 || i == 3) ? this.mAudioPlayer.stopPlay() : ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int inputData(byte[] bArr, int i) {
        if (this.isOpened) {
            AudioPlayer audioPlayer = this.mAudioPlayer;
            if (audioPlayer == null) {
                return ErrorCode.AUDIOCOM_E_CALLORDER;
            }
            int i2 = this.mMode;
            return (i2 == 1 || i2 == 3) ? audioPlayer.inputData(bArr, i, false) : ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int inputDataRef(byte[] bArr, int i) {
        if (this.isOpened) {
            int i2 = this.mMode;
            return (i2 == 1 || i2 == 3) ? this.mAudioPlayer.inputData(bArr, i, true) : ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int startRecord() {
        if (this.isOpened) {
            if (this.isParamCorrect) {
                int i = this.mMode;
                return (i == 2 || i == 3) ? this.mAudioRecoder.startRecord(this.mRecordCodecType) : ErrorCode.AUDIOCOM_E_SUPPORT;
            }
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int stopRecord() {
        if (this.isOpened) {
            int i = this.mMode;
            return (i == 2 || i == 3) ? this.mAudioRecoder.stopRecord() : ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    private boolean checkParam(AudioCodecParam audioCodecParam) {
        int i;
        if (audioCodecParam != null && audioCodecParam.nCodecType >= 0 && audioCodecParam.nCodecType <= 13 && audioCodecParam.nVolume >= 0 && audioCodecParam.nVolume <= 100 && audioCodecParam.nChannel >= 1 && audioCodecParam.nChannel <= 2 && ((audioCodecParam.nCodecType == 2 || audioCodecParam.nCodecType == 1 || audioCodecParam.nCodecType == 0 || audioCodecParam.nCodecType == 9 || audioCodecParam.nCodecType == 10 || audioCodecParam.nChannel != 2) && audioCodecParam.nBitWidth == 2 && audioCodecParam.nSampleRate >= 8000 && audioCodecParam.nSampleRate <= 48000 && audioCodecParam.nBitRate >= 5300 && audioCodecParam.nBitRate <= 256000)) {
            if (audioCodecParam.nCodecType == 0) {
                if (audioCodecParam.nSampleRate != 8000 && audioCodecParam.nSampleRate != 16000 && audioCodecParam.nSampleRate != 32000 && audioCodecParam.nSampleRate != 48000) {
                    return false;
                }
            } else if (audioCodecParam.nCodecType == 1 || audioCodecParam.nCodecType == 2) {
                if (audioCodecParam.nSampleRate != 8000 || audioCodecParam.nBitRate != 64000) {
                    return false;
                }
            } else if (audioCodecParam.nCodecType == 3) {
                if (audioCodecParam.nSampleRate != 16000 || ((i = audioCodecParam.nBitRate) != 16000 && i != 24000 && i != 32000)) {
                    return false;
                }
            } else if (audioCodecParam.nCodecType == 7) {
                return false;
            } else {
                if (audioCodecParam.nCodecType == 12) {
                    if (audioCodecParam.nSampleRate != 16000 || audioCodecParam.nBitRate != 64000) {
                        return false;
                    }
                } else if (audioCodecParam.nCodecType == 4) {
                    if (audioCodecParam.nSampleRate != 8000 || audioCodecParam.nBitRate != 16000) {
                        return false;
                    }
                } else if (audioCodecParam.nCodecType == 8) {
                    return false;
                } else {
                    if (audioCodecParam.nCodecType == 6) {
                        if (audioCodecParam.nSampleRate == 8000) {
                            int i2 = audioCodecParam.nBitRate;
                            if (i2 != 8000 && i2 != 16000 && i2 != 32000) {
                                return false;
                            }
                        } else if (audioCodecParam.nSampleRate == 16000) {
                            int i3 = audioCodecParam.nBitRate;
                            if (i3 != 8000 && i3 != 16000 && i3 != 32000 && i3 != 64000) {
                                return false;
                            }
                        } else if (audioCodecParam.nSampleRate == 32000) {
                            int i4 = audioCodecParam.nBitRate;
                            if (i4 != 8000 && i4 != 16000 && i4 != 32000 && i4 != 64000 && i4 != 128000) {
                                return false;
                            }
                        } else if (audioCodecParam.nSampleRate != 48000 && audioCodecParam.nSampleRate != 44100) {
                            return false;
                        } else {
                            int i5 = audioCodecParam.nBitRate;
                            if (i5 != 16000 && i5 != 32000 && i5 != 64000 && i5 != 128000) {
                                return false;
                            }
                        }
                    } else if (audioCodecParam.nCodecType == 5) {
                        if (audioCodecParam.nSampleRate == 16000) {
                            switch (audioCodecParam.nBitRate) {
                                case 8000:
                                case 16000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_24K /* 24000 */:
                                case 32000:
                                case 40000:
                                case 48000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K /* 56000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                case 80000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K /* 96000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K /* 112000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_144K /* 144000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                    break;
                                default:
                                    return false;
                            }
                        } else if (audioCodecParam.nSampleRate == 32000 && audioCodecParam.nSampleRate == 44100 && audioCodecParam.nSampleRate == 48000) {
                            return false;
                        } else {
                            switch (audioCodecParam.nBitRate) {
                                case 32000:
                                case 48000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K /* 56000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                case 80000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K /* 96000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K /* 112000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                case 192000:
                                    break;
                                default:
                                    return false;
                            }
                        }
                    } else if (audioCodecParam.nCodecType == 9) {
                        if (audioCodecParam.nSampleRate == 8000 || audioCodecParam.nSampleRate == 16000) {
                            int i6 = audioCodecParam.nBitRate;
                            if (i6 != 6000 && i6 != 8000 && i6 != 16000 && i6 != 32000 && i6 != 64000) {
                                return false;
                            }
                        } else {
                            if (audioCodecParam.nSampleRate == 48000) {
                                switch (audioCodecParam.nBitRate) {
                                    case 16000:
                                    case 32000:
                                    case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                    case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                    case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                    case 192000:
                                        break;
                                }
                            }
                            return false;
                        }
                    } else if (audioCodecParam.nCodecType == 10) {
                        if (audioCodecParam.nSampleRate == 8000 || audioCodecParam.nSampleRate == 16000 || audioCodecParam.nSampleRate == 32000 || audioCodecParam.nSampleRate == 44100 || audioCodecParam.nSampleRate == 48000) {
                            switch (audioCodecParam.nBitRate) {
                                case 16000:
                                case 32000:
                                case 48000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                case 192000:
                                case 256000:
                                    break;
                                default:
                                    return false;
                            }
                        } else {
                            return false;
                        }
                    } else if (audioCodecParam.nCodecType == 11) {
                        if (audioCodecParam.nSampleRate == 8000 || audioCodecParam.nSampleRate == 16000) {
                            switch (audioCodecParam.nBitRate) {
                                case 8000:
                                case 16000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_24K /* 24000 */:
                                case 32000:
                                case 40000:
                                case 48000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K /* 56000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                case 80000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K /* 96000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K /* 112000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_144K /* 144000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                    break;
                                default:
                                    return false;
                            }
                        } else if (audioCodecParam.nSampleRate == 32000 || audioCodecParam.nSampleRate == 44100 || audioCodecParam.nSampleRate == 48000) {
                            switch (audioCodecParam.nBitRate) {
                                case 32000:
                                case 40000:
                                case 48000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_56K /* 56000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_64K /* 64000 */:
                                case 80000:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_96K /* 96000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_112K /* 112000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_128K /* 128000 */:
                                case AudioCodecParam.AudioBitRate.AUDIO_BITRATE_160K /* 160000 */:
                                case 192000:
                                case 256000:
                                    break;
                                default:
                                    return false;
                            }
                        } else {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int setAudioParam(AudioCodecParam audioCodecParam, int i) {
        if (i == 2 || i == 1) {
            if (i == 2 && this.mMode == 2) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            if (i == 1 && this.mMode == 1) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            if (!checkParam(audioCodecParam)) {
                Log.e(TAG, "audio param error");
                return ErrorCode.AUDIOCOM_E_PARA;
            } else if (this.isOpened) {
                this.isParamCorrect = true;
                if (i == 1) {
                    this.mRecordCodecType = audioCodecParam.nCodecType;
                    this.mRecordSampleRate = audioCodecParam.nSampleRate;
                    this.mRecordBitRate = audioCodecParam.nBitRate;
                    this.mRecordChannel = audioCodecParam.nChannel;
                    this.mRecordBitWidth = audioCodecParam.nBitWidth;
                    int audioParam = this.mAudioCodec.setAudioParam(audioCodecParam, 1);
                    if (audioParam != 0) {
                        return audioParam;
                    }
                } else if (i == 2) {
                    this.mPlayCodecType = audioCodecParam.nCodecType;
                    this.mPlaySampleRate = audioCodecParam.nSampleRate;
                    this.mPlayBitRate = audioCodecParam.nBitRate;
                    this.mPlayChannel = audioCodecParam.nChannel;
                    this.mPlayBitWidth = audioCodecParam.nBitWidth;
                    this.mPlayVolume = (audioCodecParam.nVolume * 1.0f) / 100.0f;
                    int audioParam2 = this.mAudioCodec.setAudioParam(audioCodecParam, 2);
                    if (audioParam2 != 0) {
                        return audioParam2;
                    }
                }
                if (!this.isParamSet) {
                    AudioPlayer audioPlayer = this.mAudioPlayer;
                    if (audioPlayer != null) {
                        audioPlayer.setAudioPlayParam(audioCodecParam);
                    }
                    this.isParamSet = true;
                }
                AudioRecoder audioRecoder = this.mAudioRecoder;
                if (audioRecoder != null) {
                    audioRecoder.setAudioPlayParam(audioCodecParam);
                    return 0;
                }
                return 0;
            } else {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
        }
        return ErrorCode.AUDIOCOM_E_PARA;
    }

    public int getAudioParam(AudioCodecParam audioCodecParam, int i) {
        if (this.isOpened) {
            if (audioCodecParam == null) {
                return ErrorCode.AUDIOCOM_E_PARA;
            }
            if (i == 2 && this.mMode == 2) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            if (i == 1 && this.mMode == 1) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            if (i == 2) {
                int i2 = this.mPlayCodecType;
                if (i2 == -1) {
                    return ErrorCode.AUDIOCOM_E_CALLORDER;
                }
                audioCodecParam.nCodecType = i2;
                audioCodecParam.nBitRate = this.mPlayBitRate;
                audioCodecParam.nBitWidth = this.mPlayBitWidth;
                audioCodecParam.nChannel = this.mPlayChannel;
                audioCodecParam.nSampleRate = this.mPlaySampleRate;
                audioCodecParam.nVolume = (int) (this.mPlayVolume * 100.0f);
                return 0;
            } else if (i == 1) {
                int i3 = this.mRecordCodecType;
                if (i3 == -1) {
                    return ErrorCode.AUDIOCOM_E_CALLORDER;
                }
                audioCodecParam.nCodecType = i3;
                audioCodecParam.nBitRate = this.mRecordBitRate;
                audioCodecParam.nBitWidth = this.mRecordBitWidth;
                audioCodecParam.nChannel = this.mRecordChannel;
                audioCodecParam.nSampleRate = this.mRecordSampleRate;
                return 0;
            } else {
                return ErrorCode.AUDIOCOM_E_PARA;
            }
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAudioCallBack(AudioBaseCallBack audioBaseCallBack, int i) {
        if (this.isOpened) {
            if (i == 1 && this.mMode == 2) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            int i2 = this.mMode;
            if (i2 == 1 && (i == 2 || i == 3)) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            if (i2 == 3 || !(i == 7 || i == 8)) {
                switch (i) {
                    case 1:
                        this.mAudioPlayer.setAudioDataCallBack((AudioEngineCallBack.PlayDataCallBack) audioBaseCallBack);
                        return 0;
                    case 2:
                        this.mAudioRecoder.setAudioDataCallBack((AudioEngineCallBack.RecordDataCallBack) audioBaseCallBack);
                        return 0;
                    case 3:
                        this.mAudioRecoder.setAudioDataCallBack((AudioEngineCallBack.CaptureDataCallBack) audioBaseCallBack);
                        return 0;
                    case 4:
                        AudioCodec audioCodec = this.mAudioCodec;
                        if (audioCodec != null) {
                            audioCodec.setErrorInfoCallBack((AudioEngineCallBack.ErrorInfoCallBack) audioBaseCallBack);
                            return 0;
                        }
                        return 0;
                    case 5:
                        this.mAudioRecoder.setAudioDataCallBack((AudioEngineCallBack.AMerDataCallBack) audioBaseCallBack);
                        AudioCodec audioCodec2 = this.mAudioCodec;
                        if (audioCodec2 != null) {
                            audioCodec2.openAMer();
                            return 0;
                        }
                        return 0;
                    case 6:
                        this.mAudioRecoder.setAudioDataCallBack((AudioEngineCallBack.CaptureDataCallBackEx) audioBaseCallBack);
                        return 0;
                    case 7:
                        AudioPlayer audioPlayer = this.mAudioPlayer;
                        if (audioPlayer != null) {
                            audioPlayer.setMixDataCallBack((AudioEngineCallBack.MixDataCallBack) audioBaseCallBack);
                            return 0;
                        }
                        return 0;
                    case 8:
                        AudioCodec audioCodec3 = this.mAudioCodec;
                        if (audioCodec3 != null) {
                            audioCodec3.setResampleCallBack((AudioEngineCallBack.ResampleDataCallBack) audioBaseCallBack);
                            return ErrorCode.AUDIOCOM_E_PARA;
                        }
                        return ErrorCode.AUDIOCOM_E_PARA;
                    default:
                        return ErrorCode.AUDIOCOM_E_PARA;
                }
            }
            return ErrorCode.AUDIOCOM_E_PRECONDITION;
        }
        return ErrorCode.AUDIOCOM_E_RESOURCE;
    }

    public int setMicroPhone(int i) {
        AudioRecoder audioRecoder;
        return (!this.isOpened || this.mMode == 1 || (audioRecoder = this.mAudioRecoder) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioRecoder.setMicroPhone(i);
    }

    public int setAECParam(int i) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setAecRefIndex(i) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAecParam(AudioEngineParam audioEngineParam) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setAecParam(audioEngineParam) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int getAecParam(AudioEngineParam audioEngineParam) {
        AudioCodec audioCodec;
        if (this.isOpened && (audioCodec = this.mAudioCodec) != null) {
            AudioEngineParam aecParam = audioCodec.getAecParam();
            audioEngineParam.D_LFREQ = aecParam.D_LFREQ;
            audioEngineParam.D_HFREQ = aecParam.D_HFREQ;
            audioEngineParam.P_LFREQ = aecParam.P_LFREQ;
            audioEngineParam.P_HFREQ = aecParam.P_HFREQ;
            audioEngineParam.S_LFREQ = aecParam.S_LFREQ;
            audioEngineParam.S_HFREQ = aecParam.S_HFREQ;
            return 0;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAecConfig(int i, int i2, int i3, int i4, int i5) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setAecConfig(i, i2, i3, i4, i5) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int getAecConfig(int i) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.getAecConfig(i) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setWriteFile(boolean z) {
        if (this.isOpened && this.mAudioCodec != null) {
            AudioRecoder audioRecoder = this.mAudioRecoder;
            if (audioRecoder != null) {
                audioRecoder.setWriteFile(z);
            }
            AudioPlayer audioPlayer = this.mAudioPlayer;
            if (audioPlayer != null) {
                audioPlayer.setWriteFile(z);
            }
            return this.mAudioCodec.setWriteFile(z);
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setWriteFileEx(boolean z, String str) {
        if (this.isOpened && this.mAudioCodec != null) {
            if (str == null) {
                return ErrorCode.AUDIOCOM_E_PARA;
            }
            AudioRecoder audioRecoder = this.mAudioRecoder;
            if (audioRecoder != null) {
                audioRecoder.setWriteFileEx(z, str);
            }
            AudioPlayer audioPlayer = this.mAudioPlayer;
            if (audioPlayer != null) {
                audioPlayer.setWriteFileEx(z, str);
            }
            return this.mAudioCodec.setWriteFileEx(z, str);
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setIntercomType(int i) {
        AudioPlayer audioPlayer;
        if (i == 1 || i == 0) {
            if (!this.isOpened || this.mAudioCodec == null || (audioPlayer = this.mAudioPlayer) == null) {
                return ErrorCode.AUDIOCOM_E_PRECONDITION;
            }
            audioPlayer.setIntercomType(i);
            this.mAudioCodec.setIntercomType(i);
            return 0;
        }
        return ErrorCode.AUDIOCOM_E_PARA;
    }

    public int getIntercomType() {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.getIntercomType() : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setSpeakerType(AudioManager audioManager, int i) {
        AudioPlayer audioPlayer;
        if (this.isOpened && (audioPlayer = this.mAudioPlayer) != null) {
            int changeSpeaker = audioPlayer.changeSpeaker(i);
            if (changeSpeaker == 0) {
                changeSpeaker = 0;
                if (i != 0) {
                    if (i != 1) {
                        return ErrorCode.AUDIOCOM_E_PARA;
                    }
                    audioManager.setSpeakerphoneOn(true);
                    audioManager.setMode(0);
                    return 0;
                }
                audioManager.setSpeakerphoneOn(false);
                audioManager.setMode(2);
            }
            return changeSpeaker;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setRTPIntercom(boolean z) {
        if (this.isOpened && this.mAudioCodec != null) {
            AudioPlayer audioPlayer = this.mAudioPlayer;
            if (audioPlayer != null) {
                audioPlayer.setRTPType(z);
            }
            AudioRecoder audioRecoder = this.mAudioRecoder;
            if (audioRecoder != null) {
                audioRecoder.setRTPType(z);
            }
            return this.mAudioCodec.setRTPIntercom(z);
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAECType(int i) {
        int aECType;
        int aECType2;
        if (i == 0 || i == 1) {
            if (this.isOpened) {
                AudioPlayer audioPlayer = this.mAudioPlayer;
                if (audioPlayer == null || (aECType2 = audioPlayer.setAECType(i)) == 0) {
                    AudioRecoder audioRecoder = this.mAudioRecoder;
                    if (audioRecoder == null || (aECType = audioRecoder.setAECType(i)) == 0) {
                        return 0;
                    }
                    return aECType;
                }
                return aECType2;
            }
            return ErrorCode.AUDIOCOM_E_PRECONDITION;
        }
        return ErrorCode.AUDIOCOM_E_PARA;
    }

    public int getAECSessionID() {
        return (this.isOpened && this.mAudioRecoder != null) ? AudioRecoder.getSessionID() : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int getAECType() {
        AudioRecoder audioRecoder;
        if (this.isOpened && (audioRecoder = this.mAudioRecoder) != null) {
            int aECType = audioRecoder.getAECType();
            return aECType < 0 ? ErrorCode.AUDIOCOM_E_CALLORDER : aECType;
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openAlc(boolean z, int i) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openAlc(z, i) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAlcParam(int i) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setAlcParam(i) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int getAlcParam() {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.getAlcParam() : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openEq(boolean z, String str) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openEq(z, str) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int localAEC(boolean z, String str, String str2) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.localAEC(z, str, str2) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openFile(String str) {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.openFile(str);
    }

    public int closeFile() {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.closeFile();
    }

    public int playSound() {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.playSound();
    }

    public int stopSound() {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.stopSound();
    }

    public int pauseSound(int i) {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.pauseSound(i);
    }

    public int setPlayedTime(int i) {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.setPlayedTime(i);
    }

    public int getPlayedTime() {
        AudioCodec audioCodec;
        if (4 == this.mMode && this.isOpened && (audioCodec = this.mAudioCodec) != null) {
            return audioCodec.getPlayedTime();
        }
        return -1;
    }

    public long getFileTime() {
        AudioCodec audioCodec;
        if (4 == this.mMode && this.isOpened && (audioCodec = this.mAudioCodec) != null) {
            return audioCodec.getFileTime();
        }
        return -1L;
    }

    public int setFileRefCB(AudioEngineCallBack.AudFileRefCB audFileRefCB) {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.setFileRefCB(audFileRefCB);
    }

    public int setFilePlayEndCB(AudioEngineCallBack.AudFilePlayEndCB audFilePlayEndCB) {
        AudioCodec audioCodec;
        return 4 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioCodec = this.mAudioCodec) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioCodec.setFilePlayEndCB(audFilePlayEndCB);
    }

    public int setLoudnessEnhancer(boolean z) {
        return !this.isOpened ? ErrorCode.AUDIOCOM_E_PRECONDITION : 3 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : this.mAudioPlayer.setLoudnessEnhancer(z);
    }

    public int setVisualizer(boolean z, AudioEngineParam.VISUALIZER_CALLBACK_TYPE visualizer_callback_type, AudioEngineCallBack.VisualizerDataCallBack visualizerDataCallBack) {
        return !this.isOpened ? ErrorCode.AUDIOCOM_E_PRECONDITION : 3 != this.mMode ? ErrorCode.AUDIOCOM_E_SUPPORT : this.mAudioPlayer.SetVisualizer(z, visualizer_callback_type, visualizerDataCallBack);
    }

    public int openPitchShifer(boolean z, int i) {
        if (this.isOpened) {
            int i2 = this.mMode;
            return (i2 == 2 || i2 == 5) ? ErrorCode.AUDIOCOM_E_SUPPORT : this.mAudioCodec.openPitchShifer(z, i, i2);
        }
        return ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setMaxMixChannelNum(int i) {
        AudioPlayer audioPlayer;
        int maxMixChannelNum;
        if (this.mMode != 3) {
            return ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        if (!this.isOpened || (audioPlayer = this.mAudioPlayer) == null || this.mAudioCodec == null) {
            return ErrorCode.AUDIOCOM_E_PRECONDITION;
        }
        int maxMixChannelNum2 = audioPlayer.setMaxMixChannelNum(i);
        if (maxMixChannelNum2 != 0) {
            return maxMixChannelNum2;
        }
        AudioCodec audioCodec = this.mAudioCodec;
        if (audioCodec == null || (maxMixChannelNum = audioCodec.setMaxMixChannelNum(i)) == 0) {
            return 0;
        }
        return maxMixChannelNum;
    }

    public int setAudioParamForMixChannel(AudioCodecParam audioCodecParam, int i) {
        if (this.mMode != 3) {
            return ErrorCode.AUDIOCOM_E_SUPPORT;
        }
        if (!this.isOpened || this.mAudioPlayer == null || this.mAudioCodec == null) {
            return ErrorCode.AUDIOCOM_E_PRECONDITION;
        }
        if (!checkParam(audioCodecParam)) {
            Log.e(TAG, "audio param error");
            return ErrorCode.AUDIOCOM_E_PARA;
        }
        int mixSampleRate = this.mAudioPlayer.setMixSampleRate(audioCodecParam, i);
        if (mixSampleRate != 0) {
            return mixSampleRate;
        }
        int audioParamForMixChannel = this.mAudioCodec.setAudioParamForMixChannel(audioCodecParam, i);
        if (audioParamForMixChannel != 0) {
            return audioParamForMixChannel;
        }
        this.isParamCorrect = true;
        return 0;
    }

    public int inputMixChannelData(int i, byte[] bArr, int i2, boolean z) {
        AudioPlayer audioPlayer;
        return this.mMode != 3 ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioPlayer = this.mAudioPlayer) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioPlayer.inputMixChannelData(i, bArr, i2, z);
    }

    public int startMix() {
        AudioPlayer audioPlayer;
        return this.mMode != 3 ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioPlayer = this.mAudioPlayer) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioPlayer.startMix();
    }

    public int stopMix() {
        AudioPlayer audioPlayer;
        return this.mMode != 3 ? ErrorCode.AUDIOCOM_E_SUPPORT : (!this.isOpened || (audioPlayer = this.mAudioPlayer) == null) ? ErrorCode.AUDIOCOM_E_PRECONDITION : audioPlayer.stopMix();
    }

    public int openAGC() {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openAGC() : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openEQ(int i, boolean z, String str) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openEQ(i, z, str) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openAGC(int i, boolean z) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openAGC(i, z) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setAgcParam(int i, int i2, int i3) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setAgcParam(i, i2, i3) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openAnr(int i, boolean z) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openAnr(i, z) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setVolume(int i) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setVolume(i) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int setFastDenoiseMode(boolean z) {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.setFastDenoiseMode(z) : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }

    public int openAecHF() {
        AudioCodec audioCodec;
        return (this.isOpened && (audioCodec = this.mAudioCodec) != null) ? audioCodec.openAecHF() : ErrorCode.AUDIOCOM_E_PRECONDITION;
    }
}
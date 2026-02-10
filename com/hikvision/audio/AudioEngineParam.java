package com.hikvision.audio;

public class AudioEngineParam {
    public int D_HFREQ;
    public int D_LFREQ;
    public int P_HFREQ;
    public int P_LFREQ;
    public int S_HFREQ;
    public int S_LFREQ;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AEC_CONFIG {
        public static final int GET_AEC_LEVEL = 2;
        public static final int GET_AEC_REFLEN = 5;
        public static final int GET_AEC_SWITCH = 1;
        public static final int GET_AEC_VERSION = 6;
        public static final int GET_ANR_LEVEL = 4;
        public static final int GET_ANR_SWITCH = 3;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AEC_LEVEL {
        public static final int AEC_LEVEL_ONE = 1;
        public static final int AEC_LEVEL_THREE = 3;
        public static final int AEC_LEVEL_TWO = 2;
        public static final int AEC_LEVEL_ZERO = 0;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AEC_REFLEN {
        public static final int AEC_REFLEN_ONE = 1;
        public static final int AEC_REFLEN_TWO = 2;
        public static final int AEC_REFLEN_ZERO = 0;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AEC_SWITCH {
        public static final int AEC_CLOSE = 0;
        public static final int AEC_OPEN = 1;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AGC_PARAM_TYPE {
        public static final int AGC_GAIN_LEVEL = 0;
        public static final int AGC_LIMIT_FLAG = 1;
        public static final int AGC_MAX_GAIN = 2;
        public static final int AGC_NOISE_LEVEL = 3;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class ANR_LEVEL {
        public static final int ANR_LEVER_EIGHT = 8;
        public static final int ANR_LEVER_FIVE = 5;
        public static final int ANR_LEVER_FOUR = 4;
        public static final int ANR_LEVER_NINE = 9;
        public static final int ANR_LEVER_ONE = 1;
        public static final int ANR_LEVER_SEVEN = 7;
        public static final int ANR_LEVER_SIX = 6;
        public static final int ANR_LEVER_THREE = 3;
        public static final int ANR_LEVER_TWO = 2;
        public static final int ANR_LEVER_ZERO = 0;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class ANR_SWITCH {
        public static final int ANR_CLOSE = 0;
        public static final int ANR_OPEN = 1;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AUDFILE_FOMMAT_TYPE {
        public static final int AUD_FILE_FORMAT_AAC = 1;
        public static final int AUD_FILE_FORMAT_MP3 = 2;
        public static final int AUD_FILE_FORMAT_UNKNOW = 3;
        public static final int AUD_FILE_FORMAT_WAV = 0;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class CAE_MODE_TYPE {
        public static final int CAE_FILE_LOCAL_PLAY = 4;
        public static final int CAE_FILE_STREAM_PLAY = 5;
        public static final int CAE_INTERCOM = 3;
        public static final int CAE_PLAY = 1;
        public static final int CAE_RECORDE = 2;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class DATA_CALLBACK_TYPE {
        public static final int CAPTURE_DATA_CALLBACK = 3;
        public static final int CAPTURE_DATA_CALLBACK_EX = 6;
        public static final int ERROR_INFO_CALLBACK = 4;
        public static final int INTERCOM_PCMDATA_CALLBACK = 5;
        public static final int MIX_DATA_CALLBACK = 7;
        public static final int PLAY_DATA_CALLBACK = 1;
        public static final int RECORDE_DATA_CALLBACK = 2;
        public static final int RESAMPLE_DATA_CALLBACK = 8;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class END_TYPE {
        public static final int CAPTURE_END_TYPE = 0;
        public static final int PLAY_END_TYPE = 1;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class PARAM_MODE_TYPE {
        public static final int PARAM_MODE_PLAY = 2;
        public static final int PARAM_MODE_RECORDE = 1;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class SPEAKER_TYPE {
        public static final int SPEAKER_MUSIC = 1;
        public static final int SPEAKER_VOICE_CALL = 0;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum VISUALIZER_CALLBACK_TYPE {
        VISUALIZER_CALLBACK_FFT_DATA,
        VISUALIZER_CALLBACK_WAVEFORM_DATA
    }
}
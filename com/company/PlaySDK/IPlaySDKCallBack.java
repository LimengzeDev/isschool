package com.company.PlaySDK;

public class IPlaySDKCallBack {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class DEMUX_INFO {
        public int bitspersample;
        public int channels;
        public int day;
        public int encode;
        public int height;
        public int hour;
        public int minute;
        public int month;
        public int rate;
        public int samplespersecond;
        public int secode;
        public int sequence;
        public int subtype;
        public int timestamp;
        public int type;
        public int width;
        public int year;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class FRAME_DECODE_INFO {
        public int nAudioDataLen;
        public int nFrameType;
        public byte[] pAudioData;
        public byte[] pVideoDataU;
        public byte[] pVideoDataV;
        public byte[] pVideoDataY;
        public int[] nStride = new int[3];
        public int[] nWidth = new int[3];
        public int[] nHeight = new int[3];
        public int[] nReserved = new int[64];
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class FRAME_INFO {
        public int nFrameRate;
        public int nHeight;
        public int nStamp;
        public int nType;
        public int nWidth;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class FRAME_INFO_EX {
        public int nBitPerSample;
        public int nChannels;
        public int nDay;
        public int nFrameRate;
        public int nFrameSeq;
        public int nFrameType;
        public int nHeight;
        public int nHour;
        public int nMinute;
        public int nMonth;
        public int[] nReserved = new int[64];
        public int nSamplesPerSec;
        public int nSecond;
        public int nStamp;
        public int nWidth;
        public int nYear;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface GetWaterMarkInfoCallbackFuncEx {
        void invoke(int i, byte[] bArr, int i2, int i3, int i4, int i5, int i6, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fCBDecode {
        void invoke(int i, FRAME_DECODE_INFO frame_decode_info, FRAME_INFO_EX frame_info_ex, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fDemuxCBFun {
        void invoke(int i, byte[] bArr, int i2, byte[] bArr2, int i3, DEMUX_INFO demux_info, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fDisplayCBFun {
        void invoke(int i, byte[] bArr, int i2, int i3, int i4, int i5, int i6, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fDrawCBFun {
        void invoke(int i, int i2, long j, long j2);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fFileTimeDoneCBFun {
        void invoke(int i, int i2, int i3, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fRecordErrorCallBack {
        void invoke(int i, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fVisibleDecCBFun {
        void invoke(int i, byte[] bArr, int i2, FRAME_INFO frame_info, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fpEncChangeCBFunEx {
        void invoke(int i, int i2, int i3, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fpFileEndCBFun {
        void invoke(int i, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface fpFileRefDoneCBFunEx {
        void invoke(int i, int i2, long j);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface pCallFunction {
        void invoke(byte[] bArr, int i, long j);
    }
}
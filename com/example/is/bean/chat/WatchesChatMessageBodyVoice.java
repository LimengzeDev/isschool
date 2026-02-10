package com.example.is.bean.chat;

public class WatchesChatMessageBodyVoice implements WatchesChatMessageBody {
    private DownloadStatus downloadStatus;
    private long voiceLength;
    private String voiceLocalPath;
    private String voiceUrl;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum DownloadStatus {
        PENDING,
        FAILED,
        DOWNLOADING,
        SUCCESS
    }

    public String getVoiceUrl() {
        return this.voiceUrl;
    }

    public void setVoiceUrl(String str) {
        this.voiceUrl = str;
    }

    public String getVoiceLocalPath() {
        return this.voiceLocalPath;
    }

    public void setVoiceLocalPath(String str) {
        this.voiceLocalPath = str;
    }

    public long getVoiceLength() {
        return this.voiceLength;
    }

    public void setVoiceLength(long j) {
        this.voiceLength = j;
    }

    public DownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public void setDownloadStatus(DownloadStatus downloadStatus) {
        this.downloadStatus = downloadStatus;
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_SPEAK_AUDIO_PLAY_PATH implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bSupportUpload;
    public int nMaxFileUploadNum;
    public int nMaxUploadFileSize;
    public byte[] szPath = new byte[256];
}
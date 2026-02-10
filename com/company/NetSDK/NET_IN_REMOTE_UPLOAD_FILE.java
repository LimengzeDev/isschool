package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_REMOTE_UPLOAD_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public CB_fRemoteUploadFileCallBack cbUploadFile;
    public int nChannel;
    public int nPacketLen;
    public byte[] szFileSrc = new byte[256];
    public byte[] szFileNameDst = new byte[128];
    public byte[] szFolderDst = new byte[256];
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_REMOTE_PREUPLOAD_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public byte[] szFileSrc = new byte[256];
    public byte[] szFileNameDst = new byte[128];
    public byte[] szFolderDst = new byte[256];
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_SYNOPSISFILE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bFileType;
    public byte byMode;
    public int nEndFileOffset;
    public int nFileLength;
    public int nStartFileOffset;
    public int nTaskID;
    public byte[] szFileName = new byte[260];
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
}
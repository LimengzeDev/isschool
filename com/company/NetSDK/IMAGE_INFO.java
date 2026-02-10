package com.company.NetSDK;

import java.io.Serializable;

public class IMAGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nHeight;
    public int nLength;
    public int nWidth;
    public byte[] szFilePath = new byte[260];
}
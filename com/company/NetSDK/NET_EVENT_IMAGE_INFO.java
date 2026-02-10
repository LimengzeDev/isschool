package com.company.NetSDK;

import java.io.Serializable;

public class NET_EVENT_IMAGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nImageLength;
    public byte[] szImagePath = new byte[128];
}
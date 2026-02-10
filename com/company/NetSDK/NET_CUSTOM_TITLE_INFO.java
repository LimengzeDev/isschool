package com.company.NetSDK;

import java.io.Serializable;

public class NET_CUSTOM_TITLE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEncodeBlend;
    public NET_COLOR_RGBA stuFrontColor = new NET_COLOR_RGBA();
    public NET_COLOR_RGBA stuBackColor = new NET_COLOR_RGBA();
    public NET_RECT stuRect = new NET_RECT();
    public byte[] szText = new byte[1024];
}
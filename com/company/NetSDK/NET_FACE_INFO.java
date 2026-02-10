package com.company.NetSDK;

import java.io.Serializable;

public class NET_FACE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nObjectID;
    public int nRelativeID;
    public byte[] szObjectType = new byte[128];
    public SDK_RECT BoundingBox = new SDK_RECT();
    public SDK_POINT Center = new SDK_POINT();
}
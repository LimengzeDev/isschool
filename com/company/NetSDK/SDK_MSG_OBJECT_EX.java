package com.company.NetSDK;

import java.io.Serializable;

public class SDK_MSG_OBJECT_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bColor;
    public byte bLowerBodyColor;
    public boolean bPicEnble;
    public boolean bShotFrame;
    public byte byTimeType;
    public int dwBeginSequence;
    public int dwCurrentSequence;
    public int dwEndSequence;
    public int emPersonDirection;
    public int nAction;
    public long nBeginFileOffset;
    public int nConfidence;
    public long nEndFileOffset;
    public int nObjectID;
    public int nPersonStature;
    public int nPolygonNum;
    public int nRelativeID;
    public int rgbaLowerBodyColor;
    public int rgbaMainColor;
    public byte[] szObjectType = new byte[128];
    public SDK_RECT BoundingBox = new SDK_RECT();
    public SDK_POINT Center = new SDK_POINT();
    public SDK_POINT[] Contour = new SDK_POINT[16];
    public byte[] szText = new byte[128];
    public byte[] szObjectSubType = new byte[64];
    public SDK_PIC_INFO stPicInfo = new SDK_PIC_INFO();
    public NET_TIME_EX stuCurrentTime = new NET_TIME_EX();
    public NET_TIME_EX stuStartTime = new NET_TIME_EX();
    public NET_TIME_EX stuEndTime = new NET_TIME_EX();
    public SDK_RECT stuOriginalBoundingBox = new SDK_RECT();
    public SDK_RECT stuSignBoundingBox = new SDK_RECT();
    public byte[] byColorSimilar = new byte[8];
    public byte[] byUpperBodyColorSimilar = new byte[8];
    public byte[] byLowerBodyColorSimilar = new byte[8];
    public byte[] szSubText = new byte[20];

    public SDK_MSG_OBJECT_EX() {
        for (int i = 0; i < 16; i++) {
            this.Contour[i] = new SDK_POINT();
        }
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class ALARM_CARD_RECORD_INFO_UPLOAD implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public boolean bPreviewOverlayEn;
    public byte byOverlayPos;
    public int nChannel;
    public byte[] szCardInfo = new byte[256];
    public NET_TIME stuTime = new NET_TIME();
}
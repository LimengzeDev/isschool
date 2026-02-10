package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_IN_MEDIA_QUERY_FILE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byVideoStream;
    public int emResultOrder;
    public int nChannelID;
    public int nEventCount;
    public int nEventInfoCount;
    public int nFalgCount;
    public int nMediaType;
    public int nUserCount;
    public String szDirs;
    public NET_TIME stuStartTime = new NET_TIME();
    public NET_TIME stuEndTime = new NET_TIME();
    public byte[][] szUserName = (byte[][]) Array.newInstance(byte.class, 4, 128);
    public int[] nEventLists = new int[256];
    public int[] emFalgLists = new int[128];
    public NET_RECORD_CARD_INFO stuCardInfo = new NET_RECORD_CARD_INFO();
    public EVENT_INFO[] stuEventInfo = new EVENT_INFO[16];

    public NET_IN_MEDIA_QUERY_FILE() {
        for (int i = 0; i < 16; i++) {
            this.stuEventInfo[i] = new EVENT_INFO();
        }
    }
}
package com.hikvision.netsdk;

public class NET_DVR_ABILITY_LIST {
    public int dwAbilityType;
    public int dwNodeNum;
    public byte[] byRes = new byte[32];
    public NET_DVR_DESC_NODE[] struDescNode = new NET_DVR_DESC_NODE[256];

    public NET_DVR_ABILITY_LIST() {
        for (int i = 0; i < 256; i++) {
            this.struDescNode[i] = new NET_DVR_DESC_NODE();
        }
    }
}
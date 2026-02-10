package com.hikvision.netsdk;

public class NET_DVR_INPUT_SIGNAL_LIST {
    public int dwInputSignalNums;
    public NET_DVR_INPUTSTREAMCFG_V40[] struSignalList = new NET_DVR_INPUTSTREAMCFG_V40[1024];
    public byte[] byRes2 = new byte[64];

    public NET_DVR_INPUT_SIGNAL_LIST() {
        for (int i = 0; i < 1024; i++) {
            this.struSignalList[i] = new NET_DVR_INPUTSTREAMCFG_V40();
        }
    }
}
package com.hikvision.netsdk;

public class NET_DVR_WORKSTATE_V30 {
    public int dwDeviceStatic;
    public int dwLocalDisplay;
    public NET_DVR_DISKSTATE[] struHardDiskStatic = new NET_DVR_DISKSTATE[33];
    public NET_DVR_CHANNELSTATE_V30[] struChanStatic = new NET_DVR_CHANNELSTATE_V30[64];
    public byte[] byAlarmInStatic = new byte[160];
    public byte[] byAlarmOutStatic = new byte[96];
    public byte[] byAudioChanStatus = new byte[2];

    public NET_DVR_WORKSTATE_V30() {
        for (int i = 0; i < 33; i++) {
            this.struHardDiskStatic[i] = new NET_DVR_DISKSTATE();
        }
        for (int i2 = 0; i2 < 64; i2++) {
            this.struChanStatic[i2] = new NET_DVR_CHANNELSTATE_V30();
        }
    }
}
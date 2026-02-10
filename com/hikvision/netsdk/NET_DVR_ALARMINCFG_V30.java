package com.hikvision.netsdk;

import java.lang.reflect.Array;

public class NET_DVR_ALARMINCFG_V30 extends NET_DVR_CONFIG {
    public byte byAlarmInHandle;
    public byte byAlarmType;
    public byte byChannel;
    public byte[] sAlarmInName = new byte[32];
    public NET_DVR_HANDLEEXCEPTION_V30 struAlarmHandleType = new NET_DVR_HANDLEEXCEPTION_V30();
    public NET_DVR_SCHEDTIME[][] struAlarmTime = (NET_DVR_SCHEDTIME[][]) Array.newInstance(NET_DVR_SCHEDTIME.class, 7, 8);
    public byte[] byRelRecordChan = new byte[64];
    public byte[] byEnablePreset = new byte[64];
    public byte[] byPresetNo = new byte[64];
    public byte[] byEnableCruise = new byte[64];
    public byte[] byCruiseNo = new byte[64];
    public byte[] byEnablePtzTrack = new byte[64];
    public byte[] byPTZTrack = new byte[64];

    public NET_DVR_ALARMINCFG_V30() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 8; i2++) {
                this.struAlarmTime[i][i2] = new NET_DVR_SCHEDTIME();
            }
        }
    }
}
package com.hikvision.netsdk;

import java.lang.reflect.Array;

public class NET_IPC_PIR_ALARMCFG {
    public byte byAlarmHandle;
    public byte[] byAlarmName = new byte[32];
    public NET_DVR_HANDLEEXCEPTION_V30 struAlarmHandleType = new NET_DVR_HANDLEEXCEPTION_V30();
    public byte[] byRelRecordChan = new byte[64];
    public NET_DVR_SCHEDTIME[][] struAlarmTime = (NET_DVR_SCHEDTIME[][]) Array.newInstance(NET_DVR_SCHEDTIME.class, 7, 8);

    public NET_IPC_PIR_ALARMCFG() {
        for (int i = 0; i < 7; i++) {
            for (int i2 = 0; i2 < 8; i2++) {
                this.struAlarmTime[i][i2] = new NET_DVR_SCHEDTIME();
            }
        }
    }
}
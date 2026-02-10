package com.hikvision.netsdk;

public class NET_IPC_SINGLE_AUX_ALARMCFG {
    public byte byAlarmType;
    public NET_IPC_PIR_ALARMCFG struPIRAlarm = new NET_IPC_PIR_ALARMCFG();
    public NET_IPC_SINGLE_WIRELESS_ALARMCFG[] struWirelessAlarm = new NET_IPC_SINGLE_WIRELESS_ALARMCFG[8];
    public NET_IPC_CALLHELP_ALARMCFG struCallHelpAlarm = new NET_IPC_CALLHELP_ALARMCFG();

    public NET_IPC_SINGLE_AUX_ALARMCFG() {
        for (int i = 0; i < 8; i++) {
            this.struWirelessAlarm[i] = new NET_IPC_SINGLE_WIRELESS_ALARMCFG();
        }
    }
}
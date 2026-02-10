package com.hikvision.netsdk;

public class NET_DVR_PRESET_NAME_ARRAY extends NET_DVR_CONFIG {
    public NET_DVR_PRESET_NAME[] struPresetName = new NET_DVR_PRESET_NAME[256];

    public NET_DVR_PRESET_NAME_ARRAY() {
        for (int i = 0; i < 256; i++) {
            this.struPresetName[i] = new NET_DVR_PRESET_NAME();
        }
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class CFG_SCENE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emName;
    public int nAlarmInChannelsCount;
    public int nRetAlarmInChannelsCount;
    public int[] pnAlarmInChannels;

    public CFG_SCENE_INFO(int i) {
        this.nAlarmInChannelsCount = i;
        this.pnAlarmInChannels = new int[i];
    }
}
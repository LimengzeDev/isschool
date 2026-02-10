package com.mob.mgs.impl;

import com.mob.mgs.MobMGS;
import com.mob.tools.proguard.PublicMemberKeeper;

@Deprecated
public class UpdateV5 implements PublicMemberKeeper {
    public static void setDS(boolean z) {
        MobMGS.setDS(z);
    }

    public static boolean getDS() {
        return MobMGS.getDS();
    }
}
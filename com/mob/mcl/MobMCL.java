package com.mob.mcl;

import android.content.Context;
import android.os.Bundle;
import com.mob.mcl.c.h;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.proguard.EverythingKeeper;
import com.mob.tools.utils.e;

public class MobMCL implements EverythingKeeper {
    public static final String SDK_TAG = "MobMCL";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ELPMessageListener extends EverythingKeeper {
        boolean messageReceived(Bundle bundle);
    }

    public static void initMCLink(Context context, String str, String str2) {
        com.mob.mcl.b.a.a(context, str, str2);
    }

    public static String getSuid() {
        return com.mob.mcl.b.a.a();
    }

    public static void getSuid(OnIdChangeListener onIdChangeListener) {
        com.mob.mcl.b.a.a(onIdChangeListener);
    }

    public static long getCreateSuidTime() {
        return com.mob.mcl.b.a.b();
    }

    public static void syncSuid(String str, long j, e<Boolean> eVar) {
        com.mob.mcl.b.a.a(str, j, eVar);
    }

    public static void getTcpStatus(BusinessCallBack<Boolean> businessCallBack) {
        h.b().b(businessCallBack);
    }

    public static void getClientTcpStatus(BusinessCallBack<Boolean> businessCallBack) {
        h.b().a(businessCallBack);
    }

    public static void deleteMsg(String str) {
        h.b().a(str);
    }

    public static void addELPMessageListener(ELPMessageListener eLPMessageListener) {
        com.mob.mcl.b.a.a(eLPMessageListener);
    }

    public static void addBusinessMessageListener(int i, BusinessMessageListener businessMessageListener) {
        com.mob.mcl.b.a.a(i, businessMessageListener);
    }

    public static void registerTcpStatusListener(TcpStatusListener tcpStatusListener) {
        h.b().a(tcpStatusListener);
    }

    public void unregisterTcpStatusListener(TcpStatusListener tcpStatusListener) {
        h.b().b(tcpStatusListener);
    }
}
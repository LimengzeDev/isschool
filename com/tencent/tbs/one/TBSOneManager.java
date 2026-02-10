package com.tencent.tbs.one;

import android.content.Context;
import android.os.Bundle;
import com.tencent.tbs.one.impl.a;
import com.tencent.tbs.one.impl.common.f;
import com.tencent.tbs.one.impl.d;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public abstract class TBSOneManager {
    private static final Object a = new Object();
    private static final Object b = new Object();
    private static TBSOneManager c;
    private static Map<String, TBSOneManager> d;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum Policy {
        AUTO,
        BUILTIN_ONLY,
        BUILTIN_FIRST,
        BUILTIN_ASSETS_ONLY,
        BUILTIN_ASSETS_FIRST,
        LOCAL_ONLY,
        LOCAL_FIRST,
        ONLINE
    }

    public static synchronized TBSOneManager getDefaultInstance(Context context) {
        TBSOneManager tBSOneManager;
        synchronized (TBSOneManager.class) {
            synchronized (a) {
                if (c == null) {
                    c = new d(context, "default");
                }
                tBSOneManager = c;
            }
        }
        return tBSOneManager;
    }

    public static int getInstalledComponentVersion(Context context, String str, String str2) {
        if (context == null) {
            return -2;
        }
        return f.a(context, str, str2);
    }

    public static TBSOneManager getInstance(Context context, String str) {
        TBSOneManager tBSOneManager;
        if (str.equals("default")) {
            return getDefaultInstance(context);
        }
        synchronized (b) {
            if (d == null) {
                d = new HashMap();
            }
            tBSOneManager = d.get(str);
            if (tBSOneManager == null) {
                tBSOneManager = new d(context, str);
                d.put(str, tBSOneManager);
            }
        }
        return tBSOneManager;
    }

    public static void setNeedReportEvent(boolean z) {
        a.a(z);
    }

    public abstract void cancelComponent(String str);

    public abstract void configure(String str, Object obj);

    public abstract String getBuildNumber();

    public abstract TBSOneDebugger getDebugger();

    public abstract File getInstalledComponentPath(String str);

    public abstract int[] getInstalledVersionCodesOfComponent(String str);

    public abstract TBSOneComponent getLoadedComponent(String str);

    public abstract TBSOneOnlineService getOnlineService();

    public abstract int getVersionCode();

    public abstract String getVersionName();

    public abstract void installComponent(String str, Bundle bundle, TBSOneCallback<File> tBSOneCallback);

    public abstract void installComponent(String str, TBSOneCallback<File> tBSOneCallback);

    public abstract File installComponentSync(String str, Bundle bundle, long j);

    public abstract boolean isComponentInstalled(String str);

    public abstract void loadComponentAsync(String str, Bundle bundle, TBSOneCallback<TBSOneComponent> tBSOneCallback);

    public abstract void loadComponentAsync(String str, TBSOneCallback<TBSOneComponent> tBSOneCallback);

    public abstract TBSOneComponent loadComponentSync(String str, long j);

    public abstract TBSOneComponent loadComponentSync(String str, Bundle bundle, long j);

    public abstract void setAutoUpdateEnabled(boolean z);

    public abstract void setDelegate(TBSOneDelegate tBSOneDelegate);

    public abstract void setPolicy(Policy policy);
}
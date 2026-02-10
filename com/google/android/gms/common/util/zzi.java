package com.google.android.gms.common.util;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;

public final class zzi {
    private static Boolean zzfyr;
    private static Boolean zzfys;
    private static Boolean zzfyt;
    private static Boolean zzfyu;
    private static Boolean zzfyv;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (com.google.android.gms.common.util.zzi.zzfys.booleanValue() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zza(Resources resources) {
        boolean z = false;
        if (resources == null) {
            return false;
        }
        if (zzfyr == null) {
            if (!((resources.getConfiguration().screenLayout & 15) > 3)) {
                if (zzfys == null) {
                    Configuration configuration = resources.getConfiguration();
                    zzfys = Boolean.valueOf((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600);
                }
            }
            z = true;
            zzfyr = Boolean.valueOf(z);
        }
        return zzfyr.booleanValue();
    }

    public static boolean zzci(Context context) {
        if (zzfyt == null) {
            zzfyt = Boolean.valueOf(zzp.zzalj() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return zzfyt.booleanValue();
    }

    public static boolean zzcj(Context context) {
        return (!zzp.isAtLeastN() || zzck(context)) && zzci(context);
    }

    public static boolean zzck(Context context) {
        if (zzfyu == null) {
            zzfyu = Boolean.valueOf(zzp.zzalk() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return zzfyu.booleanValue();
    }

    public static boolean zzcl(Context context) {
        if (zzfyv == null) {
            zzfyv = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return zzfyv.booleanValue();
    }
}
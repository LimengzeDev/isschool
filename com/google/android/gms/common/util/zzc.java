package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.internal.zzbed;

public final class zzc {
    private static PackageInfo zzaa(Context context, String str) {
        try {
            return zzbed.zzcr(context).getPackageInfo(str, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean zzab(Context context, String str) {
        "com.google.android.gms".equals(str);
        return (zzbed.zzcr(context).getApplicationInfo(str, 0).flags & 2097152) != 0;
    }

    public static int zzz(Context context, String str) {
        Bundle bundle;
        PackageInfo zzaa = zzaa(context, str);
        if (zzaa == null || zzaa.applicationInfo == null || (bundle = zzaa.applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }
}
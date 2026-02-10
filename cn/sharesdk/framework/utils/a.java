package cn.sharesdk.framework.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: CheckRomAll.java */
public class a {
    private static String a;
    private static String b;

    public static boolean a() {
        return a("MIUI");
    }

    public static boolean a(String str) {
        String str2 = a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String b2 = b("ro.miui.ui.version.name");
        b = b2;
        if (!TextUtils.isEmpty(b2)) {
            a = "MIUI";
        } else {
            String b3 = b("ro.build.version.emui");
            b = b3;
            if (!TextUtils.isEmpty(b3)) {
                a = "EMUI";
            } else {
                String b4 = b("ro.build.version.opporom");
                b = b4;
                if (!TextUtils.isEmpty(b4)) {
                    a = "OPPO";
                } else {
                    String b5 = b("ro.vivo.os.version");
                    b = b5;
                    if (!TextUtils.isEmpty(b5)) {
                        a = "VIVO";
                    } else {
                        String b6 = b("ro.smartisan.version");
                        b = b6;
                        if (!TextUtils.isEmpty(b6)) {
                            a = "SMARTISAN";
                        } else {
                            String str3 = Build.DISPLAY;
                            b = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                a = "FLYME";
                            } else {
                                b = EnvironmentCompat.MEDIA_UNKNOWN;
                                a = Build.MANUFACTURER.toUpperCase();
                            }
                        }
                    }
                }
            }
        }
        return a.equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        SSDKLog.b().a("CheckRomAll getProp finally catch " + e, new Object[0]);
                    }
                    return readLine;
                } catch (IOException e2) {
                    e = e2;
                    SSDKLog.b().a("CheckRomAll unable to read prop " + str + " ex " + e, new Object[0]);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            SSDKLog.b().a("CheckRomAll getProp finally catch " + e3, new Object[0]);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        SSDKLog.b().a("CheckRomAll getProp finally catch " + e4, new Object[0]);
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
    }
}
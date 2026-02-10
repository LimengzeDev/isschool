package cn.jiguang.bq;

import android.util.Log;
import cn.jiguang.internal.JConstants;

public class b {
    public static void a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        String str4;
        StringBuilder sb;
        try {
            if (cn.jiguang.a.a.g) {
                if (i == 2) {
                    str4 = "T";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i == 3) {
                    str4 = "D";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i == 4) {
                    str4 = "I";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i == 5) {
                    str4 = "W";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i == 6) {
                    str4 = "E";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                }
                c.a(str4, sb.toString(), str2, str3, null);
            }
            boolean z2 = false;
            try {
                z2 = JConstants.CMD_TO_PRINT_ALL_LOG;
            } catch (Throwable unused) {
            }
            if (!z2) {
                if (!JConstants.DEBUG_MODE && i < 5) {
                    return;
                }
                if ((z && i < 6) || !a(i)) {
                    return;
                }
            }
            if (i == 2) {
                Log.v("JIGUANG-" + str, "[" + str2 + "] " + str3);
            } else if (i == 3) {
                Log.d("JIGUANG-" + str, "[" + str2 + "] " + str3);
            } else if (i == 4) {
                Log.i("JIGUANG-" + str, "[" + str2 + "] " + str3);
            } else if (i == 5) {
                Log.w("JIGUANG-" + str, "[" + str2 + "] " + str3);
            } else if (i != 6) {
            } else {
                Log.e("JIGUANG-" + str, "[" + str2 + "] " + str3);
            }
        } catch (Throwable unused2) {
        }
    }

    private static boolean a(int i) {
        return i >= 2;
    }
}
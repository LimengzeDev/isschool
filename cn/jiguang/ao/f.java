package cn.jiguang.ao;

import android.text.TextUtils;

public class f {
    private static long a = 1;

    public static long a() {
        long j = a + 1;
        a = j;
        if (j >= 2147483647L) {
            a = 1L;
        }
        return a;
    }

    public static byte[] a(long j, String str) {
        cn.jiguang.bc.a aVar = new cn.jiguang.bc.a(20480);
        aVar.a(0);
        aVar.a(j);
        if (str != null && !TextUtils.isEmpty(str)) {
            aVar.a(cn.jiguang.ah.d.d(str));
        }
        return aVar.a();
    }
}
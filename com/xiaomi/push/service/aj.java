package com.xiaomi.push.service;

import android.text.TextUtils;

public class aj {
    private static long a = 0;

    /* renamed from: a  reason: collision with other field name */
    private static String f951a = "";

    public static String a() {
        if (TextUtils.isEmpty(f951a)) {
            f951a = com.xiaomi.push.bc.a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f951a);
        long j = a;
        a = 1 + j;
        sb.append(j);
        return sb.toString();
    }

    public static String b() {
        return com.xiaomi.push.bc.a(32);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 32) {
            return str;
        }
        try {
            return "BlockId_" + str.substring(8);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("Exception occurred when filtering registration packet id for log. " + e);
            return "UnexpectedId";
        }
    }
}
package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.TbsLogReport;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

public class r {
    private static r a;
    private boolean c = false;
    private Map<String, Long> b = new HashMap();

    private r() {
    }

    public static r a() {
        if (a == null) {
            synchronized (TbsLogReport.class) {
                if (a == null) {
                    a = new r();
                }
            }
        }
        return a;
    }

    private boolean a(long j) {
        return j <= 100000 && j > 0;
    }

    private long b(String str) {
        Long l = this.b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private String b() {
        long b = b("init_tbs_end") - b("init_tbs_Start");
        long b2 = b("preinit_finish") - b("preinit_start");
        long b3 = b("create_webview_end") - b("create_webview_start");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        if (!a(b)) {
            b = -1;
        }
        sb.append(b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        if (!a(b2)) {
            b2 = -1;
        }
        sb3.append(b2);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(sb4);
        if (!a(b3)) {
            b3 = -1;
        }
        sb5.append(b3);
        return sb5.toString();
    }

    private String c() {
        long b = b("init_tbs_end") - b("init_tbs_Start");
        long b2 = b("preinit_finish") - b("preinit_start");
        long b3 = b("create_webview_end") - b("create_webview_start");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append("initX5Environment: ");
        if (!a(b)) {
            b = -1;
        }
        sb.append(b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append("preInit: ");
        if (!a(b2)) {
            b2 = -1;
        }
        sb3.append(b2);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(sb4);
        sb5.append("webview: ");
        if (!a(b3)) {
            b3 = -1;
        }
        sb5.append(b3);
        return sb5.toString();
    }

    public void a(Context context) {
        if (this.c) {
            return;
        }
        TbsLog.i("TbsTimeRecorder", c());
        this.c = true;
        TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
        TbsLogReport.TbsLogInfo tbsLogInfo = tbsLogReport.tbsLogInfo();
        tbsLogInfo.setFailDetail(b());
        tbsLogReport.eventReport(TbsLogReport.EventType.TYPE_CORE_LOAD_PERFORMANCE, tbsLogInfo);
    }

    public void a(String str) {
        this.b.put(str, Long.valueOf(System.currentTimeMillis()));
    }
}
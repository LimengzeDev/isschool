package cn.jiguang.dy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import cn.jiguang.bj.f;
import cn.jiguang.bj.g;
import cn.jiguang.bj.j;
import cn.jiguang.internal.JConstants;
import com.alipay.sdk.packet.e;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static c a;
    private Boolean b;
    private Boolean c;
    private Boolean d;
    private SharedPreferences e;
    private boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a implements Runnable {
        private Context b;
        private cn.jiguang.bg.b c;
        private int d;

        public a(Context context, cn.jiguang.bg.b bVar, int i) {
            this.b = context;
            this.c = bVar;
            this.d = i;
        }

        private void a(Context context) {
            try {
                cn.jiguang.bi.b.b("PluginAnalytics", "[reportNow]:" + System.currentTimeMillis());
                File file = new File(cn.jiguang.bj.c.a(context), "dy_analysis");
                if (!file.exists()) {
                    cn.jiguang.bi.b.b("PluginAnalytics", "no event file to report");
                    return;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length != 0) {
                    for (File file2 : listFiles) {
                        if (!file2.getName().endsWith(".tmp")) {
                            cn.jiguang.bi.b.b("PluginAnalytics", "read event from file:" + file2.getAbsolutePath());
                            String a = cn.jiguang.bj.c.a(file2);
                            if (!TextUtils.isEmpty(a)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("itime", System.currentTimeMillis());
                                jSONObject.put(e.p, "sdk_stat");
                                jSONObject.put("events", new JSONArray(a));
                                f.a(context, JConstants.SDK_TYPE, 14, null, null, jSONObject.toString());
                                cn.jiguang.bj.c.a(file2, "");
                            }
                        }
                    }
                    synchronized (c.this.d) {
                        for (File file3 : listFiles) {
                            try {
                                String name = file3.getName();
                                if (name.endsWith(".tmp")) {
                                    file3.renameTo(new File(file3.getParentFile(), name.substring(0, name.length() - 4)));
                                }
                            } catch (Throwable th) {
                                cn.jiguang.bi.b.b("PluginAnalytics", "report file failed:" + th.getMessage());
                            }
                        }
                        c.this.b(context);
                    }
                    return;
                }
                cn.jiguang.bi.b.b("PluginAnalytics", "not found child event file to report");
            } catch (Throwable th2) {
                cn.jiguang.bi.b.g("PluginAnalytics", "report analysis error:" + th2.getMessage());
            }
        }

        private void a(Context context, List<cn.jiguang.bg.b> list) {
            String g;
            String jSONArray;
            try {
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < list.size(); i++) {
                    jSONArray2.put(new JSONObject(list.get(i).e()));
                }
                if (!c.this.c(context) || c.this.f) {
                    g = c.this.g(context);
                    jSONArray = jSONArray2.toString();
                } else {
                    g = c.this.g(context) + ".tmp";
                    jSONArray = jSONArray2.toString();
                }
                cn.jiguang.bj.c.a(context, g, jSONArray);
                cn.jiguang.bi.b.b("PluginAnalytics", "saveObjects finished");
            } catch (Throwable th) {
                cn.jiguang.bi.b.e("PluginAnalytics", "[saveObjects] failed:" + th.getMessage());
            }
        }

        private List<cn.jiguang.bg.b> b(Context context) {
            ArrayList arrayList = null;
            try {
                cn.jiguang.bi.b.b("PluginAnalytics", "loadObjects start");
                String a = cn.jiguang.bj.c.a(context, (!c.this.c(context) || c.this.f) ? c.this.g(context) : c.this.g(context) + ".tmp");
                if (TextUtils.isEmpty(a)) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(a);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            cn.jiguang.bg.b bVar = new cn.jiguang.bg.b();
                            bVar.a(jSONObject);
                            arrayList2.add(bVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        arrayList = arrayList2;
                        cn.jiguang.bi.b.e("PluginAnalytics", "[loadObjects] failed:" + th.getMessage());
                        cn.jiguang.bj.c.a(context, c.this.g(context), "");
                        return arrayList;
                    }
                } catch (Throwable unused) {
                    cn.jiguang.bj.c.a(context, c.this.g(context), "");
                }
                return arrayList2;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.b == null) {
                    return;
                }
                int i = this.d;
                if (i == 0 && this.c == null) {
                    cn.jiguang.bi.b.e("PluginAnalytics", "save event info is null");
                } else if (i == 1) {
                    if (c.this.f) {
                        cn.jiguang.bi.b.b("PluginAnalytics", "first need not report");
                    } else if (c.this.c(this.b)) {
                        a(this.b);
                    }
                } else {
                    synchronized (c.this.d) {
                        List<cn.jiguang.bg.b> b = b(this.b);
                        if (b == null) {
                            b = new ArrayList<>();
                        }
                        cn.jiguang.bi.b.b("PluginAnalytics", "will save event info:" + this.c.e());
                        if (b.contains(this.c)) {
                            cn.jiguang.bg.b bVar = b.get(b.indexOf(this.c));
                            bVar.a(this.c);
                            cn.jiguang.bi.b.b("PluginAnalytics", "just update,need not add:" + bVar.e());
                        } else {
                            b.add(this.c);
                        }
                        if (b.size() >= 200) {
                            b.remove(0);
                        }
                        a(this.b, b);
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.bi.b.e("PluginAnalytics", "saveAction failed:" + th.getMessage());
            }
        }
    }

    private c() {
        this.d = Boolean.TRUE;
        try {
            if (Class.forName("cn.jiguang.dy.FileLocker") != null) {
                this.d = FileLocker.fileLock;
            }
        } catch (Throwable unused) {
            cn.jiguang.bi.b.e("PluginAnalytics", "FileLocker not exist");
        }
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private boolean c(Context context, boolean z) {
        SharedPreferences f = f(context);
        boolean z2 = f.getBoolean("first_" + z, true);
        if (z2) {
            this.f = true;
            SharedPreferences.Editor edit = f(context).edit();
            edit.putBoolean("first_" + z, false).apply();
        }
        return z2;
    }

    private boolean d(Context context) {
        c(context, g.b(context));
        boolean z = f(context).getBoolean("plugin_report_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean valueOf = Boolean.valueOf(f(context).getBoolean("need_report", false));
        this.b = valueOf;
        return valueOf.booleanValue();
    }

    private boolean e(Context context) {
        boolean z = f(context).getBoolean("plugin_multi_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean valueOf = Boolean.valueOf(f(context).getBoolean("multi_process", false));
        this.c = valueOf;
        return valueOf.booleanValue();
    }

    private SharedPreferences f(Context context) {
        if (this.e == null) {
            this.e = context.getSharedPreferences("cn.jiguang.prefs", 0);
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g(Context context) {
        String d = j.d(g.a(context));
        if (TextUtils.isEmpty(d)) {
            return "dy_analysis" + File.separator + Process.myPid();
        }
        return "dy_analysis" + File.separator + d;
    }

    public void a(Context context) {
        try {
            cn.jiguang.bi.b.b("PluginAnalytics", "will [report]");
            if (d(context)) {
                f.a(context, JConstants.SDK_TYPE, 76, null, null, new a(context, null, 1));
            } else {
                cn.jiguang.bi.b.b("PluginAnalytics", "need not report");
            }
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("PluginAnalytics", "[report] failed:" + th.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
        r2.c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Context context, int i, int i2, cn.jiguang.bg.a aVar, int i3, String str) {
        String str2;
        try {
            if (d(context)) {
                String a2 = cn.jiguang.bf.a.a(i, 4);
                int i4 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                if (!TextUtils.isEmpty(a2)) {
                    try {
                        i4 = Integer.parseInt(a2);
                    } catch (Throwable unused) {
                    }
                }
                if (i2 <= i4 && aVar.k / 1000 == 1) {
                    cn.jiguang.bi.b.b("PluginAnalytics", "no plugin ,need not save event");
                    return;
                } else if (aVar != null) {
                    cn.jiguang.bg.b bVar = new cn.jiguang.bg.b(context, aVar, i, i2);
                    if (bVar.b() && !e(context)) {
                        str2 = "need not save event in sub process:" + bVar.f();
                    }
                    if (i3 == 1) {
                        bVar.d();
                    } else if (i3 == 2) {
                        bVar.a(str);
                    }
                    f.a(context, JConstants.SDK_TYPE, 76, null, null, new a(context, bVar, 0));
                    return;
                } else {
                    return;
                }
            }
            str2 = "need not save event";
            cn.jiguang.bi.b.b("PluginAnalytics", str2);
        } catch (Throwable th) {
            cn.jiguang.bi.b.b("PluginAnalytics", "onEvent:" + th.getMessage());
        }
    }

    public void a(Context context, boolean z) {
        cn.jiguang.bi.b.b("PluginAnalytics", "[setNeedReport] enable:" + z);
        this.b = Boolean.valueOf(z);
        f(context).edit().putBoolean("need_report", z).apply();
    }

    public void b(Context context) {
        f(context).edit().putLong("plugin_report_time_", System.currentTimeMillis()).apply();
    }

    public void b(Context context, boolean z) {
        cn.jiguang.bi.b.b("PluginAnalytics", "[setMultiProcessOpen] enable:" + z);
        this.c = Boolean.valueOf(z);
        f(context).edit().putBoolean("multi_process", z).apply();
    }

    public boolean c(Context context) {
        long j = f(context).getLong("plugin_report_time_", 0L);
        boolean z = j <= 0 || System.currentTimeMillis() > f(context).getLong("plugin_report_interval_", JConstants.DAY) + j;
        if (!z) {
            cn.jiguang.bi.b.b("PluginAnalytics", "no need report, last is " + cn.jiguang.bj.b.a(j));
        }
        return z;
    }
}
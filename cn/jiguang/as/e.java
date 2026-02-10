package cn.jiguang.as;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ah.a;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class e extends cn.jiguang.ah.b {
    private static e e;
    private Context a;
    private a b;
    private HashMap<String, Integer> c = new HashMap<>();
    private HashMap<String, Integer> d = new HashMap<>();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a {
        private String a;
        private String b;
        private boolean c;

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(boolean z) {
            this.c = z;
            return this;
        }

        public String a() {
            return this.b;
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public boolean b() {
            return this.c;
        }

        public String c() {
            return this.a;
        }
    }

    private String a(String str) {
        try {
            return str.split("\\|")[0];
        } catch (Throwable unused) {
            return str;
        }
    }

    private int b(String str) {
        HashMap<String, Integer> hashMap = this.c;
        if (hashMap != null && hashMap.size() != 0) {
            for (Map.Entry<String, Integer> entry : this.c.entrySet()) {
                if (entry.getKey().contains(str)) {
                    return entry.getValue().intValue();
                }
            }
        }
        return -1;
    }

    public static e d() {
        if (e == null) {
            synchronized (e.class) {
                if (e == null) {
                    e = new e();
                }
            }
        }
        return e;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JAppProbe";
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        if (System.currentTimeMillis() < cn.jiguang.ah.d.f(context) + 604800000) {
            cn.jiguang.w.a.b("JAppProbe", "can't probe because r time");
            return false;
        }
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        HashMap<String, Integer> hashMap;
        int i;
        HashMap<String, Integer> hashMap2;
        int i2;
        HashMap<String, Integer> hashMap3;
        int i3;
        if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAP_INFO)) {
            a aVar = this.b;
            if (aVar == null || TextUtils.isEmpty(aVar.a())) {
                cn.jiguang.w.a.b("JAppProbe", "not app probe, because config is null");
                return;
            }
            cn.jiguang.w.a.b("JAppProbe", "start probe, p idx: " + this.b.a());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str2 : this.b.a().split("&&")) {
                String[] split = str2.split(com.alipay.sdk.sys.a.b);
                if (split != null && split.length > 1) {
                    this.c.put(split[1], Integer.valueOf(Integer.parseInt(split[0])));
                }
            }
            ArrayList arrayList = new ArrayList();
            if (cn.jiguang.common.n.d.a(context, false, (Object) arrayList) instanceof List) {
                cn.jiguang.w.a.b("JAppProbe", "app probe by list");
                for (String str3 : this.c.keySet()) {
                    String a2 = a(str3);
                    if (arrayList.contains(a2)) {
                        hashMap3 = this.d;
                        i3 = 1;
                    } else {
                        hashMap3 = this.d;
                        i3 = 0;
                    }
                    hashMap3.put(a2, i3);
                }
            } else if (!this.b.b()) {
                cn.jiguang.w.a.b("JAppProbe", "app probe by dy activity");
                for (String str4 : this.c.keySet()) {
                    String a3 = a(str4);
                    if (cn.jiguang.ag.a.g(context, str4)) {
                        hashMap = this.d;
                        i = 1;
                    } else {
                        hashMap = this.d;
                        i = 0;
                    }
                    hashMap.put(a3, i);
                }
            } else if (cn.jiguang.common.n.d.c(context)) {
                cn.jiguang.w.a.b("JAppProbe", "app probe by launch intent");
                for (String str5 : this.c.keySet()) {
                    String a4 = a(str5);
                    if (cn.jiguang.ag.a.f(context, a4)) {
                        hashMap2 = this.d;
                        i2 = 1;
                    } else {
                        hashMap2 = this.d;
                        i2 = 0;
                    }
                    hashMap2.put(a4, i2);
                }
            } else {
                cn.jiguang.w.a.b("JAppProbe", "it can't probe app by launch intent, because no QUERY_ALL_PACKAGES permission on android R");
            }
            cn.jiguang.w.a.b("JAppProbe", "app probe completed and cost time: " + (System.currentTimeMillis() - currentTimeMillis));
            super.b(context, str);
        }
    }

    public String c(Context context) {
        String c = cn.jiguang.ao.e.c(context, "prb.catch");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        try {
            return new String(cn.jiguang.ap.b.a(c, a.C0008a.j, a.C0008a.k), "UTF-8");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JAppProbe", "readProbesFromCache failed, " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAP_INFO)) {
            if (this.d.size() == 0) {
                cn.jiguang.w.a.b("JAppProbe", "no probe data to report");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str2 : this.d.keySet()) {
                int b = b(str2);
                int intValue = this.d.get(str2).intValue();
                sb.append(b);
                sb.append(com.alipay.sdk.sys.a.b);
                sb.append(intValue);
                sb.append("|");
            }
            int length = sb.length();
            sb.delete(length - 1, length);
            cn.jiguang.w.a.b("JAppProbe", "probe data package ready and start to report, data: " + ((Object) sb));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", sb);
                cn.jiguang.ah.d.a(context, jSONObject, "app_probe");
                cn.jiguang.ah.d.a(context, (Object) jSONObject);
                this.d.clear();
                super.c(context, str);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JAppProbe", "report probe data failed, error: " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        return true;
    }

    public a e() {
        return this.b;
    }

    public void f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            cn.jiguang.ao.e.a(context, "prb.catch", cn.jiguang.ap.b.a(str.getBytes(), a.C0008a.j, a.C0008a.k));
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JAppProbe", "writeProbesToCache failed, " + th.getMessage());
        }
    }
}
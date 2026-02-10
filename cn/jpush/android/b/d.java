package cn.jpush.android.b;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.n.e;
import cn.jpush.android.n.f;
import org.json.JSONObject;

public class d {
    private static d a;
    private static final Object b = new Object();
    private c c;
    private f d;

    private d(Context context) {
        b(context);
    }

    public static d a(Context context) {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new d(context);
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        if (context == null) {
            Logger.dd("GeofenceManager", "context is null,init failed");
            return;
        }
        e.a().a(context);
        this.c = new a(context);
        this.d = new f(context);
    }

    public void a() {
        this.c.b();
    }

    public void a(int i) {
        e.a().a(i);
    }

    public void a(long j) {
        this.c.a(j);
    }

    public void a(long j, int i, cn.jpush.android.n.d dVar) {
        this.d.a(j, i, dVar);
    }

    public void a(b bVar) {
        Logger.dd("GeofenceManager", "recv geofence...");
        e.a().b(bVar);
    }

    public void a(cn.jpush.android.n.b bVar) {
        this.d.a(bVar);
    }

    public void a(String str) {
        e.a().a(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
        if (r3 == 1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
        if (r3 == 2) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
        cn.jpush.android.helper.Logger.w("GeofenceManager", "operation " + r1 + " not supported");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
        cn.jpush.android.n.e.a().a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        cn.jpush.android.n.e.a().a(r2, r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                return;
            }
            String optString = jSONObject2.optString("op");
            String optString2 = jSONObject2.optString("geofenceid");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                char c = 65535;
                int hashCode = optString.hashCode();
                if (hashCode != 96417) {
                    if (hashCode != 99339) {
                        if (hashCode == 116009 && optString.equals("upd")) {
                            c = 1;
                        }
                    } else if (optString.equals("del")) {
                        c = 2;
                    }
                } else if (optString.equals("add")) {
                    c = 0;
                }
                e.a().b(b.a(jSONObject2));
                return;
            }
            Logger.w("GeofenceManager", "json error: required key not found");
        } catch (Throwable th) {
            Logger.w("GeofenceManager", "json error:" + th);
        }
    }

    public void b() {
        this.c.a();
    }

    public void c() {
        this.d.a();
    }

    public void d() {
        this.d.b();
    }
}
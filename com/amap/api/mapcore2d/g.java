package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.mapcore2d.cr;
import com.amap.api.maps2d.MapsInitializer;
import org.json.JSONObject;

/* compiled from: AuthTask.java */
public class g extends Thread {
    private Context a;
    private y b;

    public g(Context context, y yVar) {
        this.a = context;
        this.b = yVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (MapsInitializer.getNetworkEnable()) {
                cw.a().a(this.a);
                da a = cm.a();
                cr.a a2 = cr.a(this.a, a, "002" + com.alipay.sdk.util.i.b + "11K" + com.alipay.sdk.util.i.b + "001" + com.alipay.sdk.util.i.b + "145", null);
                if (cr.a != 1) {
                    Message obtainMessage = this.b.getMainHandler().obtainMessage();
                    obtainMessage.what = 2;
                    if (a2.a != null) {
                        obtainMessage.obj = a2.a;
                    }
                    this.b.getMainHandler().sendMessage(obtainMessage);
                }
                if (a2 != null) {
                    if (a2.x != null) {
                        cm.a().a(a2.x.a);
                    }
                    if (!db.b(this.a) && a2.A != null) {
                        new cz(this.a, "2dmap", a2.A.a, a2.A.b).a();
                    }
                    if (a2.t != null) {
                        JSONObject jSONObject = a2.t;
                        int i = q.q;
                        if (jSONObject.has("t")) {
                            i = jSONObject.getInt("t");
                        }
                        bg.a().b("period_day", i);
                        if (jSONObject.has("able")) {
                            boolean a3 = cr.a(jSONObject.getString("able"), false);
                            bg.a();
                            bg.b("UpdateDataActiveEnable", a3);
                            MapsInitializer.setUpdateDataActiveEnable(a3);
                        }
                        if (jSONObject.has("oi")) {
                            q.a(cr.a(jSONObject.getString("oi"), false));
                        }
                    }
                }
                if (a2 != null && a2.y != null) {
                    cr.a.d dVar = a2.y;
                    if (dVar != null) {
                        String str = dVar.b;
                        String str2 = dVar.a;
                        String str3 = dVar.c;
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            new dz(this.a, new ea(str2, str, str3, a2.a()), cm.a()).a();
                        }
                        new dz(this.a, null, cm.a()).a();
                    } else {
                        new dz(this.a, null, cm.a()).a();
                    }
                }
                q.p = a;
                Cdo.a(this.a, a);
                interrupt();
            }
        } catch (Throwable th) {
            interrupt();
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
        }
    }
}
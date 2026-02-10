package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

public class gb implements XMPushService.n {
    private static boolean a = false;

    /* renamed from: a  reason: collision with other field name */
    private int f518a;

    /* renamed from: a  reason: collision with other field name */
    private Context f519a;
    private boolean b;

    public gb(Context context) {
        this.f519a = context;
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a  reason: collision with other method in class */
    public void mo423a() {
        a(this.f519a);
        if (this.b && a()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            gf a2 = ge.a(this.f519a).a();
            if (!a(a2)) {
                com.xiaomi.channel.commonutils.logger.b.m14a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
                return;
            }
            a = true;
            gc.a(this.f519a, a2);
        }
    }

    private void a(Context context) {
        this.b = com.xiaomi.push.service.ah.a(context).a(gl.TinyDataUploadSwitch.a(), true);
        int a2 = com.xiaomi.push.service.ah.a(context).a(gl.TinyDataUploadFrequency.a(), 7200);
        this.f518a = a2;
        this.f518a = Math.max(60, a2);
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f519a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f518a);
    }

    private boolean a(gf gfVar) {
        if (!av.m117a(this.f519a) || gfVar == null || TextUtils.isEmpty(a(this.f519a.getPackageName())) || !new File(this.f519a.getFilesDir(), "tiny_data.data").exists() || a) {
            return false;
        }
        return !com.xiaomi.push.service.ah.a(this.f519a).a(gl.ScreenOnOrChargingTinyDataUploadSwitch.a(), false) || i.m582a(this.f519a) || i.m585b(this.f519a);
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f519a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    public static void a(boolean z) {
        a = z;
    }
}
package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.af;
import com.xiaomi.push.bx;
import java.lang.ref.WeakReference;

public class bo {
    private static volatile bo a;

    /* renamed from: a  reason: collision with other field name */
    private Context f181a;

    /* renamed from: a  reason: collision with other field name */
    private by f183a;

    /* renamed from: a  reason: collision with other field name */
    private bz f184a;
    private String e;
    private String f;

    /* renamed from: a  reason: collision with other field name */
    private final String f185a = "push_stat_sp";

    /* renamed from: b  reason: collision with other field name */
    private final String f186b = "upload_time";

    /* renamed from: c  reason: collision with other field name */
    private final String f187c = "delete_time";
    private final String d = "check_time";

    /* renamed from: a  reason: collision with other field name */
    private af.a f182a = new af.a() { // from class: com.xiaomi.push.bo.1
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo149a() {
            return "10052";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
            if (bo.this.f184a != null) {
                bo.this.f184a.a(bo.this.f181a);
                bo.this.b("upload_time");
            }
        }
    };
    private af.a b = new af.a() { // from class: com.xiaomi.push.bo.2
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo149a() {
            return "10054";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
            bx.a(bo.this.f181a).a(new bq(bo.this.c(), new WeakReference(bo.this.f181a)));
            bo.this.b("check_time");
        }
    };
    private af.a c = new af.a() { // from class: com.xiaomi.push.bo.3
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo149a() {
            return "10053";
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bo.this.f184a != null) {
                bo.this.f184a.b(bo.this.f181a);
                bo.this.b("delete_time");
            }
        }
    };

    private bo(Context context) {
        this.f181a = context;
    }

    public static bo a(Context context) {
        if (a == null) {
            synchronized (bo.class) {
                if (a == null) {
                    a = new bo(context);
                }
            }
        }
        return a;
    }

    private boolean a() {
        return com.xiaomi.push.service.ah.a(this.f181a).a(gl.StatDataSwitch.a(), true);
    }

    public void a(bx.a aVar) {
        bx.a(this.f181a).a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor edit = this.f181a.getSharedPreferences("push_stat_sp", 0).edit();
        edit.putLong(str, System.currentTimeMillis());
        p.a(edit);
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f183a != null) {
            if (bool.booleanValue()) {
                this.f183a.a(this.f181a, str2, str);
            } else {
                this.f183a.b(this.f181a, str2, str);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m157a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(ca.a(this.f181a, str));
        }
    }

    public void a(gk gkVar) {
        if (a() && com.xiaomi.push.service.az.a(gkVar.e())) {
            a(bu.a(this.f181a, c(), gkVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f181a.getDatabasePath(bp.f189a).getAbsolutePath();
    }
}
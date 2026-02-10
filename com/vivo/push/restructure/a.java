package com.vivo.push.restructure;

import android.content.Context;
import com.vivo.push.k;
import com.vivo.push.restructure.a.a.d;
import com.vivo.push.restructure.b.b;
import com.vivo.push.restructure.b.f;
import com.vivo.push.util.y;
import com.vivo.push.z;

/* compiled from: PushClientController.java */
public final class a {
    private Context a;
    private com.vivo.push.restructure.c.a b;
    private d c;
    private com.vivo.push.restructure.b.a d;
    private b e;
    private com.vivo.push.c.a f;
    private k g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PushClientController.java */
    /* renamed from: com.vivo.push.restructure.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class C0058a {
        static a a = new a((byte) 0);
    }

    /* synthetic */ a(byte b) {
        this();
    }

    private a() {
    }

    public static a a() {
        return C0058a.a;
    }

    public final synchronized void a(Context context) {
        if (context == null) {
            return;
        }
        if (this.a == null) {
            if (context != null) {
                this.a = context;
            }
            this.d = new com.vivo.push.restructure.b.d(new y(context));
            this.b = new com.vivo.push.restructure.c.b(this.d);
            this.c = new d();
            this.e = new f();
            this.f = new com.vivo.push.c.a(context);
            this.g = new z(this.f, e());
        }
    }

    public final synchronized Context b() {
        return this.a;
    }

    public final com.vivo.push.restructure.c.a c() {
        return this.b;
    }

    public final d d() {
        return this.c;
    }

    public final synchronized com.vivo.push.restructure.b.a e() {
        return this.d;
    }

    public final b f() {
        return this.e;
    }

    public final com.vivo.push.c.a g() {
        return this.f;
    }

    public final k h() {
        return this.g;
    }
}
package com.mob.mgs.impl;

import android.text.TextUtils;
import com.mob.tools.network.NetCommunicator;
import java.util.HashMap;

public class f {
    private static volatile f a;
    private volatile String c;
    private volatile boolean e;
    private volatile String f;
    private volatile boolean b = false;
    private byte[] d = new byte[0];

    private f() {
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.mob.mgs.impl.f$1] */
    public void b() {
        if (!this.b) {
            new h() { // from class: com.mob.mgs.impl.f.1
                @Override // com.mob.tools.utils.j
                protected void a() throws Throwable {
                    e.a().a("MgsGlobal init: start");
                    f.this.f();
                    f.this.b = true;
                    e.a().a("MgsGlobal init: done");
                }
            }.start();
        } else {
            e.a().a("MgsGlobal already initialized");
        }
    }

    public String c() {
        if (TextUtils.isEmpty(this.c)) {
            e.a().b("WARNING: getDuidQuick got null!");
        }
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        HashMap<String, Object> b;
        if (TextUtils.isEmpty(this.c)) {
            synchronized (this.d) {
                if (TextUtils.isEmpty(this.c) && (b = com.mob.commons.e.b(null)) != null) {
                    this.c = (String) b.get(NetCommunicator.KEY_DUID);
                    this.e = ((Boolean) b.get(NetCommunicator.KEY_IS_MODIFIED)).booleanValue();
                    this.f = (String) b.get(NetCommunicator.KEY_DUID_PREVIOUS);
                    e a2 = e.a();
                    a2.a("MC Global -> duid: " + this.c + ", duidPre: " + this.f + ", isModified: " + this.e);
                }
            }
        }
        return this.c;
    }
}
package cn.jiguang.bv;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.nio.ByteBuffer;

public class h extends cn.jiguang.cm.b {
    public boolean a;
    private Context b;
    private cn.jiguang.ca.a c;
    private boolean d = false;

    static {
        cn.jiguang.bt.b.a("NetworkingClient");
    }

    public h(Context context) {
        this.b = context;
        this.c = c.d(context) ? new cn.jiguang.ca.b(8128, 20) : new cn.jiguang.ca.c(8128, 20);
        this.h = "NetworkingClient";
    }

    private void a(ByteBuffer byteBuffer) {
        cn.jiguang.bt.b.a(new q(this.b, byteBuffer.array()), new int[0]);
    }

    private boolean a(int i) {
        int i2;
        if (this.a) {
            return false;
        }
        if (i <= 0) {
            cn.jiguang.bq.d.d("NetworkingClient", "login error,retry login too many times");
            f();
            i2 = 4;
        } else {
            cn.jiguang.bq.d.c("NetworkingClient", "loginTimes:" + i);
            if (!e()) {
                return false;
            }
            String c = cn.jiguang.cf.b.a().c(this.c.h, this.c.i, this.c.g);
            int a = c.a(this.b, this.c);
            cn.jiguang.cf.b.a().f(c, a);
            if (a >= 0) {
                if (a <= 0) {
                    cn.jiguang.bx.h.a().a(this.b, "tcp_a10", null);
                    return true;
                }
                f();
                if (a == 108) {
                    cn.jiguang.bt.b.a(this.b);
                    return a(i - 1);
                }
                b(a);
                return false;
            }
            i2 = 2;
        }
        c(i2);
        return false;
    }

    private boolean a(Context context) {
        String str;
        cn.jiguang.bq.d.c("NetworkingClient", "google:false");
        cn.jiguang.cc.a.a(context);
        try {
            this.c = new j(k.a(context)).a(this);
        } catch (Exception e) {
            if (e instanceof cn.jiguang.bx.f) {
                cn.jiguang.bq.d.j("NetworkingClient", "connect failed, errCode: " + ((cn.jiguang.bx.f) e).a());
            }
            this.d = true;
            c(1);
            str = "sis and connect failed:" + e;
        }
        if (a(2)) {
            return true;
        }
        str = "login failed";
        cn.jiguang.bq.d.i("NetworkingClient", str);
        return false;
    }

    private void b(int i) {
        cn.jiguang.bq.d.a("NetworkingClient", "Action - onLoginFailed - respCode:" + i);
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", i);
        cn.jiguang.bx.h.a().a(this.b, "tcp_a12", bundle);
    }

    private void c(int i) {
        cn.jiguang.bq.d.d("NetworkingClient", "Action - closeConnection");
        cn.jiguang.f.i.a(this.c);
        Bundle bundle = new Bundle();
        bundle.putBoolean("connect_state", this.d);
        cn.jiguang.bx.h.a().a(this.b, "tcp_a19", bundle);
        cn.jiguang.cf.b.a().a(this.c.h, this.c.i, this.c.g, i);
    }

    private boolean e() {
        if (!cn.jiguang.d.b.a(this.b) || TextUtils.isEmpty(cn.jiguang.d.a.i(this.b))) {
            String b = cn.jiguang.cf.b.a().b(this.c.h, this.c.i, this.c.g);
            int b2 = c.b(this.b, this.c);
            cn.jiguang.cf.b.a().e(b, b2);
            if (b2 == 0) {
                cn.jiguang.bx.h.a().a(this.b, "tcp_a11", null);
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("resCode", b2);
            cn.jiguang.bx.h.a().a(this.b, "tcp_a13", bundle);
            f();
            c(3);
            return false;
        }
        return true;
    }

    private void f() {
        c.b(this.b);
    }

    @Override // cn.jiguang.cm.b
    public void a() {
        cn.jiguang.bq.d.g("NetworkingClient", "Begin to run in ConnectingThread - id:" + Thread.currentThread().getId());
        try {
        } catch (Throwable th) {
            cn.jiguang.bq.d.f("NetworkingClient", "run exception", th);
        }
        if (!a(this.b)) {
            cn.jiguang.bq.d.d("NetworkingClient", "prepare Push Channel failed , returned");
            return;
        }
        while (!this.a) {
            cn.jiguang.bq.d.e("NetworkingClient", "Network listening...");
            try {
                ByteBuffer a = this.c.a();
                a(a);
                cn.jiguang.bq.d.d("NetworkingClient", "Received bytes - len:" + a.array().length + ", pkg:" + cn.jiguang.f.a.c(this.b));
            } catch (cn.jiguang.bx.f e) {
                cn.jiguang.bq.d.k("NetworkingClient", " recv failed with error:" + e + " ,No Break!!");
            }
        }
        if (this.a) {
            cn.jiguang.bq.d.d("NetworkingClient", "Break receiving by wantStop");
        }
        c(1);
    }

    public synchronized void b() {
        try {
            cn.jiguang.cm.d.a("TCP_CONN_TASK", this);
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("NetworkingClient", "execute networkingClient exception :" + th);
        }
    }

    public synchronized void c() {
        cn.jiguang.bq.d.d("NetworkingClient", "Action - stop");
        cn.jiguang.f.i.a(this.c);
        this.a = true;
        cn.jiguang.cm.d.a("TCP_CONN_TASK");
    }

    public cn.jiguang.ca.a d() {
        return this.c;
    }
}
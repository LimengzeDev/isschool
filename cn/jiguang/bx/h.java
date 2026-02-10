package cn.jiguang.bx;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class h {
    private static volatile h j;
    private static final Object k = new Object();
    private cn.jiguang.bv.h a;
    private int b;
    private int c;
    private long g;
    private boolean h;
    private Context l;
    private boolean d = false;
    private int e = 0;
    private int f = 0;
    private boolean m = false;
    private final AtomicBoolean n = new AtomicBoolean(false);
    private cn.jiguang.cb.a o = new cn.jiguang.cb.a() { // from class: cn.jiguang.bx.h.1
        @Override // cn.jiguang.cb.a
        public void a(Message message) {
            h hVar;
            Context context;
            String str;
            Bundle bundle;
            boolean z;
            if (message != null) {
                int i = message.what;
                if (i == 1011) {
                    hVar = h.this;
                    context = hVar.l;
                    str = "tcp_a14";
                } else if (i != 1022) {
                    if (i == 2000) {
                        k.a().a(h.this.l);
                        return;
                    }
                    switch (i) {
                        case 1004:
                            bundle = new Bundle();
                            z = true;
                            break;
                        case 1005:
                            bundle = new Bundle();
                            z = false;
                            break;
                        case 1006:
                        case 1007:
                            hVar = h.this;
                            context = hVar.l;
                            str = "tcp_a2";
                            break;
                        default:
                            return;
                    }
                    bundle.putBoolean("force", z);
                    h hVar2 = h.this;
                    hVar2.a(hVar2.l, "tcp_a16", bundle);
                    return;
                } else {
                    hVar = h.this;
                    context = hVar.l;
                    str = "tcp_a17";
                }
                hVar.a(context, str, null);
            }
        }
    };
    private boolean p = false;
    private int q = 0;
    private int r = 0;
    private boolean i = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends cn.jiguang.cm.b {
        private Context b;
        private String c;
        private Bundle d;

        public a(Context context, String str, Bundle bundle) {
            this.b = context;
            this.c = str;
            this.d = bundle;
            this.h = "TcpManager";
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            h hVar;
            long j;
            try {
                if (!this.c.equals("tcp_a1")) {
                    if (!this.c.equals("tcp_a3") && !this.c.equals("tcp_a4") && !this.c.equals("tcp_a20")) {
                        if (this.c.equals("tcp_a5")) {
                            Bundle bundle = this.d;
                            if (bundle != null) {
                                byte[] byteArray = bundle.getByteArray("body");
                                int i = this.d.getInt("cmd", -1);
                                int i2 = this.d.getInt("ver", -1);
                                long j2 = this.d.getLong("rid", -1L);
                                String string = this.d.getString("sdk_type");
                                long j3 = this.d.getLong(com.alipay.sdk.data.a.i);
                                cn.jiguang.bq.d.c("JCoreTCPManager", "send quest,cmd:" + i + ",ver:" + i2 + ",rid:" + j2 + ",body size:" + byteArray.length);
                                if (i >= 0 && i2 >= 0 && j2 >= 0 && !TextUtils.isEmpty(string)) {
                                    j.a().a(this.b, j2, i, i2, byteArray, string, j3);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.c.equals("tcp_a19")) {
                            Bundle bundle2 = this.d;
                            if (bundle2 != null) {
                                h.this.d = bundle2.getBoolean("connect_state", false);
                            }
                            h.this.l();
                            return;
                        } else if (this.c.equals("tcp_a11")) {
                            cn.jiguang.bq.d.d("JCoreTCPManager", "resgiter success:" + cn.jiguang.d.a.b(this.b));
                            cn.jiguang.f.a.g(this.b);
                            b a = b.a();
                            Context context = this.b;
                            a.a(context, 0, 0, cn.jiguang.d.a.b(context));
                            e.a(this.b, "on_register", null);
                            return;
                        } else if (this.c.equals("tcp_a10")) {
                            h.this.j();
                            return;
                        } else if (this.c.equals("tcp_a9")) {
                            h.this.d(this.b);
                            return;
                        } else if (this.c.equals("tcp_a8")) {
                            h.this.b(this.b);
                            return;
                        } else if (this.c.equals("tcp_a2")) {
                            g.a().a(this.b, false);
                            h.this.a(this.d);
                            return;
                        } else if (this.c.equals("tcp_a13")) {
                            cn.jiguang.bq.d.d("JCoreTCPManager", "resgiter failed");
                            Bundle bundle3 = this.d;
                            if (bundle3 != null) {
                                int i3 = bundle3.getInt("resCode", 0);
                                h.this.c = i3;
                                cn.jiguang.bv.c.a(this.b, i3);
                                return;
                            }
                            return;
                        } else if (this.c.equals("tcp_a12")) {
                            cn.jiguang.bq.d.d("JCoreTCPManager", "login failed");
                            Bundle bundle4 = this.d;
                            if (bundle4 != null) {
                                h.this.a(bundle4.getInt("resCode", 0));
                                return;
                            }
                            return;
                        } else if (this.c.equals("tcp_a14")) {
                            hVar = h.this;
                        } else if (this.c.equals("tcp_a15")) {
                            h.this.b(this.d);
                            return;
                        } else if (this.c.equals("tcp_a16")) {
                            h.this.c(this.d);
                            return;
                        } else if (this.c.equals("tcp_a17")) {
                            h.this.q();
                            return;
                        } else if (this.c.equals("tcp_a18")) {
                            h.this.s();
                            return;
                        } else if (this.c.equals("tcp_a6")) {
                            Bundle bundle5 = this.d;
                            if (bundle5 != null) {
                                long j4 = bundle5.getLong("rid", -1L);
                                if (j4 > 0) {
                                    j.a().b(this.b, j4);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.c.equals("tcp_a7")) {
                            Bundle bundle6 = this.d;
                            if (bundle6 != null) {
                                long j5 = bundle6.getLong("rid", -1L);
                                if (j5 > 0) {
                                    j.a().a(this.b, j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (this.c.equals("tcp_a21")) {
                            h.this.k();
                            return;
                        } else if (this.c.equals("tcp_a22")) {
                            h.this.b();
                            return;
                        } else if (this.c.equals("tcp_a23")) {
                            h.this.c(this.b);
                            return;
                        } else if (!this.c.equals("tcp_a24")) {
                            return;
                        } else {
                            h.this.m();
                            h.this.c = 0;
                            h.this.b = 0;
                            hVar = h.this;
                        }
                    }
                    if (h.this.a != null) {
                        if (h.this.a.d() != null) {
                            byte[] byteArray2 = this.d.getByteArray("body");
                            int i4 = this.d.getInt("cmd", -1);
                            int i5 = this.d.getInt("ver", -1);
                            long j6 = this.d.getLong("rid", -1L);
                            String string2 = this.d.getString("sdk_type");
                            cn.jiguang.bq.d.c("JCoreTCPManager", "send data,cmd:" + i4 + ",ver:" + i5 + ",rid:" + j6 + ",body size:" + byteArray2.length);
                            if (i4 >= 0 && i5 >= 0 && j6 >= 0) {
                                if (this.c.equals("tcp_a3")) {
                                    j.a().a(this.b, j6, i4, i5, byteArray2, string2);
                                    return;
                                }
                                if (this.c.equals("tcp_a20")) {
                                    long j7 = this.d.getLong("uid", 0L);
                                    if (j7 == 0) {
                                        cn.jiguang.bq.d.i("JCoreTCPManager", "share response uid is 0");
                                        return;
                                    }
                                    j = j7;
                                } else {
                                    j = 0;
                                }
                                h.a().c().d().a(cn.jiguang.bz.b.a(this.b, i4, i5, j6, byteArray2, j));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    cn.jiguang.bq.d.c("JCoreTCPManager", "send data failed:tcp breaked,will restart");
                    hVar = h.this;
                } else if (h.this.a != null) {
                    return;
                } else {
                    hVar = h.this;
                }
                hVar.o();
            } catch (Throwable th) {
                cn.jiguang.bq.d.j("JCoreTCPManager", "tcp action failed:" + th.getMessage());
            }
        }
    }

    private h() {
    }

    public static h a() {
        if (j == null) {
            synchronized (k) {
                if (j == null) {
                    j = new h();
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.b = i;
        if (i == 1012) {
            cn.jiguang.bv.c.a(this.l);
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        cn.jiguang.bq.d.c("JCoreTCPManager", "handleStop...");
        if (((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.M())).booleanValue()) {
            cn.jiguang.bq.d.d("JCoreTCPManager", "tcp already stoped");
        } else if (!b.a().a(0)) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "Action: handleStopPush - can't stop tcp");
        } else {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.M().a((cn.jiguang.g.a<Boolean>) true));
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context) {
        cn.jiguang.bq.d.c("JCoreTCPManager", "handleUnRegister...");
        if (!((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.y())).booleanValue()) {
            cn.jiguang.bq.d.d("JCoreTCPManager", "tcp already stoped");
        } else if (!b.a().a(0)) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "Action: handleUnRegister - can't stop tcp");
        } else {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.y().a((cn.jiguang.g.a<Boolean>) false));
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Bundle bundle) {
        String str;
        if (this.n.get()) {
            str = "isBeating, skip this time";
        } else {
            if ((bundle != null ? bundle.getBoolean("force", false) : false) || !p()) {
                cn.jiguang.bq.d.d("JCoreTCPManager", "Send heart beat");
                cn.jiguang.cb.b.a().b(1005);
                if (this.h) {
                    r();
                    return;
                } else {
                    cn.jiguang.bq.d.c("JCoreTCPManager", "socket is closed or push isn't login");
                    return;
                }
            }
            str = "No need to rtc, Because it have succeed recently";
        }
        cn.jiguang.bq.d.c("JCoreTCPManager", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context) {
        String str;
        cn.jiguang.bq.d.c("JCoreTCPManager", "handleResume...");
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.M().a((cn.jiguang.g.a<Boolean>) false));
        if (this.h) {
            str = "[handleResume] is loggedin";
        } else if (this.a == null) {
            o();
            return;
        } else {
            str = "[handleResume] tcp is connecting...";
        }
        cn.jiguang.bq.d.c("JCoreTCPManager", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - onLoggedIn");
        if (!this.h) {
            this.h = true;
            b.a().a(this.l, 1, 0, "success");
        }
        b();
        this.e = 0;
        this.f = 0;
        cn.jiguang.bq.d.c("JCoreTCPManager", "Force to send 12s heartbeat after login");
        cn.jiguang.a.a.a(this.l, true, 12000L);
        e.a(this.l, "on_logged", null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("login", true);
        e.a(this.l, "periodtask", bundle);
        if (k()) {
            cn.jiguang.cb.b.a().b(2000, 2000L, this.o);
            cn.jiguang.e.a.b().a(this.l);
            j.a().a(this.l);
            g.a().a(this.l, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        if (cn.jiguang.bk.c.a().a(this.l) || k.a().b(this.l)) {
            return true;
        }
        cn.jiguang.bq.d.c("JCoreTCPManager", "not keep tcp");
        this.i = false;
        m();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - onDisconnected");
        if (this.h) {
            this.h = false;
            b.a().a(this.l, -1, -1, "push connect break");
        }
        if (this.a == null && ((Boolean) cn.jiguang.g.b.a(this.l, cn.jiguang.g.a.M())).booleanValue()) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "push already stopped!!!");
            return;
        }
        this.f = 0;
        m();
        n();
        this.e++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        cn.jiguang.bv.h hVar = this.a;
        if (hVar == null) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "tcp has stopeed");
            return;
        }
        hVar.c();
        this.a = null;
    }

    private void n() {
        String str;
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - retryConnect - disconnectedTimes:" + this.e);
        if (!cn.jiguang.f.a.e(this.l.getApplicationContext())) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "[retryConnect] network is not connect");
        } else if (this.c > 0) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "[retryConnect] registerErrCode >0,registerErrCode:" + this.c);
        } else {
            int d = cn.jiguang.f.a.d(this.l.getApplicationContext());
            int pow = (int) (Math.pow(2.0d, this.e) * 3.0d * 1000.0d);
            int f = f();
            int i = (f * 1000) / 2;
            if (pow > i) {
                pow = i;
            }
            cn.jiguang.bq.d.c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.e + ",chargedLever:" + d + ",heartbeatInterval:" + f + ",delayTime:" + pow);
            if (d != 1 ? this.e >= 5 : this.e >= 30) {
                if (cn.jiguang.bv.c.d(this.l.getApplicationContext()) && this.d) {
                    cn.jiguang.bq.d.c("JCoreTCPManager", "tcp ssl retry connect times use up, use no ssl retry again.");
                    cn.jiguang.bv.c.a(false);
                    this.e = 0;
                    cn.jiguang.cb.b.a().b(1011, pow, this.o);
                    return;
                }
                str = "Give up to retry connect.";
            } else if (!cn.jiguang.cb.b.a().a(1011)) {
                cn.jiguang.cb.b.a().b(1011, pow, this.o);
                return;
            } else {
                str = "Already has MSG_RESTART_CONN";
            }
            cn.jiguang.bq.d.c("JCoreTCPManager", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o() {
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - restartNetworkingClient, pid:" + Process.myPid());
        if (!this.i) {
            cn.jiguang.bq.d.h("JCoreTCPManager", "need not keep tcp,next start app will re login");
        } else if (!cn.jiguang.f.a.e(this.l.getApplicationContext())) {
            cn.jiguang.bq.d.h("JCoreTCPManager", "No network connection. Give up to start connection thread.");
        } else if (((Boolean) cn.jiguang.g.b.a(this.l, cn.jiguang.g.a.M())).booleanValue()) {
            cn.jiguang.bq.d.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by active");
        } else if (!((Boolean) cn.jiguang.g.b.a(this.l, cn.jiguang.g.a.y())).booleanValue()) {
            cn.jiguang.bq.d.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by ups.unregister");
        } else {
            int i = this.c;
            if (i != 1005 && i != 1006 && i != 1008 && i != 1009) {
                if (this.b == 102) {
                    cn.jiguang.bq.d.k("JCoreTCPManager", "login failed:102,give up start connection thread.reset from next app start");
                    return;
                } else if (this.a != null) {
                    cn.jiguang.bq.d.d("JCoreTCPManager", "NetworkingClient is running");
                    return;
                } else {
                    cn.jiguang.bv.h hVar = new cn.jiguang.bv.h(this.l.getApplicationContext());
                    this.a = hVar;
                    hVar.b();
                    return;
                }
            }
            cn.jiguang.bq.d.c("JCoreTCPManager", "[restartNetworkingClient] registerErrCode >0,registerErrCode:" + this.c);
            b.a().a(this.l, AMapException.CODE_AMAP_SERVICE_MAINTENANCE, this.c, "");
        }
    }

    private boolean p() {
        int i = this.q;
        long currentTimeMillis = System.currentTimeMillis() - this.g;
        return i > 0 ? currentTimeMillis < ((long) (this.q + (-4))) * 1000 : currentTimeMillis < 18000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.n.set(false);
        this.f++;
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - onHeartbeatTimeout - timeoutTimes:" + this.f);
        cn.jiguang.bq.d.b("JCoreTCPManager", "============================================================");
        if (this.a != null && !this.h) {
            cn.jiguang.bq.d.d("JCoreTCPManager", "Is connecting now. Give up to retry.");
        } else if (!this.h || this.f > 1) {
            m();
            n();
        } else {
            cn.jiguang.bq.d.d("JCoreTCPManager", "Already logged in. Give up to retry.");
            cn.jiguang.cb.b.a().b(1005, 5000L, this.o);
        }
    }

    private void r() {
        this.n.set(true);
        cn.jiguang.cb.b.a().b(1022);
        Long valueOf = Long.valueOf(cn.jiguang.bv.c.c(this.l));
        long f = cn.jiguang.d.a.f(this.l);
        int i = cn.jiguang.bt.b.b;
        cn.jiguang.bq.d.c("JCoreTCPManager", "heartbeat - juid:" + f + ", flag:1 ,userType:" + i);
        byte[] a2 = cn.jiguang.bz.b.a(this.l, cn.jiguang.bz.b.a(valueOf.longValue(), JConstants.tcpSessionId, f, (short) 1, i));
        if (a2 != null) {
            this.a.d().a(a2);
        } else {
            cn.jiguang.bq.d.j("JCoreTCPManager", "send hb failed:sendData is null");
        }
        cn.jiguang.cb.b.a().b(1022, 10000L, this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        cn.jiguang.bq.d.d("JCoreTCPManager", "Action - onHeartbeatSucceed");
        b.a().a(this.l, 19, 0, "ack success");
    }

    public synchronized void a(Context context) {
        if (this.m) {
            return;
        }
        if (context == null) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "init context is null");
            return;
        }
        cn.jiguang.bq.d.c("JCoreTCPManager", "init tcp manager...");
        this.l = context.getApplicationContext();
        cn.jiguang.bt.b.a("JCoreTCPManager");
        cn.jiguang.cb.b.a().a(this.l);
        g.a().a(context, true);
        this.m = true;
    }

    public void a(Context context, String str, Bundle bundle) {
        a(context);
        cn.jiguang.bt.b.b(new a(context, str, bundle), new int[0]);
    }

    public void a(Bundle bundle) {
        long j2;
        if (((Boolean) cn.jiguang.g.b.a(this.l, cn.jiguang.g.a.M())).booleanValue()) {
            cn.jiguang.bq.d.d("JCoreTCPManager", "[rtc] tcp has close by active");
            return;
        }
        boolean z = true;
        if (bundle != null) {
            z = bundle.getBoolean("force", true);
            j2 = bundle.getLong("delay_time", 0L);
        } else {
            j2 = 0;
        }
        if (this.a == null) {
            o();
            return;
        }
        if (j2 <= 0) {
            c(bundle);
        } else {
            if (z) {
                cn.jiguang.cb.b.a().b(1005);
                cn.jiguang.cb.b.a().b(1004);
            }
            cn.jiguang.cb.b.a().b(z ? 1004 : 1005, j2, this.o);
        }
        cn.jiguang.bq.d.f("JCoreTCPManager", "send rtc force=" + z + " delay=" + j2);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean optBoolean = jSONObject.optBoolean("use_ssp");
                this.p = optBoolean;
                if (optBoolean) {
                    int optInt = jSONObject.optInt("hb_interval");
                    if (optInt <= 0) {
                        cn.jiguang.bq.d.i("JCoreTCPManager", "hb_interval is less than 0, will use 15s");
                        this.q = 15;
                    } else if (optInt >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                        cn.jiguang.bq.d.i("JCoreTCPManager", "hb_interval is more than " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + ", will use " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + "s");
                        int i = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                        this.q = 0;
                    } else {
                        cn.jiguang.bq.d.i("JCoreTCPManager", "set ssp heartbeat interval:" + optInt);
                        this.q = optInt;
                    }
                    if (this.q > 0) {
                        i();
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.i("JCoreTCPManager", "[TcpManager] handleCtrlHeartBeatCmd error:" + th);
            }
        }
    }

    public void b() {
        cn.jiguang.cb.b.a().b(1022);
        this.g = System.currentTimeMillis();
        this.f = 0;
        this.n.set(false);
        cn.jiguang.bq.d.f("JCoreTCPManager", "update rtc state");
    }

    public void b(Bundle bundle) {
        if (((Boolean) cn.jiguang.g.b.a(this.l, cn.jiguang.g.a.M())).booleanValue()) {
            cn.jiguang.bq.d.i("JCoreTCPManager", "[netWorkChanged] tcp has close by active");
            return;
        }
        cn.jiguang.cb.b.a().b(1006);
        cn.jiguang.cb.b.a().b(1007);
        if (!bundle.getBoolean("connected", false)) {
            cn.jiguang.bq.d.c("JCoreTCPManager", "Handle disconnected state.");
            cn.jiguang.cb.b.a().b(1007, 3000L, this.o);
            return;
        }
        cn.jiguang.bq.d.c("JCoreTCPManager", "Handle connected state.");
        if (this.a == null) {
            o();
        } else {
            cn.jiguang.cb.b.a().b(1006, 3000L, this.o);
        }
    }

    public cn.jiguang.bv.h c() {
        return this.a;
    }

    public boolean d() {
        return this.h;
    }

    public void e() {
        int i;
        cn.jiguang.bq.d.c("JCoreTCPManager", "updateHeartBeatInterval  -- current HeartBeatInterval = " + this.r);
        int i2 = this.q;
        if (i2 > 0) {
            int i3 = this.r;
            if (i3 != 0) {
                if (i3 * 2 >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                    i = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                    this.r = i;
                }
                i2 = this.r;
            }
            i = i2 * 2;
            this.r = i;
        }
    }

    public int f() {
        cn.jiguang.bq.d.c("JCoreTCPManager", "getHeartBeatInterval  -- current HeartBeatInterval = " + this.r);
        int i = this.q;
        if (i > 0) {
            int i2 = this.r;
            return i2 == 0 ? i : i2;
        }
        return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
    }

    public int g() {
        int i;
        cn.jiguang.bq.d.c("JCoreTCPManager", "getNextHbIntervalForLog  -- current HeartBeatInterval = " + this.r);
        int i2 = this.q;
        if (i2 > 0) {
            int i3 = this.r;
            if (i3 == 0) {
                if (i2 * 2 >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                    return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                }
                i = this.q;
            } else if (i3 * 2 >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            } else {
                i = this.r;
            }
            return i * 2;
        }
        return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
    }

    public int h() {
        cn.jiguang.bq.d.c("JCoreTCPManager", "getAlarmDelay  -- current HeartBeatInterval = " + this.r);
        int i = this.q;
        if (i > 0) {
            int i2 = this.r;
            return i2 == 0 ? i + 5 : i2 + 5;
        }
        return JConstants.DEFAULT_ALARM_DELAY;
    }

    public void i() {
        this.r = 0;
        g.a().b();
    }
}
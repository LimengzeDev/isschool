package com.mob.commons;

import android.os.Process;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class x {
    private static volatile boolean a = true;
    private static AtomicInteger b = new AtomicInteger(-1);
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static w e = new w();
    private static volatile String f;

    public static String f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    public static void a(final boolean z) {
        z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.x.1
            @Override // com.mob.tools.utils.i
            protected void a() {
                com.mob.tools.c.a.b.set(true);
                com.mob.tools.b.a();
                if (!TextUtils.isEmpty("M-")) {
                    Thread currentThread = Thread.currentThread();
                    currentThread.setName("M-" + l.a("0042inknjmjh"));
                }
                int b2 = ab.b() ? ab.a().b(ab.e, -1) : -1;
                if (x.b.get() == -1) {
                    x.b.set(b2);
                }
                if (x.b.get() == 1) {
                    x.b(true, z);
                } else {
                    x.b(false, z);
                }
                NLog mobLog = MobLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? l.a("002Sfl;h") : "");
                sb.append("init cfg over. py ");
                sb.append(x.b.get());
                mobLog.d(sb.toString(), new Object[0]);
                com.mob.tools.c.a.b.set(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, boolean z2) {
        if (!z2) {
            e.a();
        }
        if (!z) {
            if (z2) {
                return;
            }
            e.b();
            return;
        }
        if (TextUtils.isEmpty(C0112r.a)) {
            String k = ab.a().k();
            if (TextUtils.isEmpty(k)) {
                k = i();
            }
            if (!TextUtils.isEmpty(k)) {
                C0112r.c = k;
                ab.a().e(k);
            }
        } else {
            C0112r.c = C0112r.a;
            ab.a().e(C0112r.a);
        }
        if (TextUtils.isEmpty(C0112r.b)) {
            String l = ab.a().l();
            if (!TextUtils.isEmpty(l)) {
                C0112r.d = l;
            }
        } else {
            C0112r.d = C0112r.b;
            ab.a().f(C0112r.b);
        }
        CountDownLatch g = g();
        MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z2) {
            a(g);
            return;
        }
        aa.a();
        b.h();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.mob.commons.x$2] */
    public static void a(final CountDownLatch countDownLatch) {
        if (c.compareAndSet(false, true)) {
            if (ab.a().q() == 0) {
                ab.a().a(System.currentTimeMillis());
            }
            C0112r.a(MobSDK.getContext());
            k();
            l();
            aa.a();
            q.a().b();
            new com.mob.tools.utils.j("PY-C") { // from class: com.mob.commons.x.2
                @Override // com.mob.tools.utils.j
                protected void a() {
                    com.mob.tools.c.a.b.set(true);
                    NLog mobLog = MobLog.getInstance();
                    mobLog.d("g lk st: " + Process.myPid(), new Object[0]);
                    boolean a2 = p.a(p.a(p.g), new o() { // from class: com.mob.commons.x.2.1
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            NLog mobLog2 = MobLog.getInstance();
                            mobLog2.d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                            long currentTimeMillis = System.currentTimeMillis();
                            ab.r();
                            b.a(countDownLatch);
                            NLog mobLog3 = MobLog.getInstance();
                            mobLog3.d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - currentTimeMillis) + ", release: y", new Object[0]);
                            return false;
                        }
                    });
                    NLog mobLog2 = MobLog.getInstance();
                    mobLog2.d("g lk res: " + a2 + Process.myPid(), new Object[0]);
                    com.mob.tools.c.a.b.set(false);
                }
            }.start();
        }
    }

    private static void k() {
        try {
            ServerSocketChannel open = ServerSocketChannel.open();
            open.configureBlocking(false);
            open.socket().bind(new InetSocketAddress(37926));
            q.a = false;
            open.close();
        } catch (Throwable unused) {
        }
    }

    private static void l() {
        l.a().a(new k() { // from class: com.mob.commons.x.3
            @Override // com.mob.commons.k
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    MobLog.getInstance().d("fg.", new Object[0]);
                    boolean unused = x.a = true;
                    return;
                }
                MobLog.getInstance().d("bg.", new Object[0]);
                boolean unused2 = x.a = false;
            }
        });
    }

    public static boolean a() {
        return a;
    }

    public static boolean b() {
        return b.get() == 1;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.mob.commons.x$4] */
    public static void b(final boolean z) {
        b.set(z ? 1 : 0);
        NLog mobLog = MobLog.getInstance();
        mobLog.d("submit py: " + z, new Object[0]);
        new com.mob.tools.utils.j(l.a("004,inknjmjg")) { // from class: com.mob.commons.x.4
            @Override // com.mob.tools.utils.j
            protected void a() {
                int e2 = x.e();
                ab.a().a(ab.e, z ? 1 : 0);
                if (!z || e2 == 1) {
                    return;
                }
                CountDownLatch g = x.g();
                MobLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
                x.a(g);
                DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.x.4.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                            try {
                                x.b(z, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th2) {
                                MobLog.getInstance().d(th2);
                            }
                        }
                    }
                });
            }
        }.start();
    }

    public static int c() {
        NLog mobLog = MobLog.getInstance();
        mobLog.d("get py grtd status mem: " + b.get(), new Object[0]);
        return b.get();
    }

    public static int d() {
        int c2 = c();
        return c2 != -1 ? c2 : e();
    }

    public static int e() {
        int b2 = ab.b() ? ab.a().b(ab.e, -1) : -1;
        NLog mobLog = MobLog.getInstance();
        mobLog.d("get py grtd status cac: " + b2, new Object[0]);
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) throws Throwable {
        HashMap<String, Object> a2 = u.a(str);
        a2.put(l.a("009Jfkhkhfglfl.hhSinKl"), String.valueOf(z));
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(l.a("003$gjMh(ge"), u.a());
        hashMap.put(l.a("013Ugmhk(h?fljmggfe1hgkBfkLk?ge"), aa.f());
        String httpGet = new NetworkHelper().httpGet(i.a().a("gclg") + l.a("036nl_flfkff;fe6geEnlCfmYi3fk8e8geYnf5fiOkj^fmflfkifKfk5fkfm3gn3hkOkfkOfihk"), a2, hashMap);
        MobLog.getInstance().d("RS sp: " + httpGet, new Object[0]);
        HashMap fromJson = HashonHelper.fromJson(httpGet);
        if (fromJson == null) {
            throw new Throwable("RS is illegal: " + httpGet);
        } else if ("200".equals(String.valueOf(fromJson.get(l.a("004eMfmfe4h"))))) {
        } else {
            throw new Throwable("RS code is not 200: " + httpGet);
        }
    }

    public static CountDownLatch g() {
        if (!d.getAndSet(true)) {
            return com.mob.tools.b.c.a(MobSDK.getContext()).a();
        }
        return new CountDownLatch(0);
    }

    public static boolean h() {
        String a2 = u.a();
        return (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a2.trim()) || TextUtils.equals(a2, i())) ? false : true;
    }

    public static String i() {
        if (f == null) {
            String str = null;
            try {
                String absolutePath = MobSDK.getContext().getFilesDir().getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    String substring = absolutePath.substring(0, absolutePath.lastIndexOf(l.a("001n")));
                    if (!TextUtils.isEmpty(substring)) {
                        str = substring.substring(substring.lastIndexOf(l.a("001n")) + 1);
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    String CRC32 = Data.CRC32(str.getBytes("utf-8"));
                    if (!TextUtils.isEmpty(CRC32)) {
                        String byteToHex = Data.byteToHex(CRC32.getBytes());
                        if (!TextUtils.isEmpty(byteToHex)) {
                            f = NotifyType.SOUND + byteToHex;
                        }
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return f;
    }
}
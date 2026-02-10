package com.mob.mcl.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.commons.ab;
import com.mob.mcl.BusinessMessageListener;
import com.mob.mcl.MobMCL;
import com.mob.mcl.TcpStatus;
import com.mob.mcl.c.h;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.MobLog;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.UIHandler;
import com.mob.tools.utils.e;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xckj.base.Constant.ISKeyConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mockito.asm.signature.SignatureVisitor;

public class a {
    public static final ExecutorService a = Executors.newSingleThreadExecutor();
    private static AtomicBoolean b = new AtomicBoolean(false);
    private static NetworkHelper c = new NetworkHelper();
    private static CopyOnWriteArraySet<String> d = new CopyOnWriteArraySet<>();

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.add(str);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.remove(str);
    }

    public static void a(Context context, String str, String str2) {
        Context applicationContext;
        com.mob.mcl.d.b.a().a("mcl ini");
        if (context == null) {
            applicationContext = MobSDK.getContext();
        } else {
            applicationContext = context.getApplicationContext();
        }
        h.b().a(applicationContext, str, str2);
        com.mob.mcl.a.a.a().a(applicationContext, new C0009a());
        ab.a().a("use_config", false);
        b(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final int i, int i2) {
        com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
        a2.b("sched: count: " + i + ", delay: " + i2);
        UIHandler.sendEmptyMessageDelayed(0, (long) (i2 * 1000), new Handler.Callback() { // from class: com.mob.mcl.b.a.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    if (h.b().c()) {
                        return false;
                    }
                    a.a.execute(a.c(i));
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Runnable c(final int i) {
        return new Runnable() { // from class: com.mob.mcl.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.d(i);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(final int i) {
        if (i < 6) {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("tp rgs, main p: " + isInMainProcess);
            final boolean z = !isInMainProcess && com.mob.mcl.a.a.a().b();
            a(5000, new e<Boolean>() { // from class: com.mob.mcl.b.a.4
                @Override // com.mob.tools.utils.e
                public void a(Boolean bool) {
                    if (!bool.booleanValue()) {
                        if (!z && !h.b().a()) {
                            int i2 = i;
                            if (i2 == 0) {
                                a.b(i2 + 1, 10);
                                return;
                            } else if (i2 == 1) {
                                a.b(i2 + 1, 30);
                                return;
                            } else if (i2 == 2) {
                                a.b(i2 + 1, 60);
                                return;
                            } else if (i2 == 3) {
                                a.b(i2 + 1, 180);
                                return;
                            } else if (i2 == 4) {
                                a.b(i2 + 1, 300);
                                return;
                            } else {
                                h.b().b(TcpStatus.obtain(20));
                                return;
                            }
                        }
                        h.b().b(TcpStatus.obtain(22));
                        return;
                    }
                    h.b().b(TcpStatus.obtain(10));
                }
            });
        }
    }

    private static void a(int i, final e<Boolean> eVar) {
        if (b.getAndSet(true)) {
            if (eVar != null) {
                eVar.a(false);
                return;
            }
            return;
        }
        try {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("init tp, main p: " + isInMainProcess);
            if (isInMainProcess) {
                h.b().f();
                if (!h.b().g) {
                    b.set(false);
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("global: " + h.b().g));
                    if (eVar != null) {
                        eVar.a(false);
                    }
                } else if (h.b().d()) {
                    h.b().a(i, new e<Boolean>() { // from class: com.mob.mcl.b.a.5
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            if (bool.booleanValue()) {
                                com.mob.mcl.c.b.a();
                                if (!h.b().i) {
                                    a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.1
                                        @Override // com.mob.tools.utils.e
                                        public void a(Void r2) {
                                            a.b.set(false);
                                            if (e.this != null) {
                                                e.this.a(true);
                                            }
                                        }
                                    });
                                    return;
                                }
                                a.b.set(false);
                                e eVar2 = e.this;
                                if (eVar2 != null) {
                                    eVar2.a(true);
                                    return;
                                }
                                return;
                            }
                            com.mob.mcl.d.b.a().a("tp reg failed");
                            a.b(new e<Void>() { // from class: com.mob.mcl.b.a.5.2
                                @Override // com.mob.tools.utils.e
                                public void a(Void r2) {
                                    a.b.set(false);
                                    if (e.this != null) {
                                        e.this.a(false);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    h.b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + h.b().g + ", connect: " + h.b().h + ")"));
                    com.mob.mcl.d.b.a().a("tp reg avail false");
                }
                return;
            }
            h.b().a(TcpStatus.obtain(21).setDetailedMsg("sub process"));
            b(new e<Void>() { // from class: com.mob.mcl.b.a.6
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    a.b.set(false);
                    e eVar2 = e.this;
                    if (eVar2 != null) {
                        eVar2.a(false);
                    }
                }
            });
        } finally {
            try {
            } finally {
            }
        }
    }

    private static void d() {
        try {
        } finally {
            try {
            } finally {
            }
        }
        if (!b.getAndSet(true)) {
            boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("rgs tp, main p: " + isInMainProcess);
            if (isInMainProcess) {
                if (!h.b().g) {
                    b.set(false);
                } else if (h.b().d()) {
                    h.b().a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.7
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            if (bool.booleanValue()) {
                                com.mob.mcl.c.b.a();
                                a.b.set(false);
                                return;
                            }
                            com.mob.mcl.d.b.a().a("tp reg failed");
                        }
                    });
                } else {
                    a.execute(new Runnable() { // from class: com.mob.mcl.b.a.8
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (h.b().c()) {
                                    return;
                                }
                                if (!h.b().d()) {
                                    h.b().f();
                                }
                                h.b().a(new e<Boolean>() { // from class: com.mob.mcl.b.a.8.1
                                    @Override // com.mob.tools.utils.e
                                    public void a(Boolean bool) {
                                        if (h.b().i) {
                                            return;
                                        }
                                        a.b(new e<Void>() { // from class: com.mob.mcl.b.a.8.1.1
                                            @Override // com.mob.tools.utils.e
                                            public void a(Void r1) {
                                            }
                                        });
                                    }
                                });
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final e<Void> eVar) {
        if (!com.mob.mcl.a.a.a().b()) {
            com.mob.mcl.a.a.a().a(new e<Void>() { // from class: com.mob.mcl.b.a.9
                @Override // com.mob.tools.utils.e
                public void a(Void r2) {
                    e eVar2 = e.this;
                    if (eVar2 != null) {
                        eVar2.a(null);
                    }
                }
            });
        } else if (eVar != null) {
            eVar.a(null);
        }
    }

    public static String a(boolean z, String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    String httpGetNew = c.httpGetNew(str, hashMap, hashMap2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return httpGetNew;
                }
            }
        }
        if (hashMap != null) {
            String a2 = a(hashMap);
            if (a2.length() > 0) {
                str = str + "?" + a2;
            }
            hashMap = null;
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a3 = h.b().a(1004, networkTimeOut.readTimout, a("GET", str, hashMap2, null));
                if (a3 != null) {
                    com.mob.mcl.d.b.a().a("mcl tp");
                    return HashonHelper.fromHashMap(a3);
                } else if (!z) {
                    String httpGetNew2 = c.httpGetNew(str, hashMap, hashMap2, networkTimeOut);
                    com.mob.mcl.d.b.a().a("mcl htp");
                    return httpGetNew2;
                }
            }
        }
        if (z) {
            return null;
        }
        if (h.b().e()) {
            if (!com.mob.mcl.a.a.a().b()) {
                b(5, 0);
            }
            return a(str, hashMap2, networkTimeOut);
        }
        return c.httpGetNew(str, null, hashMap2, networkTimeOut);
    }

    public static void a(boolean z, String str, HashMap<String, String> hashMap, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a2 = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, hashMap, stringPart));
                if (a2 != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(a2)));
                    return;
                } else if (!z) {
                    c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
        } else if (h.b().e()) {
            if (!com.mob.mcl.a.a.a().b()) {
                b(5, 0);
            }
            a(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
        } else {
            c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    public static void a(boolean z, String str, HashMap<String, String> hashMap, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (!z && (copyOnWriteArraySet = d) != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (h.b().e()) {
            if (!h.b().c()) {
                d();
            }
            if (h.b().c()) {
                HashMap<String, Object> a2 = h.b().a(1004, networkTimeOut.readTimout, a("POST", str, hashMap, new StringPart().append(Base64.encodeToString(bArr, 2))));
                if (a2 != null) {
                    httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(a2)));
                    return;
                } else if (!z) {
                    a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
                    return;
                }
            }
        }
        if (z) {
            httpResponseCallback.onResponse(null);
        } else if (h.b().e()) {
            if (!com.mob.mcl.a.a.a().b()) {
                b(5, 0);
            }
            String a3 = com.mob.mcl.a.a.a().a("POST", str, hashMap, new StringPart().append(Base64.encodeToString(bArr, 2)), i, networkTimeOut);
            if (!TextUtils.isEmpty(a3)) {
                httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(HashonHelper.fromJson(a3), true)));
            } else {
                a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
            }
        } else {
            a(str, hashMap, bArr, i, httpResponseCallback, networkTimeOut);
        }
    }

    private static void a(String str, HashMap<String, String> hashMap, byte[] bArr, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        if (hashMap != null) {
            hashMap.remove("Content-Length");
            hashMap.remove(ISKeyConstant.KAOQIN_KEY_HTTP_SIGN);
        }
        c.httpPostWithBytes(str, bArr, hashMap, i, httpResponseCallback, networkTimeOut);
    }

    private static String a(String str, String str2, HashMap<String, String> hashMap, StringPart stringPart) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, str);
        hashMap2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str2);
        HashMap hashMap3 = new HashMap();
        if (hashMap != null) {
            hashMap3.putAll(hashMap);
        }
        hashMap2.put("headers", hashMap3);
        if (stringPart != null) {
            hashMap2.put("body", stringPart.toString());
        }
        return HashonHelper.fromHashMap(hashMap2);
    }

    private static String a(String str, HashMap<String, String> hashMap, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String a2 = com.mob.mcl.a.a.a().a("GET", str, hashMap, null, 0, networkTimeOut);
        if (!TextUtils.isEmpty(a2)) {
            com.mob.mcl.d.b.a().a("mcl apc");
            return a2;
        }
        String httpGetNew = c.httpGetNew(str, null, hashMap, networkTimeOut);
        com.mob.mcl.d.b.a().a("mcl htp");
        return httpGetNew;
    }

    private static void a(String str, HashMap<String, String> hashMap, StringPart stringPart, int i, HttpResponseCallback httpResponseCallback, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        String a2 = com.mob.mcl.a.a.a().a("POST", str, hashMap, stringPart, i, networkTimeOut);
        if (!TextUtils.isEmpty(a2)) {
            httpResponseCallback.onResponse(com.mob.mcl.a.a(new b(HashonHelper.fromJson(a2), true)));
        } else {
            c.rawPost(str, hashMap, stringPart, i, httpResponseCallback, networkTimeOut);
        }
    }

    private static String a(HashMap<String, Object> hashMap) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            String urlEncode = Data.urlEncode(entry.getKey(), "utf-8");
            String urlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), "utf-8");
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(urlEncode);
            sb.append(SignatureVisitor.INSTANCEOF);
            sb.append(urlEncode2);
        }
        return sb.toString();
    }

    public static String a() {
        h.b().g();
        return h.b().k;
    }

    public static void a(OnIdChangeListener onIdChangeListener) {
        h.b().a(onIdChangeListener);
        h.b().g();
    }

    public static long b() {
        h.b().g();
        return h.b().l;
    }

    public static void a(String str, long j, final e<Boolean> eVar) {
        h.b().a(str, j);
        try {
            if (h.b().d()) {
                if (!h.b().c()) {
                    a(3000, new e<Boolean>() { // from class: com.mob.mcl.b.a.10
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.10.1
                                @Override // com.mob.tools.utils.e
                                public void a(Boolean bool2) {
                                    if (e.this != null) {
                                        e.this.a(bool2);
                                    }
                                }
                            });
                        }
                    });
                } else {
                    h.b().b(new e<Boolean>() { // from class: com.mob.mcl.b.a.2
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                            e eVar2 = e.this;
                            if (eVar2 != null) {
                                eVar2.a(bool);
                            }
                        }
                    });
                }
            } else if (eVar != null) {
                eVar.a(false);
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            if (eVar != null) {
                eVar.a(false);
            }
        }
    }

    public static void a(MobMCL.ELPMessageListener eLPMessageListener) {
        h.b().a(eLPMessageListener);
    }

    public static void a(int i, BusinessMessageListener businessMessageListener) {
        h.b().a(i, businessMessageListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mob.mcl.b.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class C0009a implements b.InterfaceC0000b {
        private C0009a() {
        }

        @Override // com.mob.apc.b.InterfaceC0000b
        public com.mob.apc.a a(String str, com.mob.apc.a aVar, long j) {
            com.mob.apc.a a = com.mob.mcl.a.a.a().a(str, aVar);
            if (a != null) {
                try {
                    if (a.d != null && (a.d instanceof com.mob.mcl.a.b)) {
                        com.mob.mcl.a.b bVar = (com.mob.mcl.a.b) a.d;
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = bVar.f;
                        networkTimeOut.connectionTimeout = bVar.g;
                        if ("POST".equals(bVar.a)) {
                            a.d = null;
                            a.a(true, bVar.b, com.mob.mcl.a.b.a(bVar.c), new StringPart().append(bVar.d), bVar.e, com.mob.mcl.a.a(bVar.b, a), networkTimeOut);
                        } else if ("GET".equals(bVar.a)) {
                            com.mob.mcl.a.a.a().b(a.a(true, bVar.b, null, com.mob.mcl.a.b.a(bVar.c), networkTimeOut), a);
                        }
                    } else if (a.a == 9004) {
                        String string = aVar.e.getString("data");
                        long j2 = aVar.e.getLong("uniqueId");
                        if (!TextUtils.isEmpty(string)) {
                            HashMap fromJson = HashonHelper.fromJson(h.b().a(h.b().h(), string));
                            String str2 = (String) fromJson.get("workId");
                            int a2 = h.a(fromJson, "expire", 0);
                            boolean z = h.a(fromJson, "needRepeat", 0) == 1;
                            int a3 = h.a(fromJson, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, 0);
                            String str3 = (String) fromJson.get("data");
                            if (a3 == 1 || a3 == 2) {
                                Bundle bundle = new Bundle();
                                bundle.putString("data", str3);
                                bundle.putString("workId", str2);
                                bundle.putLong("uniqueId", aVar.e.getLong("uniqueId"));
                                bundle.putInt("expire", a2);
                                bundle.putInt(ISKeyConstant.KEY_HTTP_SEND_MESSAGE_TO_IS_TYPE, a3);
                                int a4 = h.b().a(bundle);
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("needRepeat", z);
                                bundle2.putInt("repeat", a4);
                                a.e = bundle2;
                            } else {
                                boolean a5 = h.b().a(j2, str2, a2, a3, str3);
                                Bundle bundle3 = new Bundle();
                                bundle3.putBoolean("needRepeat", z);
                                bundle3.putInt("repeat", a5 ? 1 : 0);
                                a.e = bundle3;
                            }
                        }
                    }
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
            }
            return a;
        }
    }
}
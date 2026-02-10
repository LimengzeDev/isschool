package com.mob.mcl.c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.mob.MobSDK;
import com.mob.commons.MobProduct;
import com.mob.commons.aa;
import com.mob.commons.ab;
import com.mob.commons.i;
import com.mob.commons.s;
import com.mob.commons.u;
import com.mob.commons.z;
import com.mob.mcl.BusinessCallBack;
import com.mob.mcl.BusinessMessageCallback;
import com.mob.mcl.BusinessMessageListener;
import com.mob.mcl.MobMCL;
import com.mob.mcl.TcpStatus;
import com.mob.mcl.TcpStatusListener;
import com.mob.mcl.a;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.UIHandler;
import com.neutral.netsdk.HCNetSDK;
import com.vivo.push.util.VivoPushException;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class h implements d {
    private static volatile h n;
    private TcpStatusListener B;
    private TcpStatus C;
    public long a;
    public String b;
    public ArrayList<String> d;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public long l;
    public boolean m;
    private NetworkHelper o;
    private HashonHelper p;
    private f q;
    private String r;
    private String s;
    private Context t;
    private MobMCL.ELPMessageListener u;
    private HashMap<Integer, HashSet<BusinessMessageListener>> v;
    private boolean w;
    private com.mob.mcl.d.c x;
    private OnIdChangeListener y;
    public AtomicLong c = new AtomicLong(0);
    public int e = 270;
    public int f = 500;
    private int z = 1;
    private AtomicBoolean A = new AtomicBoolean(false);

    public boolean a() {
        return (this.g && this.h && !this.w) ? false : true;
    }

    public static h b() {
        if (n == null) {
            synchronized (h.class) {
                if (n == null) {
                    n = new h();
                }
            }
        }
        return n;
    }

    private String i() {
        return this.s + this.t.getPackageName();
    }

    private h() {
        com.mob.mcl.d.b.a().b("TP tpHelper init");
        this.q = new f(this);
        this.o = new NetworkHelper();
        this.p = new HashonHelper();
        this.v = new HashMap<>();
        this.x = new com.mob.mcl.d.c(MobSDK.getContext());
        this.t = MobSDK.getContext();
    }

    public void a(OnIdChangeListener onIdChangeListener) {
        this.y = onIdChangeListener;
    }

    public void a(String str) {
        this.x.b(str);
    }

    public void a(MobMCL.ELPMessageListener eLPMessageListener) {
        this.u = eLPMessageListener;
    }

    public void a(int i, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        Iterator<Map<String, Object>> it;
        try {
            com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
            a.b("TP tpHelper addBMListener: bisType = " + i + ", listener = " + businessMessageListener);
            Integer valueOf = Integer.valueOf(i);
            if (businessMessageListener == null) {
                com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
                a2.b("TP tpHelper addBMListener: remove key = " + valueOf);
                this.v.remove(valueOf);
                return;
            }
            if (this.v.containsKey(valueOf)) {
                hashSet = this.v.get(valueOf);
            } else {
                hashSet = new HashSet<>();
                this.v.put(valueOf, hashSet);
            }
            HashSet<BusinessMessageListener> hashSet2 = hashSet;
            hashSet2.add(businessMessageListener);
            if (g.a().b()) {
                com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> c = g.a().c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                Iterator<Map<String, Object>> it2 = c.iterator();
                while (it2.hasNext()) {
                    Map<String, Object> next = it2.next();
                    Object obj = next.get("bisType");
                    int intValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) next.get("workId");
                    final String str2 = (String) next.get("json");
                    com.mob.mcl.d.b a3 = com.mob.mcl.d.b.a();
                    a3.b("TP tpHelper addBMListener: cachedBisType = " + intValue + ", target bisType = " + valueOf);
                    if (intValue == valueOf.intValue()) {
                        Iterator<BusinessMessageListener> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            final BusinessMessageListener next2 = it3.next();
                            final int i2 = intValue;
                            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(Message message) {
                                    if (next2 != null) {
                                        com.mob.mcl.d.b a4 = com.mob.mcl.d.b.a();
                                        a4.b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + i2 + ", workId: " + str + ", msg: " + str2);
                                        next2.messageReceived(i2, str, str2);
                                        return false;
                                    }
                                    return false;
                                }
                            });
                            it2 = it2;
                        }
                        it = it2;
                        com.mob.mcl.d.b a4 = com.mob.mcl.d.b.a();
                        a4.b("TP tpHelper addBMListener: mark msg to rm. msg = " + next);
                        arrayList.add(next);
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map : arrayList) {
                    com.mob.mcl.d.b a5 = com.mob.mcl.d.b.a();
                    a5.b("TP tpHelper addBMListener: rm msg = " + map);
                    g.a().b(map);
                }
                return;
            }
            com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().b("TP tpHelper addBMListener: error");
            com.mob.mcl.d.b.a().a(th);
        }
    }

    public void a(Context context, String str, String str2) {
        this.t = context;
        this.r = str;
        if (!TextUtils.isEmpty(str2)) {
            this.s = str2;
        }
        g();
        ActivityTracker.getInstance(context).addTracker(com.mob.mcl.a.a(new a.C0007a() { // from class: com.mob.mcl.c.h.4
            @Override // com.mob.mcl.a.C0007a
            public void a() {
                h.this.k();
            }

            @Override // com.mob.mcl.a.C0007a
            public void b() {
                h.this.k();
            }
        }));
        this.x.a();
    }

    public HashMap<String, Object> a(String str, String str2, int i) throws Throwable {
        if (this.q != null) {
            com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
            a.b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i);
            String[] split = str.split(Constants.COLON_SEPARATOR);
            this.q.a(new InetSocketAddress(split[0], Integer.parseInt(split[1])), true, true, 5000);
            this.c.set(0L);
            e eVar = new e(1001, c(this.b, str2));
            eVar.c = this.a;
            e eVar2 = this.q.a(eVar).get((long) i, TimeUnit.MILLISECONDS);
            if (eVar2 != null && eVar2.b == 1000) {
                eVar2.d = a(this.b, eVar2.d);
                return b(eVar2.d);
            }
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("TP rp : " + eVar2);
            return null;
        }
        return null;
    }

    public HashMap<String, Object> a(int i, String str) {
        return a(i, VivoPushException.REASON_CODE_ACCESS, str);
    }

    public HashMap<String, Object> a(int i, int i2, String str) {
        e eVar;
        if (this.q != null) {
            try {
                String b = b(this.c.get());
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("TP sd ty = " + i + " , bo = " + str + " , out = " + i2);
                if (TextUtils.isEmpty(str)) {
                    eVar = new e(i);
                } else {
                    eVar = new e(i, c(b, str));
                }
                c a2 = this.q.a(eVar);
                if (a2 != null) {
                    e eVar2 = a2.get(i2, TimeUnit.MILLISECONDS);
                    if (eVar2 != null && eVar2.b == 1000) {
                        eVar2.d = a(b, eVar2.d);
                        return b(eVar2.d);
                    }
                    com.mob.mcl.d.b a3 = com.mob.mcl.d.b.a();
                    a3.b("TP rp : " + eVar2);
                    return null;
                }
                com.mob.mcl.d.b.a().b("TP rp : null");
                return null;
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
                return null;
            }
        }
        return null;
    }

    private void a(long j, boolean z) {
        if (this.q != null) {
            try {
                String b = b(this.c.get());
                HashMap hashMap = new HashMap();
                hashMap.put("state", Boolean.valueOf(z));
                String fromHashMap = HashonHelper.fromHashMap(hashMap);
                e eVar = new e(HCNetSDK.NET_DVR_GET_USERCFG_V30, c(b, fromHashMap));
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("TP sd ty = " + eVar.b + " , u = " + j + " bo : " + fromHashMap);
                eVar.c = j;
                this.q.a(eVar);
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    private c a(long j) {
        if (this.q != null) {
            try {
                e eVar = new e(HCNetSDK.NET_DVR_SET_RECORDCFG_V30);
                eVar.c = j;
                c a = this.q.a(eVar);
                com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
                a2.b("TP sd ty = " + eVar.b + " , u = " + j + " bo : " + eVar.d);
                return a;
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
                return null;
            }
        }
        return null;
    }

    private void b(long j, boolean z) {
        if (this.q != null) {
            try {
                String b = b(this.c.get());
                HashMap hashMap = new HashMap();
                hashMap.put("repeat", Boolean.valueOf(z));
                String fromHashMap = HashonHelper.fromHashMap(hashMap);
                e eVar = new e(HCNetSDK.NET_DVR_SET_USERCFG_V30, c(b, fromHashMap));
                eVar.c = j;
                this.q.a(eVar);
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("TP sd ty = " + eVar.b + " , u = " + j + " bo : " + fromHashMap);
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    public boolean a(int i, int i2) {
        if (i2 < 4) {
            if (a(1002, i, (String) null) == null) {
                if (i2 == 0 || i2 == 1) {
                    a(1000, i2 + 1);
                    return false;
                }
                a(3000, i2 + 1);
                return false;
            }
            return true;
        }
        return false;
    }

    public void a(BusinessCallBack<Boolean> businessCallBack) {
        boolean c = c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(c));
        }
        if (c) {
            return;
        }
        com.mob.mcl.b.a.a.execute(new Runnable() { // from class: com.mob.mcl.c.h.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!h.b().d()) {
                        h.b().f();
                    }
                    h.this.a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.h.5.1
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean c = c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.6
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                BusinessCallBack businessCallBack2 = businessCallBack;
                if (businessCallBack2 != null) {
                    businessCallBack2.callback(Boolean.valueOf(c));
                    return false;
                }
                return false;
            }
        });
    }

    public boolean c() {
        f fVar = this.q;
        return (fVar == null || !fVar.b() || this.c.get() == 0) ? false : true;
    }

    public boolean d() {
        ArrayList<String> arrayList;
        return this.g && this.h && !this.w && (arrayList = this.d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.b);
    }

    public boolean e() {
        return d() && this.i;
    }

    public void f() {
        HashMap<String, Object> fromJson;
        boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b.a().b("TP cf, main p: " + isInMainProcess);
        if (isInMainProcess) {
            if (TextUtils.isEmpty(this.s) || this.t == null) {
                com.mob.mcl.d.b.a().b("TP mcl has not been initialized");
                return;
            }
            try {
                String b = ab.a().b("tcp_config", (String) null);
                if (!TextUtils.isEmpty(b)) {
                    HashMap<String, Object> fromJson2 = HashonHelper.fromJson(b);
                    if (fromJson2.containsKey("requestTimes")) {
                        long j = 0;
                        Object obj = fromJson2.get("requestTimes");
                        if (obj != null && (obj instanceof Long)) {
                            j = ((Long) obj).longValue();
                        } else if (obj != null && (obj instanceof Integer)) {
                            j = ((Integer) obj).intValue();
                        }
                        if (j + 86400000 > System.currentTimeMillis() && b().a(fromJson2) && ab.a().b("use_config", true)) {
                            com.mob.mcl.d.b.a().b("TP cf cc : " + b);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().b(th.getMessage());
            }
            try {
                HashMap hashMap = (HashMap) com.mob.commons.b.a("sti", (Object) null);
                if (hashMap != null && !hashMap.isEmpty()) {
                    fromJson = new HashMap<>();
                    fromJson.put("code", 200);
                    fromJson.put("data", hashMap);
                } else {
                    NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                    networkTimeOut.readTimout = VivoPushException.REASON_CODE_ACCESS;
                    networkTimeOut.connectionTimeout = 5000;
                    HashMap<String, Object> hashMap2 = new HashMap<>();
                    hashMap2.put("appkey", this.r);
                    hashMap2.put("pushId", i());
                    hashMap2.put("products", j());
                    String str = i.a().a("tcig") + "/tcp/config/init";
                    String httpPostNew = this.o.httpPostNew(str, hashMap2, null, networkTimeOut);
                    com.mob.mcl.d.b.a().b("TP cf url : " + str + " -> rp : " + httpPostNew);
                    fromJson = HashonHelper.fromJson(httpPostNew);
                }
                fromJson.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
                if (b().a(fromJson)) {
                    ab.a().a("use_config", true);
                    ab.a().a("tcp_config", HashonHelper.fromHashMap(fromJson));
                }
            } catch (Throwable th2) {
                com.mob.mcl.d.b.a().b(th2.getMessage());
            }
        }
    }

    private String j() {
        ArrayList<MobProduct> b = aa.b();
        HashMap<String, Object> b2 = s.a().b();
        StringBuilder sb = new StringBuilder("COMMON;" + MobSDK.SDK_VERSION_CODE);
        int size = b.size();
        for (int i = 0; i < size; i++) {
            try {
                MobProduct mobProduct = b.get(i);
                if (!TextUtils.equals("COMMON", mobProduct.getProductTag())) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(mobProduct.getProductTag());
                    sb.append(";");
                    sb.append(mobProduct.getSdkver());
                    sb.append(";");
                    sb.append(b2.get(mobProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    private boolean a(HashMap<String, Object> hashMap) {
        try {
            this.m = false;
            HashMap<String, Object> b = b(hashMap);
            if (b.containsKey("domains") && b.containsKey("uniqueId") && b.containsKey("uniqueKey")) {
                this.d = (ArrayList) b.get("domains");
                this.a = ((Long) b.get("uniqueId")).longValue();
                this.b = (String) b.get("uniqueKey");
                this.e = a(b, "tick", this.e);
                this.g = a(b, "globalSwitch", 0) == 1;
                this.h = a(b, "connectSwitch", 0) == 1;
                this.i = a(b, "forwardSwitch", 0) == 1;
                this.j = a(b, "bindRequestSwitch", 0) == 1;
                this.f = a(b, "wr", this.f);
                if (b.containsKey("determineDomain")) {
                    String str = (String) b.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.d == null) {
                            this.d = new ArrayList<>();
                        }
                        this.d.remove(str);
                        this.d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.d;
                if (arrayList != null && arrayList.size() > 0) {
                    if (!TextUtils.isEmpty(this.b)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
        return false;
    }

    public void a(com.mob.tools.utils.e<Boolean> eVar) {
        a(5000, eVar);
    }

    public synchronized void a(final int i, final com.mob.tools.utils.e<Boolean> eVar) {
        if (d()) {
            c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.7
                @Override // com.mob.tools.utils.e
                public void a(String str) {
                    h hVar = h.this;
                    boolean a = hVar.a(hVar.m, h.this.d.get(0), 0, str, i);
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(Boolean.valueOf(a));
                    }
                }
            });
        } else {
            b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.g + ", connect: " + this.h + ", forceClose:" + this.w + ")"));
            if (eVar != null) {
                eVar.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(boolean z, String str, int i, String str2, int i2) {
        try {
            if (i < this.d.size() && i < 3) {
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("TP rg domain : " + str + " count : " + i);
                HashMap<String, Object> a2 = a(str, str2, i2);
                if (a2 != null && a2.containsKey(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE)) {
                    int intValue = ((Integer) a2.get(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE)).intValue();
                    if (intValue == 1 && a2.containsKey("token")) {
                        this.c.set(((Long) a2.get("token")).longValue());
                        b.a().b();
                        com.mob.mcl.d.b.a().a("TP register success");
                        m();
                        b().a(TcpStatus.obtain(10));
                        return true;
                    } else if (intValue == 2 && a2.containsKey("domain")) {
                        String str3 = (String) a2.get("domain");
                        if (!TextUtils.isEmpty(str3)) {
                            return a(true, str3, 2, str2, i2);
                        }
                    } else if (intValue == 3) {
                        this.w = true;
                        this.q.a();
                        m();
                        b().a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                        return false;
                    }
                }
                int i3 = i + 1;
                if (i3 < this.d.size() && !z) {
                    return a(false, this.d.get(i3), i3, str2, i2);
                }
            }
            ab.a().a("tcp_config", (String) null);
            this.d = null;
            m();
            h b = b();
            TcpStatus obtain = TcpStatus.obtain(24);
            b.a(obtain.setDetailedMsg("Exception: " + ((String) null)));
            return false;
        }
    }

    private void c(final com.mob.tools.utils.e<String> eVar) {
        final HashMap hashMap = new HashMap();
        hashMap.put("appkey", this.r);
        hashMap.put("apppkg", this.t.getPackageName());
        hashMap.put("plat", 1);
        hashMap.put("pushId", i());
        hashMap.put("guardId", this.k);
        try {
            DH.requester(this.t).getMpfo(this.t.getPackageName(), 128).request(new DH.DHResponder() { // from class: com.mob.mcl.c.h.8
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    ApplicationInfo a;
                    Bundle bundle;
                    Object obj;
                    Object mpfo = dHResponse.getMpfo(new int[0]);
                    if (mpfo != null && (a = com.mob.tools.c.a(mpfo, h.this.t.getPackageName())) != null && (bundle = a.metaData) != null && !bundle.isEmpty() && (obj = bundle.get("mob_id_ver")) != null) {
                        hashMap.put("version", String.valueOf(obj));
                    }
                    HashonHelper unused = h.this.p;
                    String fromHashMap = HashonHelper.fromHashMap(hashMap);
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(fromHashMap);
                    }
                }
            });
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            String fromHashMap = HashonHelper.fromHashMap(hashMap);
            if (eVar != null) {
                eVar.a(fromHashMap);
            }
        }
    }

    public void g() {
        if (TextUtils.isEmpty(this.k) || this.l <= 0) {
            String b = ab.a().b("suid", "");
            long b2 = ab.a().b("create_suid_time", 0L);
            if (TextUtils.isEmpty(b)) {
                b = UUID.randomUUID().toString();
            }
            if (b2 <= 0) {
                b2 = System.currentTimeMillis();
            }
            a(b, b2);
        }
    }

    public synchronized void a(String str, long j) {
        if (this.y != null && !String.valueOf(this.k).equals(str)) {
            this.y.onChanged(this.k, str);
        }
        this.k = str;
        this.l = j;
        ab.a().a("suid", this.k);
        ab.a().a("create_suid_time", this.l);
    }

    public void b(final com.mob.tools.utils.e<Boolean> eVar) {
        c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.9
            @Override // com.mob.tools.utils.e
            public void a(String str) {
                if (h.this.a(1003, str) != null) {
                    com.mob.tools.utils.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a(true);
                        return;
                    }
                    return;
                }
                com.mob.tools.utils.e eVar3 = eVar;
                if (eVar3 != null) {
                    eVar3.a(false);
                }
            }
        });
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, e eVar) {
        try {
            if (TextUtils.isEmpty(eVar.d)) {
                return;
            }
            if (this.c.get() == 0) {
                com.mob.mcl.d.b.a().b("TP received push msg, but send token is 0");
                return;
            }
            eVar.d = a(b(this.c.get()), eVar.d);
            if (eVar.b == 9001) {
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("TP msg push msgType: " + eVar.b + " body = " + eVar.d);
                c a2 = a(eVar.c);
                HashMap<String, Object> b = b(eVar.d);
                if (b.containsKey("data")) {
                    int a3 = a(b, "expire", 0);
                    String str = (String) b.get("workId");
                    String str2 = (String) b.get("data");
                    boolean z = a(b, "needRepeat", 0) == 1;
                    int a4 = a(b, ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, 0);
                    if (a4 != 1 && a4 != 2) {
                        boolean a5 = a(eVar.c, str, a3, a4, str2, a2);
                        if (z) {
                            b(eVar.c, a5);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("data", str2);
                    bundle.putInt("expire", a3);
                    bundle.putString("workId", str);
                    bundle.putLong("uniqueId", eVar.c);
                    bundle.putInt(ISKeyConstant.KEY_HTTP_SEND_MESSAGE_TO_IS_TYPE, a4);
                    boolean z2 = a(bundle) == 1;
                    if (z) {
                        b(eVar.c, z2);
                    }
                }
            } else if (eVar.b == 9002) {
                final String str3 = (String) b(eVar.d).get("domain");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                this.m = true;
                c(new com.mob.tools.utils.e<String>() { // from class: com.mob.mcl.c.h.10
                    @Override // com.mob.tools.utils.e
                    public void a(String str4) {
                        h.this.a(true, str3, 2, str4, 5000);
                    }
                });
            } else if (eVar.b == 9004) {
                com.mob.mcl.d.b a6 = com.mob.mcl.d.b.a();
                a6.b("TP mg ty: " + eVar.b + " bo = " + eVar.d);
                a(eVar.c);
                HashMap<String, Object> b2 = b(eVar.d);
                if (b2.containsKey("data") && b2.containsKey("targetPackage")) {
                    String str4 = (String) b2.get("targetPackage");
                    String str5 = (String) b2.get("data");
                    int a7 = a(b2, "logicTimeout", 1000);
                    if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str4)) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("data", str5);
                    bundle2.putLong("uniqueId", eVar.c);
                    com.mob.apc.a a8 = com.mob.mcl.a.a.a().a(9004, bundle2, str4, a7);
                    if (a8 != null && a8.e != null) {
                        a(eVar.c, true);
                        return;
                    }
                    com.mob.mcl.d.b.a().b("TP apc fw rp mg is null");
                    a(eVar.c, false);
                }
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
    }

    public int a(Bundle bundle) {
        if (this.u != null) {
            if (a(bundle.getString("workId"), bundle.getInt("expire"))) {
                return 1;
            }
            return this.u.messageReceived(bundle) ? 1 : 0;
        }
        return -1;
    }

    private synchronized boolean a(String str, int i) {
        if (i != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.x.a(str)) {
                    return true;
                }
                this.x.a(str, System.currentTimeMillis() + (i * 1000));
            }
        }
        return false;
    }

    public boolean a(long j, String str, int i, int i2, String str2) {
        try {
            if (a(str, i)) {
                return true;
            }
            a(j, str, i2, str2);
            return false;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return false;
        }
    }

    public boolean a(final long j, final String str, int i, final int i2, final String str2, final c cVar) {
        try {
            if (a(str, i)) {
                return true;
            }
            z.c.execute(new com.mob.tools.utils.i() { // from class: com.mob.mcl.c.h.11
                @Override // com.mob.tools.utils.i
                protected void a() throws Throwable {
                    int i3;
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        e eVar = null;
                        try {
                            eVar = cVar2.get(h.this.f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            com.mob.mcl.d.b.a().a(th);
                        }
                        if (eVar != null && eVar.b == 1000) {
                            com.mob.mcl.d.b.a().b("TP rp acked: ");
                            i3 = 1;
                            h.this.a(j, str, i2, str2, i3);
                        }
                        com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                        a.b("TP rp : " + eVar);
                    }
                    i3 = 0;
                    h.this.a(j, str, i2, str2, i3);
                }
            });
            return false;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return false;
        }
    }

    private void a(long j, String str, int i, String str2) {
        a(j, str, i, str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, final String str, int i, String str2, final int i2) {
        try {
            HashMap fromJson = HashonHelper.fromJson(str2);
            fromJson.put("uniqueId", Long.valueOf(j));
            final String fromHashMap = HashonHelper.fromHashMap(fromJson);
            final Integer valueOf = Integer.valueOf(i);
            if (this.v.containsKey(valueOf)) {
                com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
                a.b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + valueOf);
                Iterator<BusinessMessageListener> it = this.v.get(valueOf).iterator();
                while (it.hasNext()) {
                    final BusinessMessageListener next = it.next();
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.mcl.c.h.2
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            BusinessMessageListener businessMessageListener = next;
                            if (businessMessageListener != null) {
                                if (businessMessageListener instanceof BusinessMessageCallback) {
                                    com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
                                    a2.b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + valueOf + ", workId: " + str + ", msg: " + fromHashMap);
                                    ((BusinessMessageCallback) next).messageReceived(i2, valueOf.intValue(), str, fromHashMap);
                                    return false;
                                }
                                com.mob.mcl.d.b a3 = com.mob.mcl.d.b.a();
                                a3.b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + valueOf + ", workId: " + str + ", msg: " + fromHashMap);
                                next.messageReceived(valueOf.intValue(), str, fromHashMap);
                                return false;
                            }
                            return false;
                        }
                    });
                }
                return;
            }
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + valueOf);
            HashMap hashMap = new HashMap();
            hashMap.put("bisType", valueOf);
            hashMap.put("workId", str);
            hashMap.put("json", fromHashMap);
            g.a().a(hashMap);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, Throwable th) {
        com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
        StringBuilder sb = new StringBuilder();
        sb.append("TP exceptionCaught : ");
        sb.append(th != null ? th.getMessage() : "");
        a.b(sb.toString());
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar) {
        com.mob.mcl.d.b.a().b("TP sessionOpened");
    }

    @Override // com.mob.mcl.c.d
    public void a(a aVar, boolean z) {
        com.mob.mcl.d.b a = com.mob.mcl.d.b.a();
        a.b("TP sessionClosed " + z);
        b.a().c();
        if (z) {
            l();
        }
    }

    public String a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    private String c(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    private String b(long j) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j})))).replaceAll(" ", "0").substring(0, 16);
    }

    public String h() {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new Object[]{this.r, i()})))).replaceAll(" ", "0").substring(0, 16);
    }

    private HashMap<String, Object> b(HashMap<String, Object> hashMap) {
        return (a(hashMap, "code", 0) == 200 && hashMap.containsKey("data")) ? (HashMap) hashMap.get("data") : new HashMap<>();
    }

    private HashMap<String, Object> b(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                com.mob.mcl.d.b.a().b(str);
                return b(HashonHelper.fromJson(str));
            }
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
        }
        return hashMap;
    }

    public static int a(HashMap<String, Object> hashMap, String str, int i) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (c()) {
            return;
        }
        l();
    }

    private void l() {
        com.mob.mcl.b.a.a.execute(new Runnable() { // from class: com.mob.mcl.c.h.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.this.c()) {
                        return;
                    }
                    if (!h.this.d()) {
                        h.this.f();
                    }
                    h.this.a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.h.3.1
                        @Override // com.mob.tools.utils.e
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void b(String str, String str2) {
        int i;
        try {
            NetworkHelper networkHelper = new NetworkHelper();
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 2000;
            networkTimeOut.readTimout = 5000;
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("appkey", u.a());
            hashMap.put("pkg", DH.SyncMtd.getPackageName());
            hashMap.put("duidOld", str2);
            hashMap.put("duidNew", str);
            hashMap.put("appVer", DH.SyncMtd.getAppVersionName());
            hashMap.put("plat", Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            String str3 = i.a().a("tcig") + "/tcp/push/pbsd";
            com.mob.mcl.d.b.a().b("[Request]TP url = " + str3 + "\nheaders = " + ((Object) null) + "\nvalues = " + hashMap);
            String httpPostNew = networkHelper.httpPostNew(str3, hashMap, null, networkTimeOut);
            com.mob.mcl.d.b.a().b("[Response]TP url = " + str3 + "\nresp = " + httpPostNew);
            HashMap fromJson = HashonHelper.fromJson(httpPostNew);
            if (fromJson != null && !fromJson.isEmpty() && !"200".equals(String.valueOf(fromJson.get("code")))) {
                throw new Throwable("Req failed: " + httpPostNew);
            }
            this.z = 1;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            if (this.z < 3) {
                try {
                    Thread.sleep(i * 1000);
                } catch (InterruptedException unused) {
                    com.mob.mcl.d.b.a().a(th);
                }
                this.z++;
                b(str, str2);
                return;
            }
            this.z = 1;
        }
    }

    public void a(TcpStatusListener tcpStatusListener) {
        this.B = tcpStatusListener;
    }

    public void b(TcpStatusListener tcpStatusListener) {
        if (this.B == tcpStatusListener) {
            this.B = null;
        }
    }

    private void m() {
        if (com.mob.mgs.impl.f.a().d() && this.A.compareAndSet(false, true)) {
            b().b(com.mob.mgs.impl.f.a().c(), com.mob.mgs.impl.f.a().e());
        }
    }

    public void a(TcpStatus tcpStatus) {
        this.C = tcpStatus;
    }

    public void b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.B;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.C;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            this.C = null;
        }
    }
}
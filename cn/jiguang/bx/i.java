package cn.jiguang.bx;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.internal.JConstants;
import java.io.Closeable;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
    private static i a;
    private static int e;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final Map<cn.jiguang.bv.g, Pair<Integer, cn.jiguang.ca.a>> c = new ConcurrentHashMap();
    private final Map<cn.jiguang.bv.g, ConcurrentHashMap<Integer, b>> d = new ConcurrentHashMap();
    private Map<cn.jiguang.bv.g, Long> f = new HashMap();
    private Map<String, Set<cn.jiguang.bv.g>> g = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends cn.jiguang.cb.a implements Runnable {
        private Context a;
        private int d;
        private final Object e;
        private int f;

        a(Context context, int i, Object obj) {
            this.a = context;
            this.d = i;
            this.e = obj;
        }

        a(Context context, Object obj) {
            this.a = context;
            this.e = obj;
        }

        @Override // cn.jiguang.cb.a
        public void a(Message message) {
            if (message.what >= 60000) {
                if (this.e instanceof cn.jiguang.bv.g) {
                    cn.jiguang.bq.d.c("TcpReporter", "time to idle=" + this.e);
                    i.a().a(this.a, (cn.jiguang.bv.g) this.e, 0);
                }
            } else if (message.what >= 50000) {
                Object obj = this.e;
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    cn.jiguang.bq.d.c("TcpReporter", "onTimeout=" + bVar);
                    i.a().a(bVar.g, bVar.f);
                    i.a().a(this.a, bVar);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i = this.d;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            Object obj = this.e;
                            if (obj instanceof b) {
                                b bVar = (b) obj;
                                cn.jiguang.bq.d.c("TcpReporter", "onResult, data=" + bVar + " code=" + this.f);
                                JCoreManager.onEvent(this.a, JConstants.SDK_TYPE, 61, "", null, Integer.valueOf(this.f), bVar.b, bVar.c, Integer.valueOf(bVar.a), bVar.d, bVar.e, bVar.j, bVar.k);
                            }
                        }
                    } else if (this.e instanceof cn.jiguang.bv.g) {
                        i.a().b(this.a, (cn.jiguang.bv.g) this.e);
                    }
                } else if (this.e instanceof cn.jiguang.bv.g) {
                    i.a().a(this.a, (cn.jiguang.bv.g) this.e);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b {
        int a;
        JSONObject b;
        byte[] c;
        File d;
        Set<String> e;
        int f = -1;
        cn.jiguang.bv.g g;
        LinkedHashSet<cn.jiguang.bv.g> h;
        boolean i;
        transient ReportCallBack j;
        transient String k;

        public String toString() {
            return "TcpReportData{types=" + this.e + ", seqId=" + this.f + ", ipPort=" + this.g + ", restUrls=" + this.h + '}';
        }
    }

    private i() {
    }

    public static synchronized int a(Context context) {
        int intValue;
        synchronized (i.class) {
            Integer num = (Integer) cn.jiguang.g.b.b(context, cn.jiguang.g.a.V());
            if (num == null) {
                num = Integer.valueOf(Math.abs(new SecureRandom().nextInt(10000)));
            }
            Integer valueOf = Integer.valueOf((num.intValue() + 1) % 10000);
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.V().a((cn.jiguang.g.a<Integer>) valueOf));
            intValue = valueOf.intValue();
        }
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(cn.jiguang.bv.g gVar, int i) {
        ConcurrentHashMap<Integer, b> concurrentHashMap;
        if (gVar == null || (concurrentHashMap = this.d.get(gVar)) == null) {
            return null;
        }
        b bVar = concurrentHashMap.get(Integer.valueOf(i));
        concurrentHashMap.remove(Integer.valueOf(i));
        return bVar;
    }

    public static i a() {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i();
                }
            }
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00dd, code lost:
        if (r10 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00e5, code lost:
        if (r10 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
        return "ssl";
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
        return "normal";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1245458676:
                    if (str.equals(PushSA.REPORT_ACTIVE_LAUNCH)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1177318867:
                    if (str.equals("account")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1091230153:
                    if (str.equals("android_awake_target2")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1051289244:
                    if (str.equals("active_user")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1039745817:
                    if (str.equals("normal")) {
                        c = 4;
                        break;
                    }
                    break;
                case -820729752:
                    if (str.equals(PushSA.REPORT_ACTIVE_TERMINATE)) {
                        c = 5;
                        break;
                    }
                    break;
                case -693746763:
                    if (str.equals("android_awake")) {
                        c = 6;
                        break;
                    }
                    break;
                case -295020531:
                    if (str.equals("android_notification_state")) {
                        c = 7;
                        break;
                    }
                    break;
                case -31313123:
                    if (str.equals("android_awake2")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 96275:
                    if (str.equals("aa3")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 2986591:
                    if (str.equals("aat3")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 93223301:
                    if (str.equals("awake")) {
                        c = 11;
                        break;
                    }
                    break;
                case 907150721:
                    if (str.equals("detach_account")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1350272347:
                    if (str.equals("android_awake_target")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1973539834:
                    if (str.equals("identify_account")) {
                        c = 14;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 3:
                case 5:
                    return "active_user";
                case 1:
                case '\f':
                case 14:
                    return "account";
                case 2:
                case 6:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\r':
                    return "awake";
                case 4:
                    break;
                case 7:
                    return "android_notification_state";
                default:
                    if (this.g.containsKey(str)) {
                        return str;
                    }
                    break;
            }
        } else {
            return z ? "ssl" : "normal";
        }
    }

    private void a(Context context, int i, cn.jiguang.ca.a aVar, cn.jiguang.bv.g gVar, b bVar) {
        byte[] a2 = a(context, bVar.c, bVar.a, bVar.f);
        if (a2 == null || a2.length == 0) {
            cn.jiguang.bq.d.c("TcpReporter", "package data failed, give up, data=" + bVar);
            a(context, bVar, -1);
            return;
        }
        bVar.i = true;
        int a3 = aVar.a(a2);
        StringBuilder sb = new StringBuilder();
        sb.append("send tcp data, len=");
        sb.append(a2.length);
        sb.append(", data=");
        sb.append(bVar);
        sb.append(", use ssl: ");
        sb.append(aVar instanceof cn.jiguang.ca.b);
        sb.append(", send ");
        sb.append(a3 == 0 ? "succeed" : com.alipay.sdk.util.e.a);
        cn.jiguang.bq.d.c("TcpReporter", sb.toString());
        cn.jiguang.cb.b.a().b(i + 60000, 31000L, new a(context, gVar));
        cn.jiguang.cb.b.a().b(bVar.f + 50000, 15000L, new a(context, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, cn.jiguang.bv.g gVar) {
        cn.jiguang.ca.a aVar;
        if (gVar == null) {
            return;
        }
        try {
            Pair<Integer, cn.jiguang.ca.a> pair = this.c.get(gVar);
            if (pair != null && (aVar = (cn.jiguang.ca.a) pair.second) != null && !aVar.b()) {
                String d = cn.jiguang.cf.b.a().d(gVar.a, gVar.b, aVar.g);
                int a2 = aVar.a(gVar.a, gVar.b);
                cn.jiguang.bq.d.c("TcpReporter", "start tcp report socket(" + pair.first + "):" + gVar + ", code: " + a2);
                if (a2 != 0) {
                    a(context, gVar, 0);
                    cn.jiguang.cf.b.a().g(d, a2);
                } else {
                    cn.jiguang.bt.b.b(new a(context, 2, gVar), new int[0]);
                    cn.jiguang.cf.b.a().g(d, 0);
                    a aVar2 = new a(context, gVar);
                    while (!this.b.get()) {
                        try {
                            a(context, aVar.a(), gVar);
                            cn.jiguang.cb.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, aVar2);
                        } catch (f e2) {
                            if (e2.a != -997) {
                                cn.jiguang.bq.d.i("TcpReporter", "recv failed with error:" + e2);
                            }
                        }
                    }
                }
                a(context, gVar, 0);
                cn.jiguang.bq.d.i("TcpReporter", this.b.get() ? "Break receiving by wantStop" : "disconnected");
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.b("TcpReporter", "socket exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, cn.jiguang.bv.g gVar, int i) {
        int i2;
        StringBuilder sb;
        Pair<Integer, cn.jiguang.ca.a> remove = this.c.remove(gVar);
        if (remove != null) {
            i2 = ((Integer) remove.first).intValue();
            cn.jiguang.f.i.a((Closeable) remove.second);
        } else {
            i2 = 0;
        }
        ConcurrentHashMap<Integer, b> remove2 = this.d.remove(gVar);
        if (i == 0 && !cn.jiguang.f.a.e(context)) {
            i = -2;
        }
        if (remove2 == null || remove2.size() <= 0) {
            if (i2 > 0) {
                cn.jiguang.bq.d.c("TcpReporter", "socket(" + i2 + ") at " + gVar + " is disconnected, no task left");
                return;
            }
            return;
        }
        if (i == 0) {
            sb = new StringBuilder();
            sb.append("socket(");
            sb.append(i2);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, go on send waiting request");
        } else {
            sb = new StringBuilder();
            sb.append("socket(");
            sb.append(i2);
            sb.append(") at ");
            sb.append(gVar);
            sb.append(" is disconnected, finish waiting request, code=");
            sb.append(i);
        }
        cn.jiguang.bq.d.c("TcpReporter", sb.toString());
        for (b bVar : remove2.values()) {
            if (bVar != null) {
                cn.jiguang.cb.b.a().b(bVar.f + 50000);
                if (i == 0) {
                    a(context, bVar);
                } else {
                    a aVar = new a(context, 3, bVar);
                    aVar.f = i;
                    cn.jiguang.bt.b.b(aVar, new int[0]);
                }
            }
        }
    }

    private synchronized void a(Context context, cn.jiguang.bv.g gVar, b bVar) {
        String str;
        Pair<Integer, cn.jiguang.ca.a> pair = this.c.get(gVar);
        cn.jiguang.ca.a aVar = pair != null ? (cn.jiguang.ca.a) pair.second : null;
        boolean a2 = a(context, bVar.e);
        if (aVar == null) {
            this.c.put(gVar, new Pair<>(Integer.valueOf(b()), a2 ? new cn.jiguang.ca.b(30720, 19) : new cn.jiguang.ca.c(30720, 19)));
            a aVar2 = new a(context, 1, gVar);
            if (!a2 && cn.jiguang.bv.c.d(context)) {
                str = "FUTURE_TASK";
                cn.jiguang.cm.d.a(str, aVar2);
            }
            str = "ONCE_TASK";
            cn.jiguang.cm.d.a(str, aVar2);
        } else if (aVar.b()) {
            a(context, ((Integer) pair.first).intValue(), aVar, gVar, bVar);
        }
    }

    private void a(Context context, b bVar, int i) {
        ConcurrentHashMap<Integer, b> concurrentHashMap;
        if (bVar.g != null && (concurrentHashMap = this.d.get(bVar.g)) != null) {
            concurrentHashMap.remove(Integer.valueOf(bVar.f));
        }
        cn.jiguang.cb.b.a().b(bVar.f + 50000);
        a aVar = new a(context, 3, bVar);
        aVar.f = i;
        cn.jiguang.bt.b.b(aVar, new int[0]);
    }

    private void a(Context context, ByteBuffer byteBuffer, cn.jiguang.bv.g gVar) {
        if (byteBuffer != null) {
            try {
                if (byteBuffer.array() != null) {
                    cn.jiguang.bq.d.c("TcpReporter", "Received bytes - len:" + byteBuffer.array().length + ", ipPort: " + gVar);
                    if (byteBuffer.array().length != 19) {
                        a(gVar);
                        a(context, gVar, -1);
                        return;
                    }
                    byte b2 = byteBuffer.get(2);
                    if (b2 != 1 && b2 != 0) {
                        cn.jiguang.bq.d.i("TcpReporter", "wrong version " + ((int) b2));
                        a(gVar);
                        a(context, gVar, -1);
                        return;
                    }
                    short s = byteBuffer.getShort(15);
                    short s2 = byteBuffer.getShort(17);
                    cn.jiguang.bq.d.c("TcpReporter", "onResult seqId=" + ((int) s) + " code=" + ((int) s2));
                    cn.jiguang.cb.b.a().b(50000 + s);
                    b a2 = a(gVar, s);
                    if (a2 != null) {
                        if (s2 == 0) {
                            a aVar = new a(context, 3, a2);
                            aVar.f = s2;
                            cn.jiguang.bt.b.b(aVar, new int[0]);
                            return;
                        } else if (s2 == 401) {
                            a(context, gVar, s2);
                            return;
                        } else {
                            a(context, a2);
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                cn.jiguang.bq.d.i("TcpReporter", "tcp reporter onReceive err:" + th);
                return;
            }
        }
        cn.jiguang.bq.d.i("TcpReporter", "onReceive buffer is null");
    }

    private void a(cn.jiguang.bv.g gVar) {
        this.f.put(gVar, Long.valueOf(System.currentTimeMillis()));
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                HashMap hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (optJSONArray != null) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            cn.jiguang.bv.g a2 = cn.jiguang.bv.g.a(optJSONArray.getString(i));
                            if (a2 != null && a2.a()) {
                                linkedHashSet.add(a2);
                            }
                        }
                    }
                    hashMap.put(next, linkedHashSet);
                }
                if (hashMap.isEmpty()) {
                    return;
                }
                this.g = hashMap;
            } catch (JSONException unused) {
            }
        }
    }

    private boolean a(Context context, Set<String> set) {
        return cn.jiguang.bv.c.d(context) && !(set != null && set.contains("sdk_jid") && set.size() == 1);
    }

    private static byte[] a(Context context, long j, byte[] bArr) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.n());
        if (TextUtils.isEmpty(str)) {
            str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.o());
        }
        String e2 = cn.jiguang.f.g.e(str);
        String b2 = cn.jiguang.f.g.b(bArr);
        byte[] c = cn.jiguang.f.g.c(j + e2 + b2);
        if (c == null) {
            return new byte[16];
        }
        if (c.length == 16) {
            return c;
        }
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(c.length, 16));
        return bArr2;
    }

    private byte[] a(Context context, byte[] bArr, int i, int i2) {
        if (bArr == null || bArr.length == 0 || bArr.length > 30683) {
            return null;
        }
        cn.jiguang.cc.b bVar = new cn.jiguang.cc.b(bArr.length + 37);
        bVar.b(0);
        bVar.a(1);
        bVar.a(cn.jiguang.bx.b.a().b());
        long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue();
        bVar.b(longValue);
        bVar.a(a(context, longValue, bArr));
        bVar.a(i);
        bVar.b(i2);
        bVar.a(bArr);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    private static synchronized int b() {
        int i;
        synchronized (i.class) {
            i = (e + 1) % 10000;
            e = i;
        }
        return i;
    }

    private LinkedHashSet<cn.jiguang.bv.g> b(Context context, Set<String> set) {
        LinkedHashSet<cn.jiguang.bv.g> linkedHashSet = new LinkedHashSet<>();
        cn.jiguang.bv.g a2 = cn.jiguang.bv.g.a(cn.jiguang.bu.a.d());
        if (a2 == null || !a2.a()) {
            Set<cn.jiguang.bv.g> c = c(context, set);
            if (c != null) {
                for (cn.jiguang.bv.g gVar : c) {
                    if (gVar != null && gVar.a()) {
                        linkedHashSet.add(gVar);
                    }
                }
            }
        } else {
            linkedHashSet.add(a2);
        }
        cn.jiguang.bq.d.c("TcpReporter", "tcp report find urls=" + linkedHashSet);
        try {
            Iterator<Map.Entry<cn.jiguang.bv.g, Long>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                if (System.currentTimeMillis() - it.next().getValue().longValue() > 600000) {
                    it.remove();
                }
            }
            for (cn.jiguang.bv.g gVar2 : this.f.keySet()) {
                linkedHashSet.remove(gVar2);
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.d("TcpReporter", "remove black tcp urls err", th);
        }
        cn.jiguang.bq.d.c("TcpReporter", "tcp report find urls and remove black List Tcp Urls =" + linkedHashSet);
        return linkedHashSet;
    }

    private void b(Context context) {
        Map<String, Set<cn.jiguang.bv.g>> map = this.g;
        if (map == null || map.isEmpty()) {
            String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ae());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                a(new JSONObject(str));
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, cn.jiguang.bv.g gVar) {
        cn.jiguang.ca.a aVar;
        cn.jiguang.bq.d.c("TcpReporter", "socket at " + gVar + " is connected, deal with waiting request");
        ConcurrentHashMap<Integer, b> concurrentHashMap = this.d.get(gVar);
        Pair<Integer, cn.jiguang.ca.a> pair = this.c.get(gVar);
        if (pair == null) {
            return;
        }
        if (concurrentHashMap != null && (aVar = (cn.jiguang.ca.a) pair.second) != null && aVar.b()) {
            for (b bVar : concurrentHashMap.values()) {
                if (bVar != null && !bVar.i) {
                    a(context, ((Integer) pair.first).intValue(), aVar, gVar, bVar);
                }
            }
        }
        cn.jiguang.cb.b.a().b(((Integer) pair.first).intValue() + 60000, 31000L, new a(context, gVar));
    }

    private Set<cn.jiguang.bv.g> c(Context context, Set<String> set) {
        b(context);
        boolean a2 = a(context, set);
        String str = a2 ? "ssl" : "normal";
        if (set != null && !set.isEmpty()) {
            Set<cn.jiguang.bv.g> set2 = null;
            for (String str2 : set) {
                Set<cn.jiguang.bv.g> set3 = this.g.get(a(str2, a2));
                if (set3 != null && !set3.isEmpty()) {
                    if (set2 == null) {
                        set2 = set3;
                    } else {
                        set2.retainAll(set3);
                    }
                    if (set2.isEmpty()) {
                    }
                }
            }
            return set2;
        }
        return this.g.get(str);
    }

    public b a(Context context, JSONObject jSONObject, byte[] bArr, int i, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        b bVar = new b();
        bVar.b = jSONObject;
        bVar.a = i;
        bVar.c = bArr;
        bVar.d = file;
        bVar.e = set;
        bVar.f = a(context);
        bVar.j = reportCallBack;
        bVar.k = str;
        return bVar;
    }

    public void a(Context context, b bVar) {
        try {
            boolean z = bVar.h == null;
            if (z) {
                cn.jiguang.cb.b.a().a(context);
                bVar.h = b(context, bVar.e);
                cn.jiguang.bq.d.c("TcpReporter", "tcp report begin=" + bVar);
            }
            if (!cn.jiguang.f.a.e(context)) {
                a(context, bVar, -2);
                return;
            }
            if (bVar.h != null && !bVar.h.isEmpty()) {
                cn.jiguang.bv.g gVar = null;
                Iterator<cn.jiguang.bv.g> it = this.c.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    cn.jiguang.bv.g next = it.next();
                    if (bVar.h.contains(next)) {
                        cn.jiguang.bq.d.c("TcpReporter", "use exist ipPort=" + next);
                        gVar = next;
                        break;
                    }
                }
                if (gVar == null) {
                    Iterator<cn.jiguang.bv.g> it2 = bVar.h.iterator();
                    if (!it2.hasNext()) {
                        a(context, bVar, -1);
                        cn.jiguang.bq.d.c("TcpReporter", "use next no has ipPort ");
                        return;
                    }
                    gVar = it2.next();
                    cn.jiguang.bq.d.c("TcpReporter", "use next ipPort=" + gVar);
                }
                bVar.g = gVar;
                bVar.h.remove(gVar);
                if (z) {
                    cn.jiguang.cb.b.a().b(bVar.f + 50000, 15000L, new a(context, bVar));
                }
                ConcurrentHashMap<Integer, b> concurrentHashMap = this.d.get(gVar);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    this.d.put(gVar, concurrentHashMap);
                }
                bVar.i = false;
                concurrentHashMap.put(Integer.valueOf(bVar.f), bVar);
                a(context, gVar, bVar);
                return;
            }
            a(context, bVar, -1);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("TcpReporter", "tcp upload e:" + th);
        }
    }
}
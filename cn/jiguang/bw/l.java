package cn.jiguang.bw;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.internal.JConstants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public class l {
    private static volatile l a;
    private static final Object b = new Object();
    private long c = JConstants.DAY;
    private long d = 1800000;
    private final Map<String, Pair<LinkedHashSet<cn.jiguang.bv.g>, Long>> e = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a implements Callable<LinkedHashSet<cn.jiguang.bv.g>> {
        private String a;
        private l b;

        a(String str, l lVar) {
            this.a = str;
            this.b = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public LinkedHashSet<cn.jiguang.bv.g> call() {
            LinkedHashSet<cn.jiguang.bv.g> a = l.a(this.a);
            if (a != null && a.size() > 0) {
                this.b.a(this.a, new Pair(a, Long.valueOf(System.currentTimeMillis())));
            }
            return a;
        }
    }

    private l() {
    }

    private Pair<LinkedHashSet<cn.jiguang.bv.g>, Boolean> a(String str, long j, long j2) {
        Pair<LinkedHashSet<cn.jiguang.bv.g>, Long> pair = this.e.get(str);
        boolean z = pair == null || pair.first == null || ((LinkedHashSet) pair.first).size() == 0;
        long longValue = ((Long) (z ? cn.jiguang.g.b.a((Context) null, cn.jiguang.g.a.e(str)) : pair.second)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > longValue + j) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            String str2 = (String) cn.jiguang.g.b.a((Context) null, cn.jiguang.g.a.d(str));
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.split(",")) {
                    cn.jiguang.bv.g a2 = cn.jiguang.bv.g.a(str3);
                    if (a2 != null && a2.a()) {
                        linkedHashSet.add(a2);
                    }
                }
                this.e.put(str, new Pair<>(linkedHashSet, Long.valueOf(System.currentTimeMillis())));
            }
        } else {
            linkedHashSet = (LinkedHashSet) pair.first;
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return new Pair<>(linkedHashSet, Boolean.valueOf(currentTimeMillis > longValue + j2));
    }

    public static l a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new l();
                }
            }
        }
        return a;
    }

    public static LinkedHashSet<cn.jiguang.bv.g> a(String str) {
        String[] a2;
        e eVar;
        i a3;
        h[] b2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] b3 = b(str);
            cn.jiguang.bq.d.c("SRVLoader", "srv host:" + str);
            String a4 = cn.jiguang.cf.b.a().a(str);
            LinkedHashSet<cn.jiguang.bv.g> linkedHashSet = new LinkedHashSet<>();
            try {
                a2 = k.b().a();
            } catch (Throwable th) {
                cn.jiguang.bq.d.j("SRVLoader", "Get default ports error with Exception:" + th);
                cn.jiguang.cf.b.a().a(a4, 2);
            }
            if (a2 != null && a2.length != 0) {
                LinkedHashSet<InetAddress> linkedHashSet2 = new LinkedHashSet();
                cn.jiguang.by.b a5 = cn.jiguang.by.b.a();
                int length = a2.length;
                int i = 0;
                while (i < length) {
                    int i2 = i;
                    InetAddress a6 = a5.a((Context) null, a2[i], 3000L, false);
                    if (a6 != null) {
                        linkedHashSet2.add(a6);
                    }
                    i = i2 + 1;
                }
                for (InetAddress inetAddress : linkedHashSet2) {
                    try {
                        eVar = new e(o.a(null, new InetSocketAddress(inetAddress, 53), b3, System.currentTimeMillis() + 1000));
                        a3 = eVar.a();
                    } catch (IOException e) {
                        cn.jiguang.bq.d.i("SRVLoader", "tcp send to  err:" + e);
                    }
                    if (a3 == null) {
                        break;
                    }
                    for (h hVar : eVar.b(1)) {
                        if (hVar.d() == a3.g() && hVar.c() == a3.e() && hVar.b().equals(a3.d())) {
                            Iterator a7 = hVar.a();
                            while (a7.hasNext()) {
                                m mVar = (m) a7.next();
                                if (mVar.j() > 0) {
                                    String gVar = mVar.k().toString();
                                    if (!TextUtils.isEmpty(gVar)) {
                                        if (gVar.endsWith(".")) {
                                            gVar = gVar.substring(0, gVar.length() - 1);
                                        }
                                        cn.jiguang.bv.g gVar2 = new cn.jiguang.bv.g(gVar, mVar.j());
                                        if (gVar2.a()) {
                                            linkedHashSet.add(gVar2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                cn.jiguang.cf.b.a().a(a4, 0);
                return linkedHashSet;
            }
            return linkedHashSet;
        } catch (IOException e2) {
            cn.jiguang.bq.d.i("SRVLoader", "can't srv, create query:" + e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(String str, Pair<LinkedHashSet<cn.jiguang.bv.g>, Long> pair) {
        if (pair.first == null || ((LinkedHashSet) pair.first).size() <= 0 || pair.second == null) {
            return;
        }
        this.e.put(str, pair);
        StringBuilder sb = new StringBuilder();
        Iterator it = ((LinkedHashSet) pair.first).iterator();
        while (it.hasNext()) {
            sb.append(((cn.jiguang.bv.g) it.next()).toString());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        cn.jiguang.g.b.a((Context) null, cn.jiguang.g.a.d(str).a((cn.jiguang.g.a<String>) sb.toString()), cn.jiguang.g.a.e(str).a((cn.jiguang.g.a<Long>) pair.second));
    }

    private static byte[] b(String str) {
        return e.a(i.a(g.a(g.a(str), g.a), 33, 1)).c(65535);
    }

    public LinkedHashSet<cn.jiguang.bv.g> a(String str, long j) {
        LinkedHashSet<cn.jiguang.bv.g> linkedHashSet;
        StringBuilder sb;
        LinkedHashSet<cn.jiguang.bv.g> linkedHashSet2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Pair<LinkedHashSet<cn.jiguang.bv.g>, Boolean> a2 = a(str, this.c, this.d);
        if (a2 != null) {
            linkedHashSet = (a2.first == null || ((LinkedHashSet) a2.first).size() <= 0) ? null : (LinkedHashSet) a2.first;
            if (!((Boolean) a2.second).booleanValue()) {
                return linkedHashSet;
            }
        } else {
            linkedHashSet = null;
        }
        FutureTask futureTask = new FutureTask(new a(str, this));
        cn.jiguang.bt.b.c(futureTask, new int[0]);
        if (j == 0) {
            sb = new StringBuilder();
        } else {
            try {
                linkedHashSet2 = (LinkedHashSet) futureTask.get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                cn.jiguang.bq.d.i("SRVLoader", "run futureTask e:" + th);
            }
            if (linkedHashSet2 != null && linkedHashSet2.size() > 0) {
                cn.jiguang.bq.d.c("SRVLoader", "use resolved result=" + linkedHashSet2);
                return linkedHashSet2;
            }
            sb = new StringBuilder();
        }
        sb.append("use cache=");
        sb.append(linkedHashSet);
        cn.jiguang.bq.d.c("SRVLoader", sb.toString());
        return linkedHashSet;
    }
}
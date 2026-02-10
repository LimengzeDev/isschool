package cn.jiguang.by;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.bq.d;
import cn.jiguang.f.g;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public class b {
    private static volatile b a;
    private static final Object b = new Object();
    private long c = 36000000;
    private long d = 900000;
    private final Map<String, Pair<InetAddress[], Long>> e = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a implements Callable<InetAddress[]> {
        private Context a;
        private String b;
        private b c;

        a(Context context, String str, b bVar) {
            this.a = context;
            this.b = str;
            this.c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public InetAddress[] call() {
            InetAddress[] inetAddressArr;
            boolean z;
            String a = cn.jiguang.cf.b.a().a(this.b);
            try {
                inetAddressArr = InetAddress.getAllByName(this.b);
            } catch (UnknownHostException e) {
                e = e;
                inetAddressArr = null;
            }
            try {
                cn.jiguang.cf.b.a().a(a, 0);
            } catch (UnknownHostException e2) {
                e = e2;
                cn.jiguang.cf.b.a().a(a, 1);
                d.i("DNSLoader", "dns resolve failed:" + e);
                if (inetAddressArr != null) {
                }
                return inetAddressArr;
            }
            if (inetAddressArr != null || inetAddressArr.length <= 0) {
                return inetAddressArr;
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = 0;
            for (InetAddress inetAddress : inetAddressArr) {
                if (i < 3 && (inetAddress instanceof Inet4Address)) {
                    i++;
                } else if (i2 >= 3 || !(inetAddress instanceof Inet6Address)) {
                    z = false;
                    if (z) {
                        arrayList.add(inetAddress);
                        sb.append(inetAddress.getHostAddress());
                        sb.append(",");
                    }
                    if (i != 3 && i2 == 3) {
                        break;
                    }
                } else {
                    i2++;
                }
                z = true;
                if (z) {
                }
                if (i != 3) {
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            InetAddress[] inetAddressArr2 = (InetAddress[]) arrayList.toArray(new InetAddress[0]);
            long currentTimeMillis = System.currentTimeMillis();
            d.c("DNSLoader", "update dns cache url=" + this.b + " resolved=" + Arrays.toString(inetAddressArr2));
            this.c.e.put(this.b, new Pair(inetAddressArr2, Long.valueOf(currentTimeMillis)));
            try {
                sb.deleteCharAt(sb.length() - 1);
                cn.jiguang.g.b.a(this.a, cn.jiguang.g.a.b(this.b).a((cn.jiguang.g.a<String>) sb.toString()), cn.jiguang.g.a.c(this.b).a((cn.jiguang.g.a<Long>) Long.valueOf(currentTimeMillis)));
                return inetAddressArr2;
            } catch (Throwable unused) {
                return inetAddressArr2;
            }
        }
    }

    private b() {
    }

    private Pair<InetAddress[], Boolean> a(Context context, String str, long j, long j2) {
        InetAddress[] inetAddressArr;
        Pair<InetAddress[], Long> pair = this.e.get(str);
        boolean z = pair == null || pair.first == null;
        long longValue = ((Long) (z ? cn.jiguang.g.b.a(context, cn.jiguang.g.a.c(str)) : pair.second)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > longValue + j) {
            return null;
        }
        if (z) {
            inetAddressArr = a(context, str);
            if (inetAddressArr != null) {
                this.e.put(str, new Pair<>(inetAddressArr, Long.valueOf(longValue)));
            }
        } else {
            inetAddressArr = (InetAddress[]) pair.first;
        }
        if (inetAddressArr != null) {
            return new Pair<>(inetAddressArr, Boolean.valueOf(currentTimeMillis > longValue + j2));
        }
        return null;
    }

    public static b a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private InetAddress a(String str) {
        if (g.f(str) || g.g(str)) {
            try {
                return InetAddress.getByName(str);
            } catch (UnknownHostException e) {
                d.i("DNSLoader", "dns resolve failed:" + e);
            }
        }
        return null;
    }

    private InetAddress[] a(Context context, String str) {
        String str2 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.b(str));
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String[] split = str2.split(",");
        LinkedList linkedList = new LinkedList();
        for (String str3 : split) {
            InetAddress a2 = a(str3);
            if (a2 != null) {
                linkedList.add(a2);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return (InetAddress[]) linkedList.toArray(new InetAddress[0]);
    }

    public InetAddress a(Context context, String str, long j, boolean z) {
        InetAddress[] b2 = b(context, str, j, z);
        if (b2 == null || b2.length <= 0) {
            return null;
        }
        return b2[0];
    }

    public InetAddress[] b(Context context, String str, long j, boolean z) {
        InetAddress[] inetAddressArr;
        StringBuilder sb;
        String arrays;
        InetAddress[] inetAddressArr2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InetAddress a2 = a(str);
        if (a2 != null) {
            return new InetAddress[]{a2};
        }
        Pair<InetAddress[], Boolean> a3 = a(context, str, this.c, this.d);
        if (a3 != null) {
            inetAddressArr = a3.first != null ? (InetAddress[]) a3.first : null;
            if (!((Boolean) a3.second).booleanValue()) {
                if (z) {
                    cn.jiguang.bt.b.c(new FutureTask(new a(context, str, this)), new int[0]);
                }
                sb = new StringBuilder();
                sb.append("use cache=");
                arrays = Arrays.toString(inetAddressArr);
                sb.append(arrays);
                d.c("DNSLoader", sb.toString());
                return inetAddressArr;
            }
        } else {
            inetAddressArr = null;
        }
        FutureTask futureTask = new FutureTask(new a(context, str, this));
        cn.jiguang.bt.b.c(futureTask, new int[0]);
        if (j == 0) {
            sb = new StringBuilder();
        } else {
            try {
                d.c("DNSLoader", "waiting dns for " + str);
                inetAddressArr2 = (InetAddress[]) futureTask.get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                d.i("DNSLoader", "run futureTask e:" + th);
            }
            if (inetAddressArr2 != null) {
                d.c("DNSLoader", "use resolved result=" + Arrays.toString(inetAddressArr2));
                return inetAddressArr2;
            }
            sb = new StringBuilder();
        }
        sb.append("use cache=");
        arrays = Arrays.toString(inetAddressArr);
        sb.append(arrays);
        d.c("DNSLoader", sb.toString());
        return inetAddressArr;
    }
}
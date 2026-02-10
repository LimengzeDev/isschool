package cn.jiguang.at;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.common.m.f;
import cn.jiguang.common.m.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class c extends a {
    private static String a = "/proc/uid_stat";
    private static String b = "tcp_rcv";
    private static String c = "tcp_snd";

    private long a(List<f> list, String str) {
        long j = 0;
        if (list != null && !list.isEmpty()) {
            for (f fVar : list) {
                try {
                    if (!TextUtils.isEmpty(fVar.d) && fVar.d.contains(str) && fVar.g > j) {
                        j = fVar.g;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return j;
    }

    private List<j> b(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        List<f> a2 = cn.jiguang.common.n.e.a(context, 1);
        for (String str : list) {
            long a3 = a(a2, str);
            if (a3 > 0) {
                j jVar = new j();
                jVar.c = str;
                jVar.f = a3;
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }

    @Override // cn.jiguang.at.a
    public HashMap<String, cn.jiguang.common.m.c> a(Context context, List<String> list) {
        List<Integer> list2;
        int i;
        cn.jiguang.common.m.c cVar;
        HashMap<String, cn.jiguang.common.m.c> hashMap = new HashMap<>();
        if (context != null && list != null) {
            try {
            } catch (Throwable th) {
                cn.jiguang.w.a.f("CollectByTrafficUsage", "get app traffic usage data failed, " + th.getMessage());
            }
            if (!list.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 24) {
                    cn.jiguang.w.a.b("CollectByTrafficUsage", "no traffic usage, os_version: " + Build.VERSION.SDK_INT);
                    return hashMap;
                }
                cn.jiguang.w.a.b("CollectByTrafficUsage", "start collect active data by traffic usage, package size: " + list.size());
                List<j> b2 = b(context, list);
                if (b2.isEmpty()) {
                    cn.jiguang.w.a.b("CollectByTrafficUsage", "no traffic usage, os_version: " + Build.VERSION.SDK_INT);
                    return hashMap;
                }
                for (j jVar : b2) {
                    if (!hashMap.containsKey(jVar.c) || (cVar = hashMap.get(jVar.c)) == null || cVar.e.isEmpty() || cVar.e.get(0).longValue() < jVar.f) {
                        if (jVar.d > 0 || jVar.e > 0 || jVar.f > 0) {
                            cn.jiguang.common.m.c cVar2 = new cn.jiguang.common.m.c();
                            cVar2.a = jVar.c;
                            cVar2.g.add(Long.valueOf(jVar.d + jVar.e));
                            cVar2.e.add(Long.valueOf(jVar.f));
                            if (jVar.d <= 0 && jVar.e <= 0) {
                                list2 = cVar2.d;
                                i = 4;
                                list2.add(i);
                                hashMap.put(jVar.c, cVar2);
                            }
                            list2 = cVar2.d;
                            i = 2;
                            list2.add(i);
                            hashMap.put(jVar.c, cVar2);
                        }
                    }
                }
                cn.jiguang.w.a.b("CollectByTrafficUsage", "collect app active data by traffic usage, size: " + hashMap.size());
                return hashMap;
            }
        }
        cn.jiguang.w.a.f("CollectByTrafficUsage", "exception error, null is occur");
        return hashMap;
    }
}
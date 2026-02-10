package cn.jiguang.ax;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.widget.ActivityChooserView;
import cn.jiguang.internal.JConstants;
import java.util.HashMap;
import java.util.List;

public class e {
    private static HashMap<Integer, Pair<Long, Integer>> a = new HashMap<>();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static abstract class a implements b {
        @Override // cn.jiguang.ax.e.b
        public Object c() {
            return null;
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface b {
        Object a();

        void a(Object obj);

        Object b();

        Object c();
    }

    public static synchronized Object a(Context context, int i, int i2, long j, b bVar) {
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        synchronized (e.class) {
            Object obj2 = null;
            if (cn.jiguang.ar.a.a().g(i)) {
                return null;
            }
            if (i2 <= 0) {
                i2 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            }
            if (j <= 0) {
                j = JConstants.HOUR;
            }
            int d = cn.jiguang.ar.a.a().d(i);
            if (d == -1) {
                Object a2 = bVar.a();
                if (a(a2) && a(i, i2, j)) {
                    a2 = bVar.b();
                    if (a(a2)) {
                        str = "JMethodFreq";
                        str2 = " origin api  get value is null, configID=" + i;
                    } else {
                        bVar.a(a2);
                        obj = a2;
                        str3 = "JMethodFreq";
                        str4 = "get memory value is " + obj;
                    }
                } else {
                    str = "JMethodFreq";
                    str2 = "configID =" + i + " , fre control,user memory";
                }
                cn.jiguang.w.a.e(str, str2);
                obj = a2;
                str3 = "JMethodFreq";
                str4 = "get memory value is " + obj;
            } else if (d != 0) {
                if (System.currentTimeMillis() - cn.jiguang.ah.c.c(context, i) < d) {
                    obj = bVar.c();
                    if (a(obj)) {
                        obj = cn.jiguang.ah.c.a(context, i, true);
                    }
                } else {
                    if (a(i, i2, j)) {
                        obj2 = bVar.b();
                        if (a(obj2)) {
                            cn.jiguang.w.a.e("JMethodFreq", " origin api  get value is null, configID=" + i);
                        }
                    }
                    if (!a(obj2)) {
                        if (obj2 instanceof String) {
                            cn.jiguang.ah.c.a(context, i, (String) obj2, true);
                        }
                        cn.jiguang.ah.c.a(context, i, System.currentTimeMillis());
                    }
                    obj = obj2;
                }
                str3 = "JMethodFreq";
                str4 = "get disk value is " + obj;
            } else {
                obj = bVar.b();
                str3 = "JMethodFreq";
                str4 = "get method value is " + obj;
            }
            cn.jiguang.w.a.e(str3, str4);
            return obj;
        }
    }

    public static synchronized Object a(Context context, int i, int i2, b bVar) {
        Object a2;
        synchronized (e.class) {
            a2 = a(context, i, i2, 0L, bVar);
        }
        return a2;
    }

    public static synchronized Object a(Context context, int i, b bVar) {
        Object a2;
        synchronized (e.class) {
            a2 = a(context, i, 0, bVar);
        }
        return a2;
    }

    private static boolean a(int i, int i2, long j) {
        int intValue;
        long currentTimeMillis = System.currentTimeMillis();
        int i3 = 0;
        if (a.containsKey(Integer.valueOf(i))) {
            Pair<Long, Integer> pair = a.get(Integer.valueOf(i));
            if (Math.abs(currentTimeMillis - ((Long) pair.first).longValue()) < j || (intValue = ((Integer) pair.second).intValue()) >= i2) {
                return false;
            }
            i3 = intValue;
        }
        a.put(Integer.valueOf(i), new Pair<>(Long.valueOf(currentTimeMillis), Integer.valueOf(i3 + 1)));
        return true;
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof String) {
            return TextUtils.isEmpty((String) obj);
        }
        if (obj instanceof List) {
            return ((List) obj).isEmpty();
        }
        return false;
    }
}
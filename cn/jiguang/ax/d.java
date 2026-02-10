package cn.jiguang.ax;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.List;

public class d {
    private static ArrayList<Integer> a = new ArrayList<>();
    private static ArrayList<Integer> b = new ArrayList<>();
    private static String c;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static abstract class a implements b {
        @Override // cn.jiguang.ax.d.b
        public void b(Object obj) {
        }

        @Override // cn.jiguang.ax.d.b
        public Object c() {
            return null;
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface b {
        Object a();

        void a(Object obj);

        Object b();

        void b(Object obj);

        Object c();
    }

    static {
        a.add(Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR));
        a.add(Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST));
        a.add(1012);
        a.add(2000);
        a.add(Integer.valueOf((int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW));
        a.add(3334);
        c = "JMethodControl";
    }

    public static synchronized Object a(Context context, int i, long j, long j2, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, j, j2, true, false, true, true, false, false, true, bVar);
        }
        return a2;
    }

    public static synchronized Object a(Context context, int i, long j, long j2, boolean z, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, j, j2, true, false, true, z, false, false, true, bVar);
        }
        return a2;
    }

    private static synchronized Object a(Context context, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, b bVar) {
        synchronized (d.class) {
            if (z2) {
                cn.jiguang.w.a.e(c, "from cmd ,so get from api");
                return bVar.b();
            } else if (z4 && cn.jiguang.ar.a.a().g(i)) {
                String str = c;
                cn.jiguang.w.a.e(str, "configId= " + i + " is not collect");
                return null;
            } else if (bVar == null) {
                return null;
            } else {
                String str2 = c;
                cn.jiguang.w.a.e(str2, "configId= " + i + " isNeedUseApi=" + z5 + " isFrequency=" + z6);
                String str3 = c;
                cn.jiguang.w.a.e(str3, "interval time=" + j + " expireTime=" + j2 + " isNeedCache=" + z);
                Object a2 = bVar.a();
                String str4 = c;
                StringBuilder sb = new StringBuilder();
                sb.append("local memory result=");
                sb.append(a2);
                cn.jiguang.w.a.e(str4, sb.toString());
                if (a(a2)) {
                    a2 = bVar.c();
                    String str5 = c;
                    cn.jiguang.w.a.e(str5, "local cache result=" + a2);
                }
                if (a(a2)) {
                    a2 = cn.jiguang.ah.c.a(context, i, z7);
                    String str6 = c;
                    cn.jiguang.w.a.e(str6, "sp cache result=" + a2);
                }
                if (z5 && !z6) {
                    bVar.b(a2);
                    Object b2 = bVar.b();
                    a(context, i, b2, z, z7, bVar);
                    String str7 = c;
                    cn.jiguang.w.a.e(str7, "need use api, result=" + b2);
                    return b2;
                } else if (z6) {
                    String str8 = c;
                    cn.jiguang.w.a.e(str8, "is frequency, so use cache result=" + a2);
                    return a2;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!a(a2)) {
                        if (!z3) {
                            String str9 = c;
                            cn.jiguang.w.a.e(str9, "no need update,so use cache result=" + a2);
                            return a2;
                        }
                        long d = cn.jiguang.ah.c.d(context, i);
                        String str10 = c;
                        cn.jiguang.w.a.e(str10, "cacheTime=" + d);
                        if (Math.abs(currentTimeMillis - d) <= j2) {
                            bVar.a(a2);
                            return a2;
                        }
                        bVar.b(a2);
                        a2 = bVar.b();
                        String str11 = c;
                        cn.jiguang.w.a.e(str11, "result out of expire time, so new get from api result=" + a2);
                        a(context, i, a2, z, z7, bVar);
                        return a2;
                    }
                    long c2 = cn.jiguang.ah.c.c(context, i);
                    boolean z8 = Math.abs(currentTimeMillis - c2) >= j && !b.contains(Integer.valueOf(i));
                    String str12 = c;
                    cn.jiguang.w.a.e(str12, " isCanGetApi=" + z8 + "  lastApiTime  =" + c2 + " currentTime=" + currentTimeMillis + " hadCallMethod=" + b.contains(Integer.valueOf(i)));
                    if (!z8) {
                        String str13 = c;
                        cn.jiguang.w.a.e(str13, "return default result=" + a2);
                        return a2;
                    }
                    a2 = bVar.b();
                    if (a.contains(Integer.valueOf(i))) {
                        b.add(Integer.valueOf(i));
                    }
                    String str14 = c;
                    cn.jiguang.w.a.e(str14, "over interval time,  get api result=" + a2);
                    a(context, i, a2, z, z7, bVar);
                    return a2;
                }
            }
        }
    }

    public static synchronized Object a(Context context, int i, long j, boolean z, b bVar) {
        synchronized (d.class) {
            if (cn.jiguang.ar.a.a().g(i)) {
                String str = c;
                cn.jiguang.w.a.e(str, "configId= " + i + " is not collect");
                return null;
            } else if (bVar == null) {
                return null;
            } else {
                String str2 = c;
                cn.jiguang.w.a.e(str2, "configId= " + i + " isFromSDk=" + z);
                String str3 = c;
                StringBuilder sb = new StringBuilder();
                sb.append("interval time=");
                sb.append(j);
                cn.jiguang.w.a.e(str3, sb.toString());
                Object a2 = bVar.a();
                String str4 = c;
                cn.jiguang.w.a.e(str4, "local memory result=" + a2);
                if (a(a2)) {
                    a2 = bVar.c();
                    String str5 = c;
                    cn.jiguang.w.a.e(str5, "local cache result=" + a2);
                }
                boolean z2 = true;
                if (a(a2)) {
                    a2 = cn.jiguang.ah.c.a(context, i, true);
                    String str6 = c;
                    cn.jiguang.w.a.e(str6, "sp cache result=" + a2);
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z) {
                    long c2 = cn.jiguang.ah.c.c(context, i);
                    if (Math.abs(currentTimeMillis - c2) < j || b.contains(Integer.valueOf(i))) {
                        z2 = false;
                    }
                    String str7 = c;
                    cn.jiguang.w.a.e(str7, " isCanGetApi=" + z2 + "  lastApiTime  =" + c2 + " currentTime=" + currentTimeMillis + " hadCallMethod=" + b.contains(Integer.valueOf(i)));
                    if (z2) {
                        a2 = bVar.b();
                        if (a.contains(Integer.valueOf(i))) {
                            b.add(Integer.valueOf(i));
                        }
                        String str8 = c;
                        cn.jiguang.w.a.e(str8, "over interval time,  get api result=" + a2);
                        a(context, i, a2, true, true, bVar);
                    } else {
                        String str9 = c;
                        cn.jiguang.w.a.e(str9, "return default result=" + a2);
                    }
                }
                return a2;
            }
        }
    }

    public static synchronized Object a(Context context, int i, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, 0L, 0L, true, false, false, true, false, false, true, bVar);
        }
        return a2;
    }

    public static synchronized Object a(Context context, int i, boolean z, boolean z2, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, 0L, 0L, true, false, false, true, z, z2, true, bVar);
        }
        return a2;
    }

    private static void a(Context context, int i, Object obj, boolean z, boolean z2, b bVar) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!a(obj)) {
            bVar.a(obj);
            if (z) {
                cn.jiguang.ah.c.a(context, i, (String) obj, z2);
                cn.jiguang.ah.c.b(context, i, currentTimeMillis);
            }
        }
        cn.jiguang.ah.c.a(context, i, currentTimeMillis);
    }

    private static boolean a(Object obj) {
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

    public static synchronized Object b(Context context, int i, long j, long j2, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, j, j2, true, false, true, false, false, false, true, bVar);
        }
        return a2;
    }

    public static synchronized Object b(Context context, int i, long j, long j2, boolean z, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, j, j2, false, z, true, true, false, false, true, bVar);
        }
        return a2;
    }

    public static synchronized Object b(Context context, int i, boolean z, boolean z2, b bVar) {
        Object a2;
        synchronized (d.class) {
            a2 = a(context, i, 0L, 0L, true, false, false, z, false, false, z2, bVar);
        }
        return a2;
    }
}
package cn.jiguang.ar;

import com.amap.api.services.core.AMapException;
import com.company.NetSDK.CFG_SPLITMODE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class b {
    private static boolean i;
    private static boolean j;
    private static boolean k;
    public static ArrayList<Integer> a = new ArrayList<>();
    public static ArrayList<Integer> b = new ArrayList<>();
    public static ArrayList<Integer> c = new ArrayList<>();
    public static ArrayList<Integer> d = new ArrayList<>();
    public static ArrayList<Integer> e = new ArrayList<>();
    public static int f = 0;
    public static int g = 0;
    public static int h = 0;
    private static AtomicInteger l = new AtomicInteger(0);

    static {
        b.add(Integer.valueOf((int) AMapException.CODE_AMAP_SERVICE_MAINTENANCE));
        b.add(Integer.valueOf((int) AMapException.CODE_AMAP_ID_NOT_EXIST));
        b.add(2000);
        b.add(Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR));
        b.add(2003);
        b.add(Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST));
        b.add(2006);
        b.add(2007);
        b.add(2008);
        b.add(2009);
        b.add(2010);
        b.add(2011);
        b.add(2012);
        b.add(2013);
        a.add(1001);
        a.add(1000);
        a.add(1007);
        a.add(1003);
        a.add(1005);
        a.add(1008);
        a.add(1006);
        a.add(1010);
        a.add(1012);
        a.add(1013);
        c.add(3006);
        c.add(3008);
        c.add(Integer.valueOf((int) AMapException.CODE_AMAP_OVER_DIRECTION_RANGE));
        c.add(Integer.valueOf((int) AMapException.CODE_AMAP_ROUTE_FAIL));
        c.add(3004);
        c.add(3001);
        c.add(3012);
        c.add(3013);
        c.add(3000);
        c.add(3007);
        c.add(Integer.valueOf((int) CFG_SPLITMODE.SPLITMODE_EOF));
        c.add(3011);
        c.add(3010);
        c.add(3009);
        c.add(3014);
        c.add(3015);
        c.add(3016);
        c.add(3017);
    }

    public static synchronized void a() {
        synchronized (b.class) {
            try {
                d.clear();
                e.clear();
                i = b();
                j = d();
                k = c();
                cn.jiguang.w.a.b("JDataConfigManager", "updateCollectConfig isPluginJPus=" + i + " isPluginJOperate=" + j + " isPluginVerification=" + k);
                if (i) {
                    d.addAll(a);
                }
                if (j) {
                    d.addAll(b);
                }
                if (k) {
                    d.addAll(c);
                }
                cn.jiguang.w.a.b("JDataConfigManager", "updateCollectConfig default mDisableDatas=" + e);
                cn.jiguang.w.a.b("JDataConfigManager", "updateCollectConfig default mEnableDatas=" + d);
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(int i2) {
        String valueOf = String.valueOf(i2);
        if (valueOf.startsWith(String.valueOf(1000).substring(0, 1))) {
            f = i2;
        } else if (valueOf.startsWith(String.valueOf(2000).substring(0, 1))) {
            g = i2;
        } else if (valueOf.startsWith(String.valueOf(3000).substring(0, 1))) {
            h = i2;
        }
    }

    public static synchronized void a(List<Integer> list, List<Integer> list2) {
        synchronized (b.class) {
            try {
                d.clear();
                e.clear();
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                if (list == null) {
                    list = new ArrayList<>();
                }
                HashSet<Integer> hashSet = new HashSet(list2);
                HashSet<Integer> hashSet2 = new HashSet(list);
                if (i) {
                    hashSet.addAll(a);
                }
                if (j) {
                    hashSet.addAll(b);
                }
                if (k) {
                    hashSet.addAll(c);
                }
                for (Integer num : hashSet2) {
                    int intValue = num.intValue();
                    if (!list2.contains(Integer.valueOf(intValue))) {
                        e.add(Integer.valueOf(intValue));
                    }
                }
                for (Integer num2 : hashSet) {
                    int intValue2 = num2.intValue();
                    if (!list.contains(Integer.valueOf(intValue2))) {
                        d.add(Integer.valueOf(intValue2));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized boolean a(Object obj) {
        synchronized (b.class) {
            try {
                f = -1;
                g = -1;
                h = -1;
                if (obj instanceof List) {
                    for (Integer num : (List) obj) {
                        a(num.intValue());
                    }
                } else {
                    a(((Integer) obj).intValue());
                }
                if (i && !a.contains(Integer.valueOf(f))) {
                    cn.jiguang.w.a.b("JDataConfigManager", "isPluginJPush is true,not can control");
                    return false;
                } else if (j && !b.contains(Integer.valueOf(g))) {
                    cn.jiguang.w.a.b("JDataConfigManager", "isIsPluginJOperate is true,not can control");
                    return false;
                } else if (!k || c.contains(Integer.valueOf(h))) {
                    return true;
                } else {
                    cn.jiguang.w.a.b("JDataConfigManager", "isPluginVerification is true,not can control");
                    return false;
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.b("JDataConfigManager", "isUserCanControlData throwable=" + th);
                return false;
            }
        }
    }

    private static boolean b() {
        try {
            if ((l.intValue() & 1) != 0) {
                return i;
            }
            l.addAndGet(1);
            Class.forName("cn.jpush.android.api.JPushInterface");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static boolean c() {
        try {
            if ((l.intValue() & 64) != 0) {
                return k;
            }
            l.addAndGet(64);
            Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static boolean d() {
        try {
            if ((l.intValue() & 2048) != 0) {
                return j;
            }
            l.addAndGet(2048);
            Class.forName("cn.jiguang.joperate.api.JOperateInterface");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
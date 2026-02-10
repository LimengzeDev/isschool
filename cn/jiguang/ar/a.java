package cn.jiguang.ar;

import android.content.Context;
import android.util.ArrayMap;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ah.d;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

public class a {
    public static Map<String, Integer> a;
    private static Map<Integer, Boolean> d;
    private static ArrayList<Integer> e;
    private static Map<Integer, Integer[]> f;
    private static ArrayList<Integer> g;
    private static ArrayList<Integer> h;
    private static a i;
    public ArrayList<String[]> b;
    private Map<Integer, cn.jiguang.ax.a> c;
    private boolean j = false;
    private Context k;

    static {
        ArrayMap arrayMap = new ArrayMap();
        a = arrayMap;
        arrayMap.put("JDevice", 1000);
        a.put("JLocation", 1500);
        a.put("JArp", Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT));
        a.put("JAppAll", 1100);
        a.put("JAppMovement", 1101);
        a.put("JAppPermission", Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_CM_CFG_VIDEOIN_SWITCHMODE));
        a.put("JAppRunning", 1102);
        a.put("JAppSdk", 1103);
        a.put("JDeviceBattery", 1200);
        a.put("JLocationv2", 1500);
        a.put("JDeviceIds", Integer.valueOf((int) AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR));
        a.put("uid", Integer.valueOf((int) PushConstants.DOWN_LOAD_LARGE_ICON_ERROR));
        a.put("JAppActive", Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_COMPRESSION));
        a.put("JDataCollectStatistic", Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE));
        a.put("JAppProbe", Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAP_INFO));
        a.put("JDeviceMac", 2700);
        a.put("JDeviceIp", 2800);
        d = new ArrayMap();
        ArrayList<Integer> arrayList = new ArrayList<>();
        e = arrayList;
        arrayList.add(1800);
        ArrayMap arrayMap2 = new ArrayMap();
        f = arrayMap2;
        arrayMap2.put(1022, new Integer[]{1023, 1024, 1025});
        g = new ArrayList<Integer>() { // from class: cn.jiguang.ar.a.1
            {
                add(2000);
                add(Integer.valueOf((int) AMapException.CODE_AMAP_SERVICE_MAINTENANCE));
                add(2008);
                add(2009);
                add(2010);
                add(2011);
                add(2012);
                add(Integer.valueOf((int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW));
                add(1009);
                add(Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW));
            }
        };
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        h = arrayList2;
        arrayList2.add(Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW));
        h.add(Integer.valueOf((int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW));
        h.add(1009);
        i = null;
    }

    private a() {
    }

    private long a(Date date) {
        if (date == null) {
            return 0L;
        }
        Date date2 = new Date();
        date2.setHours(date.getHours());
        date2.setMinutes(date.getMinutes());
        date2.setSeconds(date.getSeconds());
        return (date2.getTime() / 1000) * 1000;
    }

    public static a a() {
        if (i == null) {
            synchronized (a.class) {
                if (i == null) {
                    i = new a();
                }
                i.b = new ArrayList<>();
                i.c = new ArrayMap();
            }
        }
        return i;
    }

    private boolean i(int i2) {
        return (i2 < 2000 || i2 >= 2300 || i2 == 2004 || i2 == 2005 || i2 == 2007) ? false : true;
    }

    public void a(Context context) {
        if (context != null) {
            this.k = context;
        }
    }

    public void a(cn.jiguang.ax.a aVar) {
        int a2;
        try {
            if (this.c == null) {
                this.c = new ArrayMap();
            }
            if (aVar != null && !this.c.containsKey(Integer.valueOf(aVar.a()))) {
                this.c.put(Integer.valueOf(aVar.a()), aVar);
            }
            if (aVar == null || aVar.a() >= 2000 || (a2 = (aVar.a() / 100) * 100) == 1100 || this.c.containsKey(Integer.valueOf(a2))) {
                return;
            }
            cn.jiguang.ax.a aVar2 = new cn.jiguang.ax.a();
            aVar2.a(a2);
            aVar2.a(true);
            aVar2.b(aVar.c());
            aVar2.e(aVar.f());
            aVar2.d(aVar.e());
            aVar2.f(aVar.g());
            aVar2.g(aVar.h());
            aVar2.h(aVar.i());
            this.c.put(Integer.valueOf(a2), aVar2);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "addConfig failed :" + th);
        }
    }

    public synchronized void a(String str) {
        try {
            Map<String, Integer> map = a;
            if (map != null) {
                Integer num = map.get(str);
                Map<Integer, Boolean> map2 = d;
                if (map2 != null && num != null && !map2.containsKey(num)) {
                    cn.jiguang.w.a.b("JDataConfigManager", "mark first collect delay :" + str + ":" + num);
                    d.put(num, true);
                }
            }
        } finally {
        }
    }

    public boolean a(int i2) {
        return a(i2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fb, code lost:
        if (java.lang.Math.abs(r10 - r12) >= r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0188, code lost:
        if (r5 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018a, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018b, code lost:
        if (r6 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018d, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(int i2, boolean z) {
        boolean a2;
        boolean b;
        Map<Integer, cn.jiguang.ax.a> map;
        boolean z2;
        boolean z3;
        String str;
        try {
            a2 = c.a().a(i2);
            b = c.a().b(i2);
            map = this.c;
            z2 = true;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "check config enable error:" + th);
        }
        if (map != null && map.size() != 0) {
            if (e.contains(Integer.valueOf(i2))) {
                return true;
            }
            Integer[] numArr = f.get(Integer.valueOf(i2));
            if (numArr != null && numArr.length > 0) {
                for (Integer num : numArr) {
                    int intValue = num.intValue();
                    if (a(intValue)) {
                        cn.jiguang.ax.a aVar = this.c.get(Integer.valueOf(intValue));
                        if (aVar != null) {
                            aVar.a(i2);
                            if (!this.c.containsKey(Integer.valueOf(i2))) {
                                this.c.put(Integer.valueOf(i2), aVar);
                            }
                        }
                        return true;
                    }
                }
            }
            cn.jiguang.ax.a aVar2 = this.c.get(Integer.valueOf(i2));
            boolean b2 = aVar2 != null ? aVar2.b() : false;
            long currentTimeMillis = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            int i3 = 0;
            while (true) {
                if (i3 >= this.b.size()) {
                    z3 = false;
                    break;
                }
                String[] strArr = this.b.get(i3);
                if (a(simpleDateFormat.parse(strArr[1])) > currentTimeMillis && currentTimeMillis > a(simpleDateFormat.parse(strArr[0]))) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (aVar2 != null) {
                int d2 = aVar2.d() * 1000;
                long i4 = d.i(this.k) * 1000;
                long f2 = d.f(this.k);
                if (0 == f2) {
                    if (i(i2)) {
                    }
                    z2 = false;
                }
            } else {
                z2 = z3;
            }
            boolean z4 = z2;
            if (z) {
                if ((b2 && a2) || (b2 && !b)) {
                    cn.jiguang.w.a.b("JDataConfigManager", "config " + i2 + " enable:" + z4);
                    return z4;
                }
                str = "config " + i2 + " permission not enable";
            } else if (b2) {
                cn.jiguang.w.a.b("JDataConfigManager", "config " + i2 + " enable:" + z4);
                return z4;
            } else {
                str = "config " + i2 + " permission not enable";
            }
            cn.jiguang.w.a.b("JDataConfigManager", str);
            return false;
        }
        String str2 = "enable";
        if (h.contains(Integer.valueOf(i2))) {
            cn.jiguang.w.a.b("JDataConfigManager", "config map is null, noMapWhiteIDs contains " + i2 + "enable");
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("config map is null, config ");
        sb.append(i2);
        if (i2 < 2000) {
            str2 = " not enable";
        }
        sb.append(str2);
        cn.jiguang.w.a.b("JDataConfigManager", sb.toString());
        return i(i2);
    }

    public synchronized int b(int i2) {
        Map<Integer, Boolean> map;
        cn.jiguang.ax.a aVar;
        try {
            map = d;
        } finally {
            return 0;
        }
        if (map == null || !map.containsKey(Integer.valueOf(i2))) {
            Map<Integer, cn.jiguang.ax.a> map2 = this.c;
            if (map2 != null && map2.containsKey(Integer.valueOf(i2)) && (aVar = this.c.get(Integer.valueOf(i2))) != null) {
                return aVar.c() * 1000;
            }
            return 0;
        }
        return 0;
    }

    public long b(String str) {
        cn.jiguang.ax.a aVar;
        try {
            Map<String, Integer> map = a;
            if (map != null) {
                Integer num = map.get(str);
                Map<Integer, cn.jiguang.ax.a> map2 = this.c;
                return (map2 == null || num == null || !map2.containsKey(num) || (aVar = this.c.get(num)) == null) ? JConstants.DAY : aVar.f() * 60 * 1000;
            }
            return JConstants.DAY;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "get clt interval  failed :" + th);
            return JConstants.DAY;
        }
    }

    public void b() {
        this.b = new ArrayList<>();
        this.c = new ArrayMap();
    }

    public void b(Context context) {
        if (this.j) {
            return;
        }
        synchronized (a.class) {
            if (this.j) {
                return;
            }
            cn.jiguang.ax.c.a().b(context);
            this.j = true;
        }
    }

    public boolean b(int i2, boolean z) {
        String str;
        boolean z2 = false;
        if (d.j()) {
            if (a().a(i2, z) && !cn.jiguang.ah.c.a(i2)) {
                z2 = true;
            }
            str = "configId is " + i2 + ", isCanCollect is " + z2;
        } else {
            str = "isCanCollect isAuth " + d.j();
        }
        cn.jiguang.w.a.b("JDataConfigManager", str);
        return z2;
    }

    public int c(int i2) {
        cn.jiguang.ax.a aVar;
        try {
            Map<Integer, cn.jiguang.ax.a> map = this.c;
            if (map != null && map.containsKey(Integer.valueOf(i2)) && (aVar = this.c.get(Integer.valueOf(i2))) != null) {
                return aVar.h();
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "get bg interval  failed :" + th);
        }
        return g.contains(Integer.valueOf(i2)) ? -1 : 0;
    }

    public long c(String str) {
        cn.jiguang.ax.a aVar;
        try {
            Map<String, Integer> map = a;
            if (map != null) {
                Integer num = map.get(str);
                Map<Integer, cn.jiguang.ax.a> map2 = this.c;
                if (map2 == null || num == null || !map2.containsKey(num) || (aVar = this.c.get(num)) == null) {
                    return 0L;
                }
                return aVar.d() * 1000;
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public int d(int i2) {
        cn.jiguang.ax.a aVar;
        int i3 = 0;
        try {
            Map<Integer, cn.jiguang.ax.a> map = this.c;
            if (map != null && i2 > 0 && map.containsKey(Integer.valueOf(i2)) && (aVar = this.c.get(Integer.valueOf(i2))) != null) {
                i3 = aVar.i();
                if (i3 > 0) {
                    i3 = i3 * 60 * 1000;
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "get method interval  failed :" + th);
        }
        cn.jiguang.w.a.b("JDataConfigManager", "configId is " + i2 + ", method freq is " + i3);
        return i3;
    }

    public long d(String str) {
        cn.jiguang.ax.a aVar;
        try {
            Map<String, Integer> map = a;
            if (map != null) {
                Integer num = map.get(str);
                Map<Integer, cn.jiguang.ax.a> map2 = this.c;
                return (map2 == null || num == null || !map2.containsKey(num) || (aVar = this.c.get(num)) == null) ? JConstants.DAY : aVar.f() * 60 * 1000;
            }
            return JConstants.DAY;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "get rpt interval  failed :" + th);
            return JConstants.DAY;
        }
    }

    public boolean e(int i2) {
        String str;
        boolean z = false;
        if (d.j()) {
            if (a().a(i2) && !cn.jiguang.ah.c.a(i2)) {
                z = true;
            }
            str = "configId is " + i2 + ", isCanCollect is " + z;
        } else {
            str = "isCanCollect isAuth " + d.j();
        }
        cn.jiguang.w.a.b("JDataConfigManager", str);
        return z;
    }

    public boolean f(int i2) {
        if (!d.j()) {
            cn.jiguang.w.a.b("JDataConfigManager", "isConfigCanCollect isAuth " + d.j());
            return false;
        }
        boolean a2 = a().a(i2);
        cn.jiguang.w.a.b("JDataConfigManager", "configId is " + i2 + ", isConfigCanCollect is " + a2);
        return a2;
    }

    public boolean g(int i2) {
        String str;
        boolean z = true;
        if (d.j()) {
            if (a().a(i2) && !cn.jiguang.ah.c.a(i2)) {
                z = false;
            }
            str = "configId is " + i2 + ", isNotCollect is " + z;
        } else {
            str = "isNotCollect isAuth " + d.j();
        }
        cn.jiguang.w.a.b("JDataConfigManager", str);
        return z;
    }

    public boolean h(int i2) {
        boolean a2 = c.a().a(i2);
        boolean b = c.a().b(i2);
        cn.jiguang.w.a.b("JDataConfigManager", "isUserEnable with configId: " + i2 + " { containEnableDatas: " + a2 + ", containDisableDatas: " + b);
        return a2 || !b;
    }
}
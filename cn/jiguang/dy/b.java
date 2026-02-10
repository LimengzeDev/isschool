package cn.jiguang.dy;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.bj.e;
import cn.jiguang.bj.g;
import cn.jiguang.bj.i;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class b {
    private static volatile b a;
    private static Map<Integer, String> b = new ConcurrentHashMap();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        boolean a(File file);
    }

    private b() {
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    public static Object a(Context context, int i, int i2, Object obj) {
        int i3;
        String str;
        char c;
        String str2;
        String str3;
        try {
            int a2 = cn.jiguang.bf.c.a().a(context, i);
            try {
                cn.jiguang.bi.b.b("JDB", "context:" + context + ",pluginId:" + i + ",type:" + i2 + ",o:" + obj);
                String a3 = i.a("K9Ow/j0uADRPpP0ZrnpQ3A==", e.e);
                if (i2 == 0 || i2 == 1) {
                    Map<String, String> c2 = c(context, i);
                    if (c2 != null && !c2.isEmpty()) {
                        String str4 = c2.get("p");
                        String str5 = c2.get("o");
                        String str6 = c2.get("l");
                        if (i2 == 0) {
                            c = 2;
                            str = a3;
                            c.a().a(context, i, a2, cn.jiguang.bg.a.e, 0, null);
                        } else {
                            str = a3;
                            c = 2;
                        }
                        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                            String a4 = i.a("Vd1zcNfZVmpqw+2NKX98sOf8ivTVMeqdIaqCpaA/CRg=", e.e);
                            Object invoke = Context.class.getMethod(i.a("STVo4dDOk4G2wtqJZNmnGg==", e.e), new Class[0]).invoke(context, new Object[0]);
                            if (i2 == 0) {
                                Class<?> cls = Class.forName(i.a("Zaqi7qnhpEu8dzobKmLDqlzxa1KuKDP47tarZAn48u8=", e.e));
                                Class<?>[] clsArr = new Class[4];
                                clsArr[0] = String.class;
                                clsArr[1] = String.class;
                                clsArr[c] = String.class;
                                clsArr[3] = Class.forName(a4);
                                Constructor<?> constructor = cls.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[0] = str4;
                                objArr[1] = str5;
                                objArr[c] = str6;
                                objArr[3] = invoke;
                                Object newInstance = constructor.newInstance(objArr);
                                if (newInstance == null) {
                                    c.a().a(context, i, a2, cn.jiguang.bg.a.e, 2, "create DexClassLoader failed");
                                }
                                return newInstance;
                            }
                            String a5 = cn.jiguang.bf.a.a(i, 3);
                            cn.jiguang.bi.b.b("JDB", "diy c l:" + a5);
                            Object newInstance2 = ((Class) obj.getClass().getMethod(str, String.class).invoke(obj, a5)).getConstructor(String.class, String.class, String.class, Class.forName(a4)).newInstance(str4, str5, str6, invoke);
                            try {
                                if (!TextUtils.isEmpty(str4)) {
                                    if (b.containsKey(Integer.valueOf(i))) {
                                        b.remove(Integer.valueOf(i));
                                    }
                                    File file = new File(str4);
                                    if (file.exists()) {
                                        file.delete();
                                        cn.jiguang.bi.b.b("JDB", "d d file success:" + file.getAbsolutePath());
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            c.a().a(context, i, a2, cn.jiguang.bg.a.e, 1, null);
                            return newInstance2;
                        }
                        c.a().a(context, i, a2, cn.jiguang.bg.a.e, 2, "parameter empty");
                        return null;
                    }
                    return null;
                } else if (i2 != 2) {
                    return null;
                } else {
                    String a6 = cn.jiguang.bf.a.a(i, 0);
                    String a7 = cn.jiguang.bf.a.a(i, 1);
                    String a8 = cn.jiguang.bf.a.a(i, 2);
                    cn.jiguang.bi.b.b("JDB", "impClass:" + a6 + ",forClass:" + a7 + ",forField:" + a8);
                    try {
                        Object newInstance3 = ((Class) obj.getClass().getMethod(a3, String.class).invoke(obj, a6)).newInstance();
                        Class<?> cls2 = Class.forName(a7);
                        Field declaredField = cls2.getDeclaredField(a8);
                        declaredField.setAccessible(true);
                        declaredField.set(cls2, newInstance3);
                        str2 = a7;
                        str3 = a8;
                        try {
                            c.a().a(context, i, a2, cn.jiguang.bg.a.a, 1, null);
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            cn.jiguang.bi.b.e("JDB", "d e:" + th);
                            c a9 = c.a();
                            cn.jiguang.bg.a aVar = cn.jiguang.bg.a.a;
                            a9.a(context, i, a2, aVar, 2, "15 load impClass:" + a6 + ",forClass:" + str2 + ",forField:" + str3 + ", error :" + th.getMessage());
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = a7;
                        str3 = a8;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                i3 = a2;
                cn.jiguang.bi.b.e("JDB", "d failed " + th.getMessage());
                c a10 = c.a();
                cn.jiguang.bg.a aVar2 = cn.jiguang.bg.a.a;
                a10.a(context, i, i3, aVar2, 2, "16 load failed , error :" + th.getMessage());
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            i3 = -1;
        }
    }

    public static String a(Context context, cn.jiguang.bg.c cVar) {
        String absolutePath = cn.jiguang.bf.b.c(context, cVar.s, cVar.m, cVar.o).getAbsolutePath();
        cn.jiguang.bi.b.b("JDB", "o:" + absolutePath);
        return absolutePath;
    }

    public static String a(Context context, cn.jiguang.bg.c cVar, boolean z) {
        String str;
        File a2 = cn.jiguang.bf.a.a(context, cVar, true);
        if (a2 != null) {
            str = a2.getAbsolutePath();
            cn.jiguang.bi.b.b("JDB", "p:" + str);
            if (z) {
                c.a().a(context, cVar.m, cVar.o, cn.jiguang.bg.a.c, 1, null);
            }
        } else {
            if (z) {
                c.a().a(context, cVar.m, cVar.o, cn.jiguang.bg.a.c, 2, "Plugin file validate check failed");
            }
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                if (b.get(Integer.valueOf(cVar.m)) != null) {
                    String str2 = b.get(Integer.valueOf(cVar.m));
                    if (new File(str2).exists()) {
                        return str2;
                    }
                }
            } catch (Throwable unused) {
            }
            c.a().a(context, cVar.m, cVar.o, cn.jiguang.bg.a.d, 0, null);
            File a3 = cn.jiguang.bf.b.a(context, new File(str), cVar.m, cVar.o, e.d);
            if (a3 == null || !a3.exists()) {
                cn.jiguang.bi.b.b("JDB", "d failed,clear p");
                cn.jiguang.bf.a.a(context, cVar);
                str = "";
            } else {
                String absolutePath = a3.getAbsolutePath();
                try {
                    b.put(Integer.valueOf(cVar.m), absolutePath);
                    if (z) {
                        c.a().a(context, cVar.m, cVar.o, cn.jiguang.bg.a.d, 1, null);
                    }
                } catch (Throwable th) {
                    if (z) {
                        c a4 = c.a();
                        int i = cVar.m;
                        int i2 = cVar.o;
                        cn.jiguang.bg.a aVar = cn.jiguang.bg.a.d;
                        a4.a(context, i, i2, aVar, 2, "11 add pluginCache error:" + th.getMessage());
                    }
                }
                str = absolutePath;
            }
        }
        cn.jiguang.bi.b.b("JDB", "end p:" + str);
        return str;
    }

    private static boolean a(Context context, cn.jiguang.bg.c cVar, int i) {
        String a2 = cn.jiguang.bf.a.a(i, 4);
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(a2);
            cn.jiguang.bi.b.b("JDB", "p c vc:" + parseInt + ",p vc:" + cVar.o);
            if (parseInt >= cVar.o) {
                cn.jiguang.bf.a.a(context, cVar);
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static String b(Context context, cn.jiguang.bg.c cVar) {
        String absolutePath = cn.jiguang.bf.b.b(context, cVar.s, cVar.m, cVar.o).getAbsolutePath();
        cn.jiguang.bi.b.b("JDB", "l:" + absolutePath);
        return absolutePath;
    }

    public static Map<String, String> c(Context context, int i) {
        c a2;
        cn.jiguang.bg.a aVar;
        int i2;
        String str;
        int a3 = cn.jiguang.bf.c.a().a(context, i);
        c.a().a(context, i, a3, cn.jiguang.bg.a.b, 0, null);
        cn.jiguang.bg.c b2 = cn.jiguang.bf.a.b(context, i);
        if (b2 == null) {
            a2 = c.a();
            aVar = cn.jiguang.bg.a.b;
            i2 = 2;
            str = "pluginInfo is null";
        } else {
            a3 = b2.o;
            c.a().a(context, i, a3, cn.jiguang.bg.a.b, 1, null);
            c.a().a(context, i, a3, cn.jiguang.bg.a.c, 0, null);
            if (a(context, b2, i)) {
                String a4 = a(context, b2, true);
                if (TextUtils.isEmpty(a4)) {
                    return null;
                }
                String a5 = a(context, b2);
                String b3 = b(context, b2);
                HashMap hashMap = new HashMap();
                hashMap.put("p", a4);
                hashMap.put("o", a5);
                hashMap.put("l", b3);
                return hashMap;
            }
            a2 = c.a();
            aVar = cn.jiguang.bg.a.c;
            i2 = 2;
            str = "checkLocalVcode failed";
        }
        a2.a(context, i, a3, aVar, i2, str);
        return null;
    }

    public void a(Context context, int i, String str) {
        cn.jiguang.bi.b.b("JDB", "up :" + i);
        a(context, i, str, (a) null);
    }

    public void a(Context context, int i, String str, a aVar) {
        if (g.b(context)) {
            cn.jiguang.bf.c.a().a(context, i, str, aVar);
            if (i == 1) {
                c.a().a(context);
            }
        }
    }

    public boolean a(Context context, int i) {
        try {
            int a2 = cn.jiguang.bf.c.a().a(context, i);
            c.a().a(context, i, a2, cn.jiguang.bg.a.a, 0, null);
            if (context == null) {
                cn.jiguang.bi.b.g("JDB", "context is null");
                c.a().a(context, i, a2, cn.jiguang.bg.a.a, 2, "1 context is null");
                return false;
            }
            Object a3 = a(context, i, 0, (Object) null);
            if (a3 == null) {
                c.a().a(context, i, a2, cn.jiguang.bg.a.a, 2, "baseCL failed");
                return false;
            }
            Object a4 = a(context, i, 1, a3);
            if (a4 == null) {
                c.a().a(context, i, a2, cn.jiguang.bg.a.a, 2, "diyCL failed");
                return false;
            }
            a(context, i, 2, a4);
            return true;
        } catch (Throwable th) {
            cn.jiguang.bi.b.a("JDB", "lP:" + th.getMessage(), th);
            return false;
        }
    }

    public void b(Context context, int i) {
        try {
            cn.jiguang.bg.c b2 = cn.jiguang.bf.a.b(context, i);
            if (b2 != null) {
                cn.jiguang.bf.a.a(context, b2);
            }
        } catch (Throwable unused) {
        }
    }
}
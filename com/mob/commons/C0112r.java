package com.mob.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* renamed from: com.mob.commons.r  reason: case insensitive filesystem */
public class C0112r {
    public static volatile String a = null;
    public static volatile String b = null;
    public static volatile String c = null;
    public static volatile String d = null;
    public static volatile InternationalDomain e = null;
    public static volatile boolean f = false;
    public static volatile boolean g = false;
    public static volatile boolean h = true;
    public static volatile boolean i = false;
    public static volatile String j;
    private static AtomicBoolean k = new AtomicBoolean(false);
    private static final String l = b("0090gbcjeedkekhbckce@h");
    private static final String m = b("011.dk6gcZciIe;dkekhbckceSh");
    private static final String n = b("0108gbcjeefkcfeh?gEckce3h");
    private static final String o = b("012ZdkHebDfj[eEcichdedbckce h");
    private static final String p = b("009Ddkgbdkdkekhbckce^h");
    private static final String q = b("010Vgbcjeeedch3dHdgckce(h");
    private static HashMap<String, HashMap<String, Object>> r = new HashMap<>();

    public static void a(Context context) {
        try {
            if (k.compareAndSet(false, true)) {
                try {
                    if (a == null) {
                        String str = (String) MobMeta.get(null, b("010;gbcjeegjecSiiDhb0e?db"), String.class, null);
                        if (!TextUtils.isEmpty(str)) {
                            a = str;
                            c = str;
                            ab.a().e(str);
                        } else {
                            String k2 = ab.a().k();
                            if (TextUtils.isEmpty(k2)) {
                                k2 = x.i();
                            }
                            if (!TextUtils.isEmpty(k2)) {
                                c = k2;
                                ab.a().e(k2);
                            }
                        }
                    }
                    if (b == null) {
                        String str2 = (String) MobMeta.get(null, b("013Egbcjeegjec_ii0dk(eb=ciYeh"), String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) MobMeta.get(null, b("012 gbcjeegjec_ii6dk@eAci!eh"), String.class, null);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            b = str2;
                            d = str2;
                            ab.a().f(str2);
                        } else {
                            String l2 = ab.a().l();
                            if (!TextUtils.isEmpty(l2)) {
                                d = l2;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                String str3 = (String) MobMeta.get(null, b("006)ekcjce!c<chCd"), String.class, null);
                if (str3 != null) {
                    e = InternationalDomain.domainOf(str3);
                }
                j = (String) MobMeta.get(null, b("015NgbcjeegjfgcbfjchcccjecHii4ddcb"), String.class, null);
                f = ((Boolean) MobMeta.get(null, b("0090gbcjeegjejUhhiNeh"), Boolean.TYPE, false)).booleanValue();
                g = ((Boolean) MobMeta.get(null, b("006Sgbcjeegjfjgg"), Boolean.TYPE, false)).booleanValue();
                h = ((Boolean) MobMeta.get(null, b("008TgbcjeegjRef5cjdi"), Boolean.TYPE, true)).booleanValue();
                i = ((Boolean) MobMeta.get(null, b("007?gbcjeegjhcfkfk"), Boolean.TYPE, false)).booleanValue();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T a(String str, Class<T> cls, MobProduct mobProduct) {
        T t;
        GZIPInputStream gZIPInputStream;
        HashMap<String, Object> hashMap;
        ObjectInputStream objectInputStream;
        Object obj;
        T cast;
        boolean z;
        T t2 = null;
        try {
            String a2 = a(mobProduct);
            if (r.containsKey(a2)) {
                hashMap = r.get(a2);
                gZIPInputStream = null;
                objectInputStream = null;
            } else {
                try {
                    gZIPInputStream = new GZIPInputStream(MobSDK.getContext().getResources().getAssets().open(a2));
                    try {
                        ObjectInputStream objectInputStream2 = new ObjectInputStream(gZIPInputStream);
                        try {
                            HashMap<String, Object> hashMap2 = (HashMap) objectInputStream2.readObject();
                            if (hashMap2 != null) {
                                try {
                                    if (!hashMap2.isEmpty()) {
                                        r.put(a2, hashMap2);
                                    }
                                } catch (Throwable unused) {
                                    hashMap = hashMap2;
                                    objectInputStream = objectInputStream2;
                                    try {
                                        MobLog.getInstance().d("No ast file", new Object[0]);
                                        objectInputStream = objectInputStream;
                                        if (hashMap != null) {
                                            obj = hashMap.get(str);
                                            if (!b("009Mgbcjeegjej0hhi%eh").equals(str)) {
                                            }
                                            if (obj != null) {
                                            }
                                        }
                                        v.a(objectInputStream, gZIPInputStream);
                                        return t2;
                                    } catch (Throwable th) {
                                        th = th;
                                        obj = null;
                                        t2 = (T) objectInputStream;
                                        t = obj;
                                        try {
                                            MobLog.getInstance().d(th);
                                            v.a(t2, gZIPInputStream);
                                            return t;
                                        } catch (Throwable th2) {
                                            v.a(t2, gZIPInputStream);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            hashMap = hashMap2;
                            objectInputStream = objectInputStream2;
                        } catch (Throwable unused2) {
                            hashMap = null;
                            objectInputStream = objectInputStream2;
                        }
                    } catch (Throwable unused3) {
                        hashMap = null;
                        objectInputStream = null;
                    }
                } catch (Throwable unused4) {
                    hashMap = null;
                    gZIPInputStream = null;
                    objectInputStream = null;
                }
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                obj = hashMap.get(str);
                if (!b("009Mgbcjeegjej0hhi%eh").equals(str) && obj != 0 && (obj instanceof String)) {
                    if (!b("003 db$eWeh").equalsIgnoreCase(String.valueOf(obj)) && !b("004hBcicfCe").equalsIgnoreCase(String.valueOf(obj))) {
                        z = false;
                        t2 = (T) Boolean.valueOf(z);
                    }
                    z = true;
                    t2 = (T) Boolean.valueOf(z);
                } else if (obj != null) {
                    if (cls != null && obj != null) {
                        if (cls != Void.class) {
                            try {
                                if (cls == Boolean.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Boolean.valueOf((String) obj);
                                    } else {
                                        cast = (T) Boolean.class.cast(obj);
                                    }
                                } else if (cls == Integer.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Integer.valueOf((String) obj);
                                    } else {
                                        cast = (T) Integer.class.cast(obj);
                                    }
                                } else if (cls == Byte.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Byte.valueOf((String) obj);
                                    } else {
                                        cast = (T) Byte.class.cast(obj);
                                    }
                                } else if (cls == Character.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Character.TYPE.cast(obj);
                                    } else {
                                        cast = (T) Character.class.cast(obj);
                                    }
                                } else if (cls == Short.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Short.valueOf((String) obj);
                                    } else {
                                        cast = (T) Short.class.cast(obj);
                                    }
                                } else if (cls == Long.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Long.valueOf((String) obj);
                                    } else {
                                        cast = (T) Long.class.cast(obj);
                                    }
                                } else if (cls == Float.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Float.valueOf((String) obj);
                                    } else {
                                        cast = (T) Float.class.cast(obj);
                                    }
                                } else if (cls == Double.TYPE) {
                                    if (obj instanceof String) {
                                        cast = (T) Double.valueOf((String) obj);
                                    } else {
                                        cast = (T) Double.class.cast(obj);
                                    }
                                } else {
                                    cast = cls.cast(obj);
                                }
                                t2 = cast;
                            } catch (Throwable th3) {
                                try {
                                    MobLog.getInstance().d(th3);
                                } catch (Throwable th4) {
                                    th = th4;
                                    t2 = (T) objectInputStream;
                                    t = obj;
                                    MobLog.getInstance().d(th);
                                    v.a(t2, gZIPInputStream);
                                    return t;
                                }
                            }
                        }
                    }
                    t2 = obj;
                }
            }
            v.a(objectInputStream, gZIPInputStream);
            return t2;
        } catch (Throwable th5) {
            th = th5;
            t = null;
            gZIPInputStream = null;
        }
    }

    public static <T> T a(String str) {
        try {
            Bundle bundle = com.mob.tools.b.c.a(MobSDK.getContext()).d().a(MobSDK.getContext().getPackageName(), 128).metaData;
            if (bundle != null) {
                T t = (T) bundle.get(str);
                if (b("009Fgbcjeegjej2hhiGeh").equals(str) && t != null && (t instanceof String)) {
                    return (T) Boolean.valueOf(b("0035dbKe:eh").equalsIgnoreCase(String.valueOf(t)));
                }
                if (t != null) {
                    return t;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private static String a(MobProduct mobProduct) {
        String str;
        String str2 = l;
        if (mobProduct != null) {
            try {
                String productTag = mobProduct.getProductTag();
                if (b("008^dkejecfifhdkekhb").equals(productTag)) {
                    str = m;
                } else if (b("006Bdkgbdkdkekhb").equals(productTag)) {
                    str = p;
                } else if (b("007Kgbfgeieddddfhb").equals(productTag)) {
                    str = q;
                } else if (b("0072gbfgeifkdjdkej").equals(productTag)) {
                    str = n;
                } else if (!b("009[dkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return str2;
                } else {
                    str = o;
                }
                return str;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return str2;
            }
        }
        return str2;
    }

    public static String b(String str) {
        return v.a(str, 98);
    }
}
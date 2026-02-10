package com.mob.tools.utils;

import android.content.Context;
import android.location.GnssStatus;
import android.os.Build;
import android.os.Handler;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.l;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class f {
    private static f a;
    private volatile Object d;
    private volatile Class<?> f;
    private long g;
    private a h;
    private volatile Object i;
    private volatile List b = new ArrayList();
    private volatile List c = new ArrayList();
    private volatile Object e = f();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a();
    }

    private f() {
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    public void a(a aVar) {
        this.h = aVar;
        d();
    }

    private void d() {
        if (com.mob.commons.d.g()) {
            try {
                if (DH.SyncMtd.checkPermission(l.a("039fgGfeflfmfkfefnUlhPflfhfkhkhkfkfmNgOfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) {
                    if (this.d == null) {
                        this.d = DH.SyncMtd.getSystemServiceSafe(l.a("008iVfmLefkEfkfmTg"));
                    }
                    if (this.d == null) {
                        return;
                    }
                    if (Build.VERSION.SDK_INT < 31 && MobSDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        com.mob.commons.a.l.a().b().post(new Runnable() { // from class: com.mob.tools.utils.f.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    Object obj = f.this.d;
                                    String a2 = l.a("020f-fefekfUlJhkgnDkfk;fihkhgfkhk_khghAfl");
                                    Object[] objArr = {f.this.e()};
                                    ReflectHelper.invokeInstanceMethod(obj, a2, objArr, new Class[]{Class.forName(l.a("026fgIfeflfmfkfefnPi(fmPefkWfkfm.g%fnkfJl4hkgn2kfk;fihk") + "$" + l.a("008[hgfkhk9khgh[fl"))});
                                    MobLog.getInstance().d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th) {
                                    MobLog.getInstance().d(th, "%s", "[cl]");
                                }
                            }
                        });
                    } else if (Build.VERSION.SDK_INT >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.d, l.a("0262flPh.glfkhk%kh flkf^g2hkhkgnHkfk@fihkgfRfii,hhKfeEgj"), new Object[]{g(), com.mob.commons.a.l.a().b()}, new Class[]{GnssStatus.Callback.class, Handler.class});
                        MobLog.getInstance().d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th, "%s", "[212]");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object e() throws Throwable {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        hashMap.put(l.a("018QfmBg(kf>l hkgnWkfkLfihkgf$jfgOgl3h2fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.2
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                f.this.h();
                return null;
            }
        });
        hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.3
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr == null || objArr[0] == null) {
                    return false;
                }
                return Boolean.valueOf(objArr[0].hashCode() == identityHashCode);
            }
        });
        hashMap.put(l.a("008jf+hkEj_gffmfeRh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.4
            @Override // com.mob.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                return Integer.valueOf(identityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, Class.forName(l.a("026fg8feflfmfkfefnWi^fm5efkLfkfm)g1fnkfDlBhkgn_kfk*fihk") + "$" + l.a("008^hgfkhk'khghMfl")));
    }

    private Object f() {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        try {
            hashMap.put(l.a("0178fm^g5hgfm'efkCfkfm$gLgfXjfg]glLh?fe"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.5
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                NLog mobLog = MobLog.getInstance();
                                mobLog.d("[212] oncge" + objArr[0], new Object[0]);
                                if (objArr[0] instanceof List) {
                                    f.this.c.addAll((List) objArr[0]);
                                } else {
                                    f.this.c.add(objArr[0]);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                MobLog.getInstance().d(th);
                                synchronized (f.this) {
                                    notifyAll();
                                    return null;
                                }
                            } catch (Throwable th2) {
                                synchronized (f.this) {
                                    notifyAll();
                                    throw th2;
                                }
                            }
                        }
                    }
                    f.this.i();
                    synchronized (f.this) {
                        notifyAll();
                    }
                    return null;
                }
            });
            hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.6
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    NLog mobLog = MobLog.getInstance();
                    mobLog.d("equals " + objArr, new Object[0]);
                    if (objArr == null || objArr[0] == null) {
                        return false;
                    }
                    return Boolean.valueOf(objArr[0].hashCode() == identityHashCode);
                }
            });
            hashMap.put(l.a("008jf*hk(jEgffmfeCh"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.utils.f.7
                @Override // com.mob.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    MobLog.getInstance().d(l.a("008jfRhk%jFgffmfe,h"), new Object[0]);
                    return Integer.valueOf(identityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, j());
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private GnssStatus.Callback g() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new GnssStatus.Callback() { // from class: com.mob.tools.utils.f.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    f.this.h();
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th, "%s", "[cl]");
        }
    }

    public List a(Context context, int i, int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(a(z2));
            if (arrayList.isEmpty()) {
                synchronized (f.class) {
                    arrayList.addAll(a(z2));
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(a(context, i, i2, z));
                    }
                }
            }
        } else {
            arrayList.add(CSCenter.getInstance().getLocation());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[Catch: all -> 0x0121, TryCatch #2 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:11:0x0025, B:13:0x0029, B:14:0x0035, B:18:0x003b, B:39:0x0085, B:42:0x008f, B:44:0x009b, B:45:0x00a0, B:47:0x00a8, B:49:0x00b4, B:50:0x00b9, B:52:0x00c1, B:54:0x00c9, B:55:0x00ce, B:57:0x00d6, B:58:0x00dc, B:60:0x00e2, B:62:0x00e8, B:63:0x0115, B:23:0x0043, B:25:0x0051, B:32:0x0067, B:34:0x0075, B:35:0x0081), top: B:68:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b A[Catch: all -> 0x0121, TryCatch #2 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:11:0x0025, B:13:0x0029, B:14:0x0035, B:18:0x003b, B:39:0x0085, B:42:0x008f, B:44:0x009b, B:45:0x00a0, B:47:0x00a8, B:49:0x00b4, B:50:0x00b9, B:52:0x00c1, B:54:0x00c9, B:55:0x00ce, B:57:0x00d6, B:58:0x00dc, B:60:0x00e2, B:62:0x00e8, B:63:0x0115, B:23:0x0043, B:25:0x0051, B:32:0x0067, B:34:0x0075, B:35:0x0081), top: B:68:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6 A[Catch: all -> 0x0121, TryCatch #2 {all -> 0x0121, blocks: (B:3:0x0005, B:5:0x0013, B:11:0x0025, B:13:0x0029, B:14:0x0035, B:18:0x003b, B:39:0x0085, B:42:0x008f, B:44:0x009b, B:45:0x00a0, B:47:0x00a8, B:49:0x00b4, B:50:0x00b9, B:52:0x00c1, B:54:0x00c9, B:55:0x00ce, B:57:0x00d6, B:58:0x00dc, B:60:0x00e2, B:62:0x00e8, B:63:0x0115, B:23:0x0043, B:25:0x0051, B:32:0x0067, B:34:0x0075, B:35:0x0081), top: B:68:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List a(Context context, int i, int i2, boolean z) {
        boolean z2;
        Object b;
        Object b2;
        Object b3;
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (!DH.SyncMtd.checkPermission(l.a("039fgAfeflfmfkfefn-lh_flfhfkhkhkfkfm_g)fnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi")) && !DH.SyncMtd.checkPermission(l.a("041fgLfeflfmfkfefn,lh*flfhfkhkhkfkfmDgNfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) {
            z2 = false;
            if (z2) {
                if (this.d == null) {
                    this.d = DH.SyncMtd.getSystemServiceSafe(l.a("008i-fm%efkOfkfmEg"));
                }
                if (this.d == null) {
                    return null;
                }
                synchronized (this) {
                    if ((i != 0) && a(this.d, l.a("003Hgl6lQhk"))) {
                        a(context, l.a("003=gl;l$hk"), i * 1000);
                    }
                    if ((i2 != 0) && a(this.d, l.a("007ghkYhifmflgj"))) {
                        a(context, l.a("007ghk(hifmflgj"), i2 * 1000);
                    }
                }
            }
            if (this.c.isEmpty() && z) {
                b = b(l.a("003)gl2l+hk"));
                if (b != null) {
                    this.c.add(b);
                }
                if (this.c.isEmpty() && (b3 = b(l.a("007ghkLhifmflgj"))) != null) {
                    this.c.add(b3);
                }
                if (this.c.isEmpty() && (b2 = b("passive")) != null) {
                    this.c.add(b2);
                }
            }
            if (!this.c.isEmpty()) {
                for (Object obj : this.c) {
                    if (obj != null) {
                        this.b.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fg1feflfmfkfefn'iTfm*efkZfkfm,g]fnhgfm,efk0fkfmCg")), obj));
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fgWfeflfmfkfefnWi fm+efk_fkfm?g<fnhgfm@efkPfkfm<g")), obj));
                    }
                }
                this.g = System.currentTimeMillis();
                this.c.clear();
            }
            return arrayList;
        }
        z2 = true;
        if (z2) {
        }
        if (this.c.isEmpty()) {
            b = b(l.a("003)gl2l+hk"));
            if (b != null) {
            }
            if (this.c.isEmpty()) {
                this.c.add(b3);
            }
            if (this.c.isEmpty()) {
                this.c.add(b2);
            }
        }
        if (!this.c.isEmpty()) {
        }
        return arrayList;
    }

    private Object b(String str) {
        if (Build.VERSION.SDK_INT <= 25) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
        try {
            return com.mob.tools.b.h.a(MobSDK.getContext(), str);
        } catch (Throwable unused) {
            return com.mob.tools.b.e.a(MobSDK.getContext()).b(str);
        }
    }

    private void a(Context context, String str, long j) {
        if (Build.VERSION.SDK_INT <= 25) {
            b(context, str, j);
            return;
        }
        try {
            Object a2 = com.mob.tools.b.h.a(context, str, j);
            if (a2 != null) {
                this.c.add(a2);
            }
        } catch (Throwable th) {
            NLog mobLog = MobLog.getInstance();
            mobLog.d("[212] cur err " + th, new Object[0]);
            b(context, str, j);
        }
    }

    private void b(Context context, String str, long j) {
        if (com.mob.commons.d.e()) {
            try {
                com.mob.tools.b.e.a(context).a(str, 1000L, 0.0f, this.e);
                wait(j);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.e != null) {
            ReflectHelper.invokeInstanceMethod(this.d, l.a("013]fl2hHfhfmff6hDgmIl3feUfkh(hk"), new Object[]{this.e}, new Class[]{j()}, null);
        }
    }

    private boolean a(Object obj, String str) {
        return com.mob.commons.d.e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, l.a("017<fkhkinflfmfffkfeIhKflik6gf3hhLihKfe"), false, str)).booleanValue();
    }

    private Class<?> j() {
        if (this.f == null) {
            try {
                this.f = Class.forName(l.a("033fg feflfmfkfefn1i:fm3efk^fkfm'gUfnhgfmQefk$fkfm gKhgfkhk5khgh6fl"));
            } catch (Throwable unused) {
            }
        }
        return this.f;
    }

    private List a(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            try {
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            if (!this.b.isEmpty() && System.currentTimeMillis() - this.g <= 180000) {
                for (Object obj : this.b) {
                    if (obj != null) {
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(l.a("025fg)feflfmfkfefn8iBfmUefkTfkfmBg*fnhgfm;efk]fkfm!g")), obj));
                    }
                }
                return arrayList;
            }
        }
        this.b.clear();
        return arrayList;
    }

    public void a(Object obj) {
        if (obj != null) {
            this.i = obj;
        }
    }

    public Object b() {
        return this.i;
    }

    public Object c() {
        return b(l.a("003WglSlPhk"));
    }

    public boolean a(String str) {
        return (l.a("003SglMl>hk").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fg*feflfmfkfefnTlh+flfhfkhkhkfkfm=gDfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || (l.a("007ghkVhifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgQfeflfmfkfefnZlhBflfhfkhkhkfkfm gWfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ((l.a("007ghk(hifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fgDfeflfmfkfefnSlhSflfhfkhkhkfkfm_gIfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) || (("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("039fgEfeflfmfkfefn:lhHflfhfkhkhkfkfmSg:fnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(l.a("041fg'feflfmfkfefnWlhXflfhfkhkhkfkfm8gFfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi")))));
    }
}
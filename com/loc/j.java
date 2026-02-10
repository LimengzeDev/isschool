package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.google.android.exoplayer2.C;
import java.util.List;
import org.json.JSONObject;

/* compiled from: LastLocationManager.java */
public final class j {
    static fa b;
    static ar e;
    static long g;
    String a = null;
    fa c = null;
    fa d = null;
    long f = 0;
    boolean h = false;
    private Context i;

    public j(Context context) {
        this.i = context.getApplicationContext();
    }

    private void e() {
        if (b == null || fq.b() - g > 180000) {
            fa f = f();
            g = fq.b();
            if (f == null || !fq.a(f.a())) {
                return;
            }
            b = f;
        }
    }

    private fa f() {
        Throwable th;
        fa faVar;
        ar arVar;
        byte[] b2;
        byte[] b3;
        String str = null;
        if (this.i == null) {
            return null;
        }
        a();
        try {
            arVar = e;
        } catch (Throwable th2) {
            th = th2;
            faVar = null;
        }
        if (arVar == null) {
            return null;
        }
        List a = arVar.a("_id=1", fa.class);
        if (a == null || a.size() <= 0) {
            faVar = null;
        } else {
            faVar = (fa) a.get(0);
            try {
                byte[] b4 = p.b(faVar.c());
                String str2 = (b4 == null || b4.length <= 0 || (b3 = ey.b(b4, this.a)) == null || b3.length <= 0) ? null : new String(b3, C.UTF8_NAME);
                byte[] b5 = p.b(faVar.b());
                if (b5 != null && b5.length > 0 && (b2 = ey.b(b5, this.a)) != null && b2.length > 0) {
                    str = new String(b2, C.UTF8_NAME);
                }
                faVar.a(str);
                str = str2;
            } catch (Throwable th3) {
                th = th3;
                fj.a(th, "LastLocationManager", "readLastFix");
                return faVar;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            fj.a(aMapLocation, new JSONObject(str));
            if (fq.b(aMapLocation)) {
                faVar.a(aMapLocation);
            }
        }
        return faVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j) {
        if (aMapLocation == null || aMapLocation.getErrorCode() == 0 || aMapLocation.getLocationType() == 1 || aMapLocation.getErrorCode() == 7) {
            return aMapLocation;
        }
        try {
            e();
            fa faVar = b;
            if (faVar != null && faVar.a() != null) {
                boolean z = false;
                if (TextUtils.isEmpty(str)) {
                    long b2 = fq.b() - b.d();
                    if (b2 >= 0 && b2 <= j) {
                        z = true;
                    }
                    aMapLocation.setTrustedLevel(3);
                } else {
                    z = fq.a(b.b(), str);
                    aMapLocation.setTrustedLevel(2);
                }
                if (z) {
                    AMapLocation a = b.a();
                    try {
                        a.setLocationType(9);
                        a.setFixLastLocation(true);
                        a.setLocationDetail(aMapLocation.getLocationDetail());
                        return a;
                    } catch (Throwable th) {
                        th = th;
                        aMapLocation = a;
                        fj.a(th, "LastLocationManager", "fixLastLocation");
                        return aMapLocation;
                    }
                }
                return aMapLocation;
            }
            return aMapLocation;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void a() {
        if (this.h) {
            return;
        }
        try {
            if (this.a == null) {
                this.a = ey.a("MD5", o.v(this.i));
            }
            if (e == null) {
                e = new ar(this.i, ar.a((Class<? extends aq>) fb.class));
            }
        } catch (Throwable th) {
            fj.a(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.h = true;
    }

    public final boolean a(AMapLocation aMapLocation, String str) {
        if (this.i != null && aMapLocation != null && fq.a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            fa faVar = new fa();
            faVar.a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                faVar.a((String) null);
            } else {
                faVar.a(str);
            }
            try {
                b = faVar;
                g = fq.b();
                this.c = faVar;
                fa faVar2 = this.d;
                if (faVar2 != null && fq.a(faVar2.a(), faVar.a()) <= 500.0f) {
                    return false;
                }
                if (fq.b() - this.f > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                fj.a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    public final AMapLocation b() {
        e();
        fa faVar = b;
        if (faVar != null && fq.a(faVar.a())) {
            return b.a();
        }
        return null;
    }

    public final void c() {
        try {
            d();
            this.f = 0L;
            this.h = false;
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            fj.a(th, "LastLocationManager", "destroy");
        }
    }

    public final void d() {
        fa faVar;
        String str;
        try {
            a();
            fa faVar2 = this.c;
            if (faVar2 != null && fq.a(faVar2.a()) && e != null && (faVar = this.c) != this.d && faVar.d() == 0) {
                String str2 = this.c.a().toStr();
                String b2 = this.c.b();
                this.d = this.c;
                if (TextUtils.isEmpty(str2)) {
                    str = null;
                } else {
                    String b3 = p.b(ey.a(str2.getBytes(C.UTF8_NAME), this.a));
                    str = TextUtils.isEmpty(b2) ? null : p.b(ey.a(b2.getBytes(C.UTF8_NAME), this.a));
                    r4 = b3;
                }
                if (TextUtils.isEmpty(r4)) {
                    return;
                }
                fa faVar3 = new fa();
                faVar3.b(r4);
                faVar3.a(fq.b());
                faVar3.a(str);
                e.a(faVar3, "_id=1");
                this.f = fq.b();
                fa faVar4 = b;
                if (faVar4 != null) {
                    faVar4.a(fq.b());
                }
            }
        } catch (Throwable th) {
            fj.a(th, "LastLocationManager", "saveLastFix");
        }
    }
}
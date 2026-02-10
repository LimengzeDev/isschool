package cn.jiguang.v;

import android.location.GpsStatus;
import android.location.Location;
import com.amap.api.services.geocoder.GeocodeSearch;

/* JADX INFO: Access modifiers changed from: package-private */
public class c implements GpsStatus.Listener {
    private b a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.a = bVar;
    }

    @Override // android.location.GpsStatus.Listener
    public void onGpsStatusChanged(int i) {
        final Location a;
        if (i == 1) {
            cn.jiguang.w.a.b("GpsStatuListener", "onGpsStatus start");
            this.a.d = System.currentTimeMillis() - (e.m * 1000);
        } else if (i != 4) {
        } else {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.a.d > e.m * 1000) {
                    this.a.d = currentTimeMillis;
                    this.a.f = 0;
                }
                if (this.a.f >= 3 || currentTimeMillis - this.a.e < 2000) {
                    return;
                }
                this.a.f++;
                this.a.e = currentTimeMillis;
                if (f.a().b() && (a = this.a.a(true)) != null && GeocodeSearch.GPS.equals(a.getProvider())) {
                    if (this.a.a == null || a.distanceTo(this.a.a) >= e.n) {
                        cn.jiguang.ah.d.b(new Runnable() { // from class: cn.jiguang.v.c.1
                            @Override // java.lang.Runnable
                            public void run() {
                                c.this.a.c.a(a);
                            }
                        });
                        this.a.a = new Location(a);
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.f("GpsStatuListener", "onGpsStatus error:" + th);
            }
        }
    }
}
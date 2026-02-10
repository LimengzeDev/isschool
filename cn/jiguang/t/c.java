package cn.jiguang.t;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.amap.api.services.geocoder.GeocodeSearch;

/* JADX INFO: Access modifiers changed from: package-private */
public class c {
    private static final Object e = new Object();
    private static c i;
    protected Handler a;
    private Context b;
    private LocationManager c;
    private cn.jiguang.u.b d;
    private boolean f;
    private String g;
    private long h = 0;
    private LocationListener j = new LocationListener() { // from class: cn.jiguang.t.c.1
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            try {
                cn.jiguang.w.a.b("JLocationGps", "onLocationChanged:" + location + ",provider:" + c.this.g);
                c.this.a(location);
                c.this.h();
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JLocationGps", "onLocationChanged failed:" + th.getMessage());
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            cn.jiguang.w.a.b("JLocationGps", "onProviderDisabled:" + str);
            c.this.h();
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            cn.jiguang.w.a.b("JLocationGps", "onProviderEnabled:" + str);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i2, Bundle bundle) {
            cn.jiguang.w.a.b("JLocationGps", "onStatusChanged status:" + i2);
            if (i2 == 0) {
                c.this.h();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            int i = 1001;
            switch (message.what) {
                case 1001:
                    try {
                        if (c.this.g == null || !c.this.g.equals("network")) {
                            cn.jiguang.w.a.f("JLocationGps", "get " + c.this.g + " time out ");
                            c.this.h();
                        } else {
                            cn.jiguang.w.a.f("JLocationGps", "get gps with network time out ");
                            c.this.g = GeocodeSearch.GPS;
                            c.this.g();
                            c.this.c.requestLocationUpdates(c.this.g, 2000L, 0.0f, c.this.j);
                            cn.jiguang.w.a.b("JLocationGps", "request " + c.this.g + " location");
                            c.this.a.sendEmptyMessageDelayed(1001, 15000L);
                        }
                        return;
                    } catch (Throwable th) {
                        str = "when location time out " + th.getMessage();
                        break;
                    }
                    break;
                case 1002:
                default:
                    return;
                case 1003:
                    try {
                        c.this.c.requestLocationUpdates(c.this.g, 2000L, 0.0f, c.this.j);
                        cn.jiguang.w.a.b("JLocationGps", "request " + c.this.g + " location");
                        c.this.a.sendEmptyMessageDelayed(i, 30000L);
                        return;
                    } catch (SecurityException unused) {
                        str = "No suitable permission when get last known location!";
                        break;
                    } catch (Throwable unused2) {
                        str = "The provider is illegal argument!";
                        break;
                    }
                case 1004:
                    cn.jiguang.w.a.b("JLocationGps", "LOAD_GPS_ACTION_REQUEST_ONLY_NETWORK");
                    i = 1005;
                    c.this.c.requestLocationUpdates(c.this.g, 2000L, 0.0f, c.this.j);
                    cn.jiguang.w.a.b("JLocationGps", "request " + c.this.g + " location");
                    c.this.a.sendEmptyMessageDelayed(i, 30000L);
                    return;
                case 1005:
                    str = "get only network " + c.this.g + " time out ";
                    cn.jiguang.w.a.f("JLocationGps", str);
                    c.this.h();
                    return;
            }
        }
    }

    private c(Context context) {
        this.b = context;
        this.c = (LocationManager) context.getSystemService("location");
    }

    public static c a(Context context) {
        if (i == null) {
            synchronized (e) {
                if (i == null) {
                    i = new c(context);
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        if (location == null) {
            this.d = null;
            return;
        }
        cn.jiguang.w.a.b("JLocationGps", "updateGpsInfo location time:" + location.getTime());
        if (this.d == null) {
            this.d = new cn.jiguang.u.b();
        }
        this.d.a = cn.jiguang.ah.d.a(this.b, location.getTime());
        this.d.b = location.getProvider();
        this.d.c = location.getLatitude();
        this.d.d = location.getLongitude();
        this.d.f = location.getBearing();
        this.d.g = location.getAccuracy();
    }

    private boolean a(Location location, Location location2) {
        if (location == null) {
            return false;
        }
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean a2 = a(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && a2;
        }
        return true;
    }

    private boolean a(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    private void f() {
        try {
            if (this.a == null) {
                HandlerThread handlerThread = new HandlerThread("jg_lcn_thread");
                handlerThread.start();
                this.a = new a(handlerThread.getLooper());
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.h("JLocationGps", "start load loc-info failed - error:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        String str;
        try {
            LocationListener locationListener = this.j;
            if (locationListener != null) {
                LocationManager locationManager = this.c;
                if (locationManager != null) {
                    locationManager.removeUpdates(locationListener);
                }
                str = "locationManager is null , do nothing!";
            } else {
                str = "Location listener is null , do nothing!";
            }
            cn.jiguang.w.a.f("JLocationGps", str);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JLocationGps", "remove location listener failed  e:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        cn.jiguang.w.a.b("JLocationGps", "gps will done");
        this.f = true;
        g();
        Handler handler = this.a;
        if (handler != null) {
            if (handler.hasMessages(1004)) {
                this.a.removeMessages(1004);
            }
            if (this.a.hasMessages(1003)) {
                this.a.removeMessages(1003);
            }
            if (this.a.hasMessages(1001)) {
                this.a.removeMessages(1001);
            }
            if (this.a.hasMessages(1005)) {
                this.a.removeMessages(1005);
            }
            this.a.getLooper().quit();
            this.a = null;
        } else {
            cn.jiguang.w.a.g("JLocationGps", "cellLocationManager is null,please check it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public cn.jiguang.u.b a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        String str;
        this.f = false;
        this.d = null;
        if (this.c == null) {
            str = "get locationManager failed";
        } else {
            f();
            if (this.a != null) {
                if (this.c.isProviderEnabled("network")) {
                    this.g = "network";
                } else if (!this.c.isProviderEnabled(GeocodeSearch.GPS)) {
                    this.g = "network";
                    this.a.sendEmptyMessage(1004);
                    return;
                } else {
                    this.g = GeocodeSearch.GPS;
                }
                this.a.sendEmptyMessage(1003);
                return;
            }
            str = " mAsyncHandler is empty";
        }
        cn.jiguang.w.a.f("JLocationGps", str);
        this.f = true;
    }

    public cn.jiguang.u.b d() {
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JLocationGps", "loadLastGpsInfo failed: " + th.getMessage());
        }
        if (this.h > 0 && System.currentTimeMillis() - this.h >= 30000) {
            cn.jiguang.w.a.b("JLocationGps", "g scan time compare last time than: " + (System.currentTimeMillis() - this.h));
            return null;
        }
        this.h = System.currentTimeMillis();
        Location lastKnownLocation = this.c.getLastKnownLocation(GeocodeSearch.GPS);
        Location lastKnownLocation2 = this.c.getLastKnownLocation("network");
        Location lastKnownLocation3 = this.c.getLastKnownLocation("passive");
        if (a(lastKnownLocation, lastKnownLocation2)) {
            if (a(lastKnownLocation, lastKnownLocation3)) {
            }
            lastKnownLocation = lastKnownLocation3;
        } else {
            if (a(lastKnownLocation2, lastKnownLocation3)) {
                lastKnownLocation = lastKnownLocation2;
            }
            lastKnownLocation = lastKnownLocation3;
        }
        if (lastKnownLocation != null && System.currentTimeMillis() - lastKnownLocation.getTime() < 30000) {
            a(lastKnownLocation);
            cn.jiguang.w.a.b("JLocationGps", "bestLocation:" + this.d + ",curTime:" + System.currentTimeMillis());
            return this.d;
        }
        return null;
    }

    public boolean e() {
        String str;
        try {
            LocationManager locationManager = this.c;
            if (locationManager != null) {
                if (!locationManager.isProviderEnabled(GeocodeSearch.GPS) && !this.c.isProviderEnabled("network")) {
                    if (!this.c.isProviderEnabled("passive")) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            str = "The provider [gps] is illegal argument!";
            cn.jiguang.w.a.f("JLocationGps", str);
            return false;
        } catch (SecurityException unused2) {
            str = "No suitable permission is present when get GPS_PROVIDER!";
            cn.jiguang.w.a.f("JLocationGps", str);
            return false;
        } catch (Exception unused3) {
            str = "The ILocationManager is null!";
            cn.jiguang.w.a.f("JLocationGps", str);
            return false;
        }
    }
}
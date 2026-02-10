package cn.jiguang.v;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class j {
    private static String b = "WifiHelper";
    protected int a;
    private h c;
    private Comparator<ScanResult> d;
    private Comparator<Long> e;
    private i<Long> f;
    private List<ScanResult> g;
    private WifiManager h;
    private Context i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a implements Comparator<Long> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Long l, Long l2) {
            if (l.longValue() == l2.longValue()) {
                return 0;
            }
            return l.longValue() > l2.longValue() ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class b implements Comparator<ScanResult> {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult2.level - scanResult.level;
        }
    }

    public j(Context context) {
        this.i = context;
        c();
    }

    private void b(List<ScanResult> list) {
        List<Long> a2;
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null && list.size() != 0) {
                Collections.sort(list, this.d);
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ScanResult scanResult = list.get(i2);
                    if (scanResult != null) {
                        long parseLong = Long.parseLong(scanResult.BSSID.replaceAll(":", ""), 16);
                        if (parseLong != 0 && scanResult.level > e.h && !arrayList.contains(Long.valueOf(parseLong))) {
                            if (i >= e.g) {
                                break;
                            }
                            arrayList.add(Long.valueOf(parseLong));
                            this.g.add(scanResult);
                            i++;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList, this.e);
                    if (!e.o.isEmpty() && (a2 = this.f.a(arrayList, e.o)) != null && !a2.isEmpty() && ((int) (((arrayList.size() - a2.size()) / arrayList.size()) * 100.0d)) < e.i) {
                        d();
                        return;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                a(arrayList);
            }
            this.c.a(this.g);
        } catch (Throwable th) {
            cn.jiguang.y.a.a(this.i, "loc_info_v2", "w", -1);
            String str = b;
            cn.jiguang.w.a.b(str, "" + th);
        }
        this.a = 101;
    }

    private void c() {
        this.g = new ArrayList();
        this.d = new b();
        a aVar = new a();
        this.e = aVar;
        this.f = new i<>(aVar);
        this.a = 101;
        this.h = (WifiManager) this.i.getSystemService("wifi");
        if (e.o == null) {
            e.o = new ArrayList<>();
        } else if (e.o.isEmpty()) {
        } else {
            Collections.sort(e.o, this.e);
        }
    }

    private void d() {
        try {
            this.g.clear();
            cn.jiguang.w.a.b(b, "clearWifiData ");
        } catch (Throwable th) {
            String str = b;
            cn.jiguang.w.a.b(str, "" + th);
        }
    }

    public Comparator<ScanResult> a() {
        return this.d;
    }

    public void a(h hVar) {
        this.c = hVar;
    }

    public void a(List<Long> list) {
        if (list != null) {
            try {
                if (list.size() <= 0) {
                    return;
                }
                e.o.clear();
                for (int i = 0; i < list.size(); i++) {
                    e.o.add(Long.valueOf(list.get(i).longValue()));
                    int size = list.size() - 1;
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.b(b, "" + th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        try {
            if (!e.a || this.a != 101) {
                if (e.a) {
                    return;
                }
                cn.jiguang.y.a.a(this.i, "loc_info_v2", "w", 1);
                return;
            }
            boolean b2 = f.a().b();
            Context context = this.i;
            boolean a2 = context != null ? cn.jiguang.ah.d.a(context, "android.permission.ACCESS_WIFI_STATE") : false;
            String str = b;
            cn.jiguang.w.a.b(str, "doSample checkSafeStatus = " + b2 + "  , wifi permission:" + a2);
            if (!b2) {
                cn.jiguang.y.a.a(this.i, "loc_info_v2", "w", 2);
            }
            if (!a2) {
                cn.jiguang.y.a.a(this.i, "loc_info_v2", "w", -5);
            }
            if (!b2 || !a2) {
                this.a = 101;
                return;
            }
            this.g.clear();
            this.a = 100;
            b(this.h.getScanResults());
        } catch (Throwable th) {
            String str2 = b;
            cn.jiguang.w.a.f(str2, "[WifiHelper] startScan error:" + th);
        }
    }
}
package com.loc;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AgeEstimator.java */
public abstract class ep<T> {
    public String a;
    private File b;
    private Handler e;
    private String f;
    private boolean g;
    private boolean c = false;
    private Map<String, a> d = new ConcurrentHashMap();
    private Runnable h = new Runnable() { // from class: com.loc.ep.2
        @Override // java.lang.Runnable
        public final void run() {
            if (ep.this.c) {
                if (ep.this.g) {
                    ep.this.e();
                    ep.e(ep.this);
                }
                if (ep.this.e != null) {
                    ep.this.e.postDelayed(ep.this.h, 60000L);
                }
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AgeEstimator.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a {
        int a;
        long b;
        long c;

        public a(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }
    }

    public ep(Context context, String str, Handler handler) {
        this.f = null;
        if (context == null) {
            return;
        }
        this.e = handler;
        this.a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f = fq.l(context);
        try {
            this.b = new File(context.getFilesDir().getPath(), this.a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d();
    }

    public static int a(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i == 0 ? 0 : 1;
    }

    private void b(T t, long j) {
        if (t == null || d((ep<T>) t) < 0) {
            return;
        }
        String b = b((ep<T>) t);
        a aVar = this.d.get(b);
        if (aVar == null) {
            a((ep<T>) t, j);
            this.d.put(b, new a(c((ep<T>) t), d((ep<T>) t), j));
            this.g = true;
            return;
        }
        aVar.c = j;
        if (aVar.a == c((ep<T>) t)) {
            a((ep<T>) t, aVar.b);
            return;
        }
        a((ep<T>) t, j);
        aVar.a = c((ep<T>) t);
        aVar.b = d((ep<T>) t);
        this.g = true;
    }

    private void d() {
        try {
            for (String str : fq.a(this.b)) {
                String[] split = new String(ey.b(p.b(str), this.f), C.UTF8_NAME).split(",");
                this.d.put(split[0], new a(Integer.parseInt(split[1]), Long.parseLong(split[2]), split.length >= 4 ? Long.parseLong(split[3]) : fq.b()));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (c() > 0) {
            this.d.size();
            if (b() > 0) {
                long b = fq.b();
                Iterator<Map.Entry<String, a>> it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    if (b - this.d.get(it.next().getKey()).c > b()) {
                        it.remove();
                    }
                }
            }
            if (this.d.size() > c()) {
                ArrayList arrayList = new ArrayList(this.d.keySet());
                Collections.sort(arrayList, new Comparator<String>() { // from class: com.loc.ep.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.Comparator
                    /* renamed from: a */
                    public int compare(String str, String str2) {
                        return ep.a(((a) ep.this.d.get(str2)).c, ((a) ep.this.d.get(str)).c);
                    }
                });
                for (int c = (int) c(); c < arrayList.size(); c++) {
                    this.d.remove(arrayList.get(c));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, a> entry : this.d.entrySet()) {
            String str = entry.getKey() + "," + entry.getValue().a + "," + entry.getValue().b + "," + entry.getValue().c;
            try {
                sb.append(p.b(ey.a(str.getBytes(C.UTF8_NAME), this.f)) + "\n");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return;
        }
        fq.a(this.b, sb2);
    }

    static /* synthetic */ boolean e(ep epVar) {
        epVar.g = false;
        return false;
    }

    public final void a() {
        Handler handler;
        if (!this.c && (handler = this.e) != null) {
            handler.removeCallbacks(this.h);
            this.e.postDelayed(this.h, 60000L);
        }
        this.c = true;
    }

    public final void a(T t) {
        b(t, fq.b());
    }

    abstract void a(T t, long j);

    public final void a(List<T> list) {
        long b = fq.b();
        for (T t : list) {
            b(t, b);
        }
        if (this.d.size() >= list.size()) {
            this.g = true;
        }
        if (this.d.size() > 16384 || c() <= 0) {
            this.d.clear();
            for (T t2 : list) {
                this.d.put(b((ep<T>) t2), new a(c((ep<T>) t2), d((ep<T>) t2), b));
            }
        }
    }

    public final void a(boolean z) {
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.h);
        }
        if (!z) {
            this.h.run();
        }
        this.c = false;
    }

    abstract long b();

    public abstract String b(T t);

    abstract int c(T t);

    abstract long c();

    abstract long d(T t);

    public final long e(T t) {
        return (fq.b() - d((ep<T>) t)) / 1000;
    }
}
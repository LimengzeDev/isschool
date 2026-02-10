package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.push.ag;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

public class dc {
    private static volatile dc a;

    /* renamed from: a  reason: collision with other field name */
    private Context f268a;

    /* renamed from: a  reason: collision with other field name */
    private final ConcurrentLinkedQueue<b> f269a;

    private dc(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f269a = concurrentLinkedQueue;
        this.f268a = context;
        concurrentLinkedQueue.add(new a());
        b(0L);
    }

    public static dc a(Context context) {
        if (a == null) {
            synchronized (dc.class) {
                if (a == null) {
                    a = new dc(context);
                }
            }
        }
        a.f268a = context;
        return a;
    }

    public void a(final String str, final String str2, final Date date, final Date date2, final int i, final boolean z) {
        this.f269a.add(new b() { // from class: com.xiaomi.push.dc.1

            /* renamed from: a  reason: collision with other field name */
            File f271a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
            public void b() {
                try {
                    File file = new File(dc.this.f268a.getFilesDir() + "/.logcache");
                    if (w.m731a(file)) {
                        file.mkdirs();
                        if (file.isDirectory()) {
                            db dbVar = new db();
                            dbVar.a(i);
                            this.f271a = dbVar.a(dc.this.f268a, date, date2, file);
                        }
                    }
                } catch (NullPointerException unused) {
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo231c() {
                File file = this.f271a;
                if (file != null && file.exists()) {
                    dc.this.f269a.add(new c(str, str2, this.f271a, z));
                }
                dc.this.a(0L);
            }
        });
        b(0L);
    }

    public void a() {
        c();
        a(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class b extends ag.b {
        long a = System.currentTimeMillis();

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.ag.b
        public void b() {
        }

        b() {
        }

        /* renamed from: b  reason: collision with other method in class */
        final boolean m230b() {
            return System.currentTimeMillis() - this.a > 172800000;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class c extends b {
        int a;

        /* renamed from: a  reason: collision with other field name */
        File f278a;

        /* renamed from: a  reason: collision with other field name */
        String f279a;

        /* renamed from: a  reason: collision with other field name */
        boolean f280a;
        String b;

        /* renamed from: b  reason: collision with other field name */
        boolean f281b;

        c(String str, String str2, File file, boolean z) {
            super();
            this.f279a = str;
            this.b = str2;
            this.f278a = file;
            this.f281b = z;
        }

        @Override // com.xiaomi.push.dc.b
        public boolean a() {
            return av.d(dc.this.f268a) || (this.f281b && av.m117a(dc.this.f268a));
        }

        private boolean c() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = dc.this.f268a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                currentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - currentTimeMillis >= 86400000) {
                currentTimeMillis = System.currentTimeMillis();
            } else if (i > 10) {
                return false;
            } else {
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", currentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
        public void b() {
            try {
                if (c()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("uid", com.xiaomi.push.service.ax.m672a());
                    hashMap.put("token", this.b);
                    hashMap.put("net", av.m113a(dc.this.f268a));
                    av.a(this.f279a, hashMap, this.f278a, ISKeyConstant.IMG_UPLOAD_KEY_FILE);
                }
                this.f280a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.ag.b
        /* renamed from: c  reason: collision with other method in class */
        public void mo231c() {
            if (!this.f280a) {
                int i = this.a + 1;
                this.a = i;
                if (i < 3) {
                    dc.this.f269a.add(this);
                }
            }
            if (this.f280a || this.a >= 3) {
                this.f278a.delete();
            }
            dc.this.a((1 << this.a) * 1000);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class a extends b {
        a() {
            super();
        }

        @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
        public void b() {
            dc.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            File file = new File(this.f268a.getFilesDir() + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b peek = this.f269a.peek();
        if (peek == null || !peek.a()) {
            return;
        }
        b(j);
    }

    private void b(long j) {
        if (this.f269a.isEmpty()) {
            return;
        }
        fz.a(new ag.b() { // from class: com.xiaomi.push.dc.2
            ag.b a;

            @Override // com.xiaomi.push.ag.b
            public void b() {
                b bVar = (b) dc.this.f269a.peek();
                if (bVar == null || !bVar.a()) {
                    return;
                }
                if (dc.this.f269a.remove(bVar)) {
                    this.a = bVar;
                }
                ag.b bVar2 = this.a;
                if (bVar2 != null) {
                    bVar2.b();
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo231c() {
                ag.b bVar = this.a;
                if (bVar != null) {
                    bVar.mo231c();
                }
            }
        }, j);
    }

    private void c() {
        while (!this.f269a.isEmpty()) {
            b peek = this.f269a.peek();
            if (peek != null) {
                if (!peek.m230b() && this.f269a.size() <= 6) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                this.f269a.remove(peek);
            }
        }
    }
}
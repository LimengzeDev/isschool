package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class fb {
    private static final AtomicInteger a = new AtomicInteger(0);

    /* renamed from: a  reason: collision with other field name */
    public static boolean f458a;

    /* renamed from: a  reason: collision with other field name */
    protected fc f461a;

    /* renamed from: a  reason: collision with other field name */
    protected XMPushService f463a;

    /* renamed from: a  reason: collision with other field name */
    protected int f459a = 0;

    /* renamed from: a  reason: collision with other field name */
    protected long f460a = -1;

    /* renamed from: b  reason: collision with other field name */
    protected volatile long f468b = 0;

    /* renamed from: c  reason: collision with other field name */
    protected volatile long f471c = 0;

    /* renamed from: a  reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f466a = new LinkedList<>();

    /* renamed from: a  reason: collision with other field name */
    private final Collection<fe> f465a = new CopyOnWriteArrayList();

    /* renamed from: a  reason: collision with other field name */
    protected final Map<fg, a> f467a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with other field name */
    protected final Map<fg, a> f470b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with other field name */
    protected fk f462a = null;

    /* renamed from: a  reason: collision with other field name */
    protected String f464a = "";

    /* renamed from: b  reason: collision with other field name */
    protected String f469b = "";
    private int c = 2;
    protected final int b = a.getAndIncrement();
    private long e = 0;
    protected long d = 0;

    private String a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? "disconnected" : "unknown";
    }

    public abstract void a(fp fpVar);

    public abstract void a(am.b bVar);

    public abstract void a(String str, String str2);

    public abstract void a(es[] esVarArr);

    /* renamed from: a */
    public boolean mo373a() {
        return false;
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(es esVar);

    public abstract void b(boolean z);

    static {
        f458a = false;
        try {
            f458a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        fh.m389a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public fb(XMPushService xMPushService, fc fcVar) {
        this.f461a = fcVar;
        this.f463a = xMPushService;
        m383b();
    }

    /* renamed from: a  reason: collision with other method in class */
    public fc m379a() {
        return this.f461a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String mo380a() {
        return this.f461a.c();
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m382b() {
        return this.f461a.b();
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m378a() {
        return this.f471c;
    }

    public void a(fe feVar) {
        if (feVar == null || this.f465a.contains(feVar)) {
            return;
        }
        this.f465a.add(feVar);
    }

    public void b(fe feVar) {
        this.f465a.remove(feVar);
    }

    public void a(fg fgVar, fl flVar) {
        Objects.requireNonNull(fgVar, "Packet listener is null.");
        this.f467a.put(fgVar, new a(fgVar, flVar));
    }

    public void a(fg fgVar) {
        this.f467a.remove(fgVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: collision with other method in class */
    public Map<fg, a> m381a() {
        return this.f467a;
    }

    public void b(fg fgVar, fl flVar) {
        Objects.requireNonNull(fgVar, "Packet listener is null.");
        this.f470b.put(fgVar, new a(fgVar, flVar));
    }

    public void b(fg fgVar) {
        this.f470b.remove(fgVar);
    }

    /* renamed from: b  reason: collision with other method in class */
    protected void m383b() {
        String str;
        if (this.f461a.m387a() && this.f462a == null) {
            Class<?> cls = null;
            try {
                str = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                str = null;
            }
            if (str != null) {
                try {
                    cls = Class.forName(str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f462a = new fa(this);
                return;
            }
            try {
                this.f462a = (fk) cls.getConstructor(fb.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private fg a;

        /* renamed from: a  reason: collision with other field name */
        private fl f472a;

        public a(fg fgVar, fl flVar) {
            this.a = fgVar;
            this.f472a = flVar;
        }

        public void a(fp fpVar) {
            fl flVar = this.f472a;
            if (flVar == null || flVar.mo206a(fpVar)) {
                this.a.a(fpVar);
            }
        }

        public void a(es esVar) {
            this.a.a(esVar);
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m384b() {
        return this.c == 0;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m385c() {
        return this.c == 1;
    }

    public int a() {
        return this.f459a;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m14a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.an.a(i2)));
        }
        if (av.m117a((Context) this.f463a)) {
            m377a(i);
        }
        if (i == 1) {
            this.f463a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m14a("try set connected while not connecting.");
            }
            this.c = i;
            for (fe feVar : this.f465a) {
                feVar.b(this);
            }
        } else if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m14a("try set connecting while not disconnected.");
            }
            this.c = i;
            for (fe feVar2 : this.f465a) {
                feVar2.a(this);
            }
        } else if (i == 2) {
            this.f463a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                for (fe feVar3 : this.f465a) {
                    feVar3.a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                for (fe feVar4 : this.f465a) {
                    feVar4.a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public int b() {
        return this.c;
    }

    public synchronized void a(String str) {
        if (this.c == 0) {
            com.xiaomi.channel.commonutils.logger.b.m14a("setChallenge hash = " + bb.a(str).substring(0, 8));
            this.f464a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("ignore setChallenge because connection was disconnected");
        }
    }

    public synchronized void c() {
        this.e = SystemClock.elapsedRealtime();
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m377a(int i) {
        synchronized (this.f466a) {
            if (i == 1) {
                this.f466a.clear();
            } else {
                this.f466a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                if (this.f466a.size() > 6) {
                    this.f466a.remove(0);
                }
            }
        }
    }

    public void d() {
        synchronized (this.f466a) {
            this.f466a.clear();
        }
    }
}